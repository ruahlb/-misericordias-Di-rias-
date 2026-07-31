package com.example.data

import android.content.Context
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class MisericordiasRepository(private val db: AppDatabase) {

    private val userDao = db.userDao()
    private val testimonyDao = db.testimonyDao()
    private val devotionalDao = db.devotionalDao()
    private val verseDao = db.verseDao()
    private val prayerDao = db.prayerDao()
    private val bibleChapterDao = db.bibleChapterDao()

    // --- Exposed Flows ---
    val user: Flow<UserEntity?> = userDao.getUser()
    val testimonies: Flow<List<TestimonyEntity>> = testimonyDao.getAllTestimonies()
    val devotionals: Flow<List<DevotionalEntity>> = devotionalDao.getDevotionals()
    val allVerses: Flow<List<VerseEntity>> = verseDao.getAllVerses()
    val favoriteVerses: Flow<List<VerseEntity>> = verseDao.getFavoriteVerses()
    val dailyVerse: Flow<VerseEntity?> = verseDao.getDailyVerseFlow()
    val allPrayers: Flow<List<PrayerEntity>> = prayerDao.getAllPrayers()
    val favoritePrayers: Flow<List<PrayerEntity>> = prayerDao.getFavoritePrayers()
    val dailyPrayer: Flow<PrayerEntity?> = prayerDao.getDailyPrayerFlow()

    // --- User Actions ---
    suspend fun loginUser(name: String, email: String) = withContext(Dispatchers.IO) {
        val existingUser = userDao.getUserSync()
        val user = UserEntity(
            id = 1,
            name = name,
            email = email,
            isLoggedIn = true,
            joinedDate = existingUser?.joinedDate ?: System.currentTimeMillis(),
            devModeEnabled = existingUser?.devModeEnabled ?: false
        )
        userDao.insertUser(user)
    }

    suspend fun logoutUser() = withContext(Dispatchers.IO) {
        userDao.setLoggedIn(false)
    }

    suspend fun setDevModeEnabled(enabled: Boolean) = withContext(Dispatchers.IO) {
        userDao.setDevMode(enabled)
    }

    // --- Testimony Actions ---
    suspend fun addTestimony(authorName: String, authorEmail: String, content: String) = withContext(Dispatchers.IO) {
        val testimony = TestimonyEntity(
            authorName = authorName,
            authorEmail = authorEmail,
            content = content,
            timestamp = System.currentTimeMillis()
        )
        testimonyDao.insertTestimony(testimony)
    }

    suspend fun deleteTestimony(id: Int) = withContext(Dispatchers.IO) {
        testimonyDao.deleteTestimony(id)
    }

    // --- Favorites ---
    suspend fun toggleVerseFavorite(id: Int, isFav: Boolean) = withContext(Dispatchers.IO) {
        verseDao.toggleFavorite(id, isFav)
    }

    suspend fun togglePrayerFavorite(id: Int, isFav: Boolean) = withContext(Dispatchers.IO) {
        prayerDao.toggleFavorite(id, isFav)
    }

    // --- Devotional Actions ---
    suspend fun markDevotionalAsRead(id: Int, isRead: Boolean) = withContext(Dispatchers.IO) {
        devotionalDao.markAsRead(id, isRead)
    }

    // --- Bible Chapter Reader ---
    /**
     * Retrieves a Bible chapter from local database.
     * If not found, and Gemini API is active, retrieves from Gemini and saves locally.
     */
    suspend fun getBibleChapter(book: String, chapter: Int): List<VerseModel> = withContext(Dispatchers.IO) {
        val cached = bibleChapterDao.getChapter(book, chapter)
        if (cached != null) {
            return@withContext parseVersesJson(cached.contentJson)
        }

        // Try Gemini if available
        if (GeminiService.isApiKeyAvailable()) {
            val generatedJson = GeminiService.generateBibleChapterJson(book, chapter)
            if (!generatedJson.isNullOrEmpty()) {
                try {
                    // Test parsing first
                    val verses = parseVersesJson(generatedJson)
                    if (verses.isNotEmpty()) {
                        // Cache it
                        val entity = BibleChapterEntity(
                            book = book,
                            chapter = chapter,
                            contentJson = generatedJson
                        )
                        bibleChapterDao.insertChapter(entity)
                        return@withContext verses
                    }
                } catch (e: Exception) {
                    Log.e("Repository", "Failed parsing generated chapter JSON", e)
                }
            }
        }

        // Fallback for pre-populated books if not cached and no internet/API
        val fallbackJson = getOfflineBibleFallback(book, chapter)
        if (fallbackJson != null) {
            return@withContext parseVersesJson(fallbackJson)
        }

        // Return empty or structured error item
        return@withContext listOf(VerseModel(1, "Texto não disponível offline. Conecte-se à internet ou configure a chave Gemini API para ler este capítulo."))
    }

    private fun parseVersesJson(jsonStr: String): List<VerseModel> {
        val list = mutableListOf<VerseModel>()
        try {
            val array = JSONArray(jsonStr)
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                val num = obj.optInt("number", i + 1)
                val text = obj.optString("text", "")
                list.add(VerseModel(num, text))
            }
        } catch (e: Exception) {
            Log.e("Repository", "JSON parsing error: $jsonStr", e)
        }
        return list
    }

    // --- Prepopulation Engine ---
    suspend fun checkAndPrepopulate() = withContext(Dispatchers.IO) {
        val existingUser = userDao.getUserSync()
        if (existingUser == null) {
            // First run, populate EVERYTHING
            Log.d("Repository", "Prepopulating database...")
            
            // 1. User (force logged in by default)
            userDao.insertUser(UserEntity(
                id = 1,
                name = "Fiel do Senhor",
                email = "fiel@misericordias.com",
                isLoggedIn = true,
                devModeEnabled = true
            ))

            // 2. Verses
            val initialVerses = listOf(
                VerseEntity(
                    text = "As misericórdias do Senhor são a causa de não sermos consumidos, porque as suas compaixões não falham; renovam-se cada manhã. Grande é a tua fidelidade.",
                    reference = "Lamentações 3:22-23",
                    category = "RENOVO",
                    isDaily = true
                ),
                VerseEntity(
                    text = "O Senhor é o meu pastor, nada me faltará.",
                    reference = "Salmos 23:1",
                    category = "FÉ",
                    isFavorite = true
                ),
                VerseEntity(
                    text = "Não andeis ansiosos por coisa alguma; antes em tudo as vossas petições sejam conhecidas diante de Deus pela oração e súplica, com ação de graças.",
                    reference = "Filipenses 4:6",
                    category = "ORAÇÃO"
                ),
                VerseEntity(
                    text = "Posso todas as coisas naquele que me fortalece.",
                    reference = "Filipenses 4:13",
                    category = "FÉ"
                ),
                VerseEntity(
                    text = "Confia no Senhor de todo o teu coração, e não te estribes no teu próprio entendimento.",
                    reference = "Provérbios 3:5",
                    category = "FÉ"
                ),
                VerseEntity(
                    text = "Porque Deus amou o mundo de tal maneira que deu o seu Filho unigênito, para que todo aquele que nele crê não pereça, mas tenha a vida eterna.",
                    reference = "João 3:16",
                    category = "RENOVO"
                ),
                VerseEntity(
                    text = "Vinde a mim, todos os que estais cansados e oprimidos, e eu vos aliviarei.",
                    reference = "Mateus 11:28",
                    category = "RENOVO"
                )
            )
            verseDao.insertVerses(initialVerses)

            // 3. Prayers
            val initialPrayers = listOf(
                PrayerEntity(
                    title = "Oração da Manhã: Renovação e Fé",
                    content = "Senhor Deus, ao abrir dos meus olhos nesta manhã, meu coração se enche de gratidão pelas tuas misericórdias que se renovaram sobre mim. Entrego a ti cada minuto deste dia. Guia meus passos, guarda minhas decisões e que a tua paz preencha minha mente. Que eu seja canal de bênção e do teu amor por onde eu passar. Em nome de Jesus, Amém.",
                    category = "MANHÃ",
                    isDaily = true
                ),
                PrayerEntity(
                    title = "Oração da Noite: Paz e Descanso",
                    content = "Querido Pai Celestial, o dia termina e eu venho a ti para descansar sob a sombra das tuas asas. Deposito em tuas mãos todas as minhas preocupações, ansiedades e fardos deste dia. Peço que me dês um sono reparador e que acalmes meu coração com a certeza de que tu cuidas do meu amanhã. Abençoa meu lar. Amém.",
                    category = "NOITE"
                ),
                PrayerEntity(
                    title = "Oração por Sabedoria e Direção",
                    content = "Senhor Deus, peço que me concedas sabedoria para lidar com os desafios diários. Que os meus olhos vejam as situações sob a tua perspectiva, e que as minhas palavras tragam vida e edificação. Concede-me discernimento e guia-me pelo caminho reto. Amém.",
                    category = "SABEDORIA"
                )
            )
            prayerDao.insertPrayers(initialPrayers)

            // 4. Devotionals
            val initialDevotionals = listOf(
                DevotionalEntity(
                    title = "O Milagre do Amanhecer",
                    passage = "Lamentações 3:22-23",
                    content = "O nascer de um novo dia não é apenas um evento natural, mas um lembrete vívido da graça divina. Quando Lamentações diz que as misericórdias do Senhor se renovam cada manhã, isso significa que ontem passou. Seus erros, suas falhas e suas dores do dia anterior não definem o seu hoje. Deus lhe concede uma página em branco e um suprimento fresco de amor, perdão e força. Receba esse presente com alegria e caminhe com fé, sabendo que a fidelidade de Deus é a sua rocha inabalável.",
                    prayer = "Pai celestial, obrigado pelas tuas misericórdias que se renovam hoje. Ensina-me a viver este dia na tua presença, confiando totalmente no teu amor e na tua fidelidade. Amém.",
                    dateStr = "2026-07-20"
                ),
                DevotionalEntity(
                    title = "Descanso no Bom Pastor",
                    passage = "Salmos 23:1",
                    content = "Dizer que o Senhor é o nosso pastor e nada nos faltará é uma declaração de total dependência e paz. O pastor não apenas guia as ovelhas, ele as protege de predadores, as leva a pastos verdejantes e limpa suas feridas. Muitas vezes nos preocupamos com o amanhã, acumulando ansiedades sobre provisões. Mas o nosso Pastor já conhece o caminho e nos supre no tempo exato. Descanse no cuidado dele hoje.",
                    prayer = "Amado Jesus, tu és o meu bom Pastor. Ajuda-me a ouvir a tua voz e a seguir os teus passos sem medo, descansando na tua provisão diária. Amém.",
                    dateStr = "2026-07-19"
                ),
                DevotionalEntity(
                    title = "O Escudo Contra a Dúvida",
                    passage = "Efésios 6:16",
                    content = "No combate diário da fé, somos convidados a usar o escudo da fé para apagar os dardos inflamados do inimigo. Esses dardos costumam vir disfarçados de sussurros de desespero, pensamentos de incapacidade ou medo do futuro. Quando levantamos a fé, declaramos que o que Deus diz é mais real e duradouro do que aquilo que estamos sentindo ou vivenciando momentaneamente. Erga o seu escudo e marche vitorioso.",
                    prayer = "Senhor, fortalece a minha fé. Diante das lutas e incertezas, que o meu coração permaneça firme nas tuas palavras e promessas infinitas. Amém.",
                    dateStr = "2026-07-18"
                )
            )
            devotionalDao.insertDevotionals(initialDevotionals)

            // 5. Testimonies
            testimonyDao.insertTestimony(TestimonyEntity(
                authorName = "Maria Madalena",
                authorEmail = "maria@exemplo.com",
                content = "Tive uma restauração completa na minha saúde e na minha família após um período de grandes tribulações. Deus restaurou meu lar e hoje vivemos em união e paz na presença do Senhor. Glória a Deus!"
            ))
            testimonyDao.insertTestimony(TestimonyEntity(
                authorName = "Estêvão de Souza",
                authorEmail = "estevao@exemplo.com",
                content = "Fui agraciado com uma provisão financeira milagrosa para pagar meu aluguel e minhas contas no momento exato em que tudo parecia perdido. Deus é extremamente fiel e nunca nos desampara!"
            ))

            // 6. Preload Bible chapters
            preloadBibleChapters()
        } else {
            // Guarantee existing user is logged in and has developer mode enabled for the workspace preview
            if (!existingUser.isLoggedIn || !existingUser.devModeEnabled) {
                userDao.insertUser(existingUser.copy(isLoggedIn = true, devModeEnabled = true))
            }
        }
    }

    private suspend fun preloadBibleChapters() {
        val ch23 = BibleChapterEntity(
            book = "Salmos",
            chapter = 23,
            contentJson = """
                [
                  {"number":1,"text":"O Senhor é o meu pastor, nada me faltará."},
                  {"number":2,"text":"Deitar-me faz em verdes pastos, guia-me mansamente a águas tranquilas."},
                  {"number":3,"text":"Restaura a minha alma; guia-me pelas veredas da justiça, por amor do seu nome."},
                  {"number":4,"text":"Ainda que eu andasse pelo vale da sombra da morte, não temeria mal algum, porque tu estás comigo; a tua vara e o teu cajado me consolam."},
                  {"number":5,"text":"Preparas uma mesa perante mim na presença dos meus inimigos, unges a minha cabeça com óleo, o meu cálice transborda."},
                  {"number":6,"text":"Certamente que a bondade e a misericórdia me seguirão todos os dias da minha vida; e habitarei na casa do Senhor por longos dias."}
                ]
            """.trimIndent()
        )
        bibleChapterDao.insertChapter(ch23)

        val ch91 = BibleChapterEntity(
            book = "Salmos",
            chapter = 91,
            contentJson = """
                [
                  {"number":1,"text":"Aquele que habita no esconderijo do Altíssimo, à sombra do Onipotente descansará."},
                  {"number":2,"text":"Direi do Senhor: Ele é o meu Deus, o meu refúgio, a minha fortaleza, e nele confiarei."},
                  {"number":3,"text":"Porque ele te livrará do laço do passarinheiro, e da peste perniciosa."},
                  {"number":4,"text":"Ele te cobrirá com as suas penas, e debaixo das suas asas te confiarás; a sua verdade será o teu escudo e broquel."},
                  {"number":5,"text":"Não terás medo dos terrores da noite, nem da seta que voa de dia,"},
                  {"number":6,"text":"Nem da peste que anda na escuridão, nem da mortandade que assola ao meio-dia."},
                  {"number":7,"text":"Mil cairão ao teu lado, e dez mil à tua direita, mas não chegará a ti."},
                  {"number":8,"text":"Somente com os teus olhos contemplarás, e verás a recompensa dos ímpios."},
                  {"number":9,"text":"Porque tu, ó Senhor, és o meu refúgio. No Altíssimo fizeste a tua habitação."},
                  {"number":10,"text":"Nenhum mal te sucederá, nem praga alguma chegará à tua tenda."},
                  {"number":11,"text":"Porque aos seus anjos dará ordem a teu respeito, para te guardarem em todos os teus caminhos."},
                  {"number":12,"text":"Eles te sustentarão nas suas mãos, para que não tropeces com o teu pé em pedra."},
                  {"number":13,"text":"Pisarás o leão e a áspide; calcarás aos pés o filho do leão e a serpente."},
                  {"number":14,"text":"Porquanto tão encarecidamente me amou, também eu o livrarei; pô-lo-ei em retiro alto, porque conheceu o meu nome."},
                  {"number":15,"text":"Ele me invocará, e eu lhe responderei; estarei com ele na angústia; dela o retirarei, e o glorificarei."},
                  {"number":16,"text":"Fartá-lo-ei com longura de dias, e lhe mostrarei a minha salvação."}
                ]
            """.trimIndent()
        )
        bibleChapterDao.insertChapter(ch91)

        val ch3 = BibleChapterEntity(
            book = "João",
            chapter = 3,
            contentJson = """
                [
                  {"number":16,"text":"Porque Deus amou o mundo de tal maneira que deu o seu Filho unigênito, para que todo aquele que nele crê não pereça, mas tenha a vida eterna."},
                  {"number":17,"text":"Porque Deus enviou o seu Filho ao mundo, não para que condenasse o mundo, mas para que o mundo fosse salvo por ele."}
                ]
            """.trimIndent()
        )
        bibleChapterDao.insertChapter(ch3)
    }

    private fun getOfflineBibleFallback(book: String, chapter: Int): String? {
        // Fallback offline content if not preloaded in Room yet
        if (book == "Salmos" && chapter == 23) {
            return """
                [
                  {"number":1,"text":"O Senhor é o meu pastor, nada me faltará."},
                  {"number":2,"text":"Deitar-me faz em verdes pastos, guia-me mansamente a águas tranquilas."}
                ]
            """.trimIndent()
        }
        return null
    }

    // --- Dynamic AI Generation & Refresh Actions ---
    /**
     * Uses Gemini to generate a brand new, highly inspiring devotional for today!
     * Saves it in local Room database so it is saved in history.
     */
    suspend fun generateNewDailyDevotional(): Boolean = withContext(Dispatchers.IO) {
        if (!GeminiService.isApiKeyAvailable()) return@withContext false

        val prompt = """
            Escreva um devocional cristão edificante e profundo para hoje.
            O devocional deve incluir:
            1. Um título inspirador.
            2. Uma passagem bíblica base (com livro, capítulo e versículos).
            3. Um texto de reflexão prática e profunda (2-3 parágrafos).
            4. Uma oração final de encerramento relacionada ao tema.
            Retorne o resultado estritamente em formato JSON, exatamente como este modelo abaixo (não use blocos markdown ```json ou ```):
            {
              "title": "Título do Devocional",
              "passage": "Livro Capítulo:Versículos",
              "content": "Texto reflexivo do devocional...",
              "prayer": "Texto da oração final..."
            }
        """.trimIndent()

        val systemInstruction = "Você é um pastor e autor cristão que escreve devocionais profundos, edificantes e retorna estritamente JSON puro sem formatação markdown."
        val response = GeminiService.generateText(prompt, systemInstruction)
        if (response.startsWith("ERROR") || response == "API_KEY_MISSING") return@withContext false

        var cleanJson = response.trim()
        if (cleanJson.startsWith("```")) {
            cleanJson = cleanJson.replace("```json", "").replace("```", "").trim()
        }

        try {
            val obj = JSONObject(cleanJson)
            val title = obj.optString("title", "Reflexão Diária")
            val passage = obj.optString("passage", "Salmos 119:105")
            val content = obj.optString("content", "")
            val prayer = obj.optString("prayer", "")

            val dev = DevotionalEntity(
                title = title,
                passage = passage,
                content = content,
                prayer = prayer,
                dateStr = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
            )
            devotionalDao.insertDevotionals(listOf(dev))
            return@withContext true
        } catch (e: Exception) {
            Log.e("Repository", "Failed parsing generated devotional JSON: $response", e)
            return@withContext false
        }
    }

    /**
     * Generates a brand new custom prayer using Gemini!
     */
    suspend fun generateNewDailyPrayer(): Boolean = withContext(Dispatchers.IO) {
        if (!GeminiService.isApiKeyAvailable()) return@withContext false

        val prompt = """
            Gere uma bela e profunda oração de oração de intercessão ou petição para fortalecer o espírito dos fiéis.
            Retorne o resultado no formato JSON estrito abaixo, sem blocos de código ou markdown:
            {
              "title": "Título da Oração",
              "content": "Corpo completo da oração...",
              "category": "RENOVO"
            }
        """.trimIndent()

        val systemInstruction = "Você é um homem de oração e intercessor que escreve orações comoventes e poéticas em português, retornando estritamente JSON sem formatação."
        val response = GeminiService.generateText(prompt, systemInstruction)
        if (response.startsWith("ERROR") || response == "API_KEY_MISSING") return@withContext false

        var cleanJson = response.trim()
        if (cleanJson.startsWith("```")) {
            cleanJson = cleanJson.replace("```json", "").replace("```", "").trim()
        }

        try {
            val obj = JSONObject(cleanJson)
            val title = obj.optString("title", "Oração de Poder")
            val content = obj.optString("content", "")
            val category = obj.optString("category", "RENOVO")

            val prayer = PrayerEntity(
                title = title,
                content = content,
                category = category,
                isDaily = true
            )
            prayerDao.resetDailyFlags()
            prayerDao.insertPrayer(prayer)
            return@withContext true
        } catch (e: Exception) {
            Log.e("Repository", "Failed to parse prayer JSON: $response", e)
            return@withContext false
        }
    }

    /**
     * Generates a brand new verse using Gemini!
     */
    suspend fun generateNewDailyVerse(): Boolean = withContext(Dispatchers.IO) {
        if (!GeminiService.isApiKeyAvailable()) return@withContext false

        val prompt = """
            Selecione e retorne um versículo bíblico inspirador e confortante (de preferência de Lamentações, Salmos, Isaías, ou do Novo Testamento) sobre misericórdia, graça, renovo ou amor.
            Retorne o resultado no formato JSON estrito abaixo, sem blocos de código ou markdown:
            {
              "text": "Texto completo do versículo na Bíblia King James em português...",
              "reference": "Nome do Livro Capítulo:Versículo",
              "category": "RENOVO"
            }
        """.trimIndent()

        val systemInstruction = "Você é um conhecedor das escrituras que seleciona versículos profundamente edificantes e retorna apenas JSON."
        val response = GeminiService.generateText(prompt, systemInstruction)
        if (response.startsWith("ERROR") || response == "API_KEY_MISSING") return@withContext false

        var cleanJson = response.trim()
        if (cleanJson.startsWith("```")) {
            cleanJson = cleanJson.replace("```json", "").replace("```", "").trim()
        }

        try {
            val obj = JSONObject(cleanJson)
            val text = obj.optString("text", "")
            val ref = obj.optString("reference", "")
            val cat = obj.optString("category", "RENOVO")

            val verse = VerseEntity(
                text = text,
                reference = ref,
                category = cat,
                isDaily = true
            )
            verseDao.resetDailyFlags()
            verseDao.insertVerse(verse)
            return@withContext true
        } catch (e: Exception) {
            Log.e("Repository", "Failed to parse verse JSON: $response", e)
            return@withContext false
        }
    }
}

// Light model representing a Bible verse in readers
data class VerseModel(
    val number: Int,
    val text: String
)

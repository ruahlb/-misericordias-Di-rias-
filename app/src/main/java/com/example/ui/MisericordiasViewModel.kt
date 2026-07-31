package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MisericordiasViewModel(private val repository: MisericordiasRepository) : ViewModel() {

    // --- Database state flows ---
    val user = repository.user.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val testimonies = repository.testimonies.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val devotionals = repository.devotionals.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val allVerses = repository.allVerses.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val favoriteVerses = repository.favoriteVerses.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val dailyVerse = repository.dailyVerse.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val allPrayers = repository.allPrayers.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val favoritePrayers = repository.favoritePrayers.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val dailyPrayer = repository.dailyPrayer.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    // --- UI/Navigation States ---
    private val _currentRoute = MutableStateFlow("home")
    val currentRoute = _currentRoute.asStateFlow()

    // --- Bible Reader States ---
    private val _selectedBook = MutableStateFlow("Salmos")
    val selectedBook = _selectedBook.asStateFlow()

    private val _selectedChapter = MutableStateFlow(23)
    val selectedChapter = _selectedChapter.asStateFlow()

    private val _bibleVerses = MutableStateFlow<List<VerseModel>>(emptyList())
    val bibleVerses = _bibleVerses.asStateFlow()

    private val _isBibleLoading = MutableStateFlow(false)
    val isBibleLoading = _isBibleLoading.asStateFlow()

    // --- Daily Quote Refreshing state ---
    private val _isGenerating = MutableStateFlow(false)
    val isGenerating = _isGenerating.asStateFlow()

    private val _generationMessage = MutableStateFlow<String?>(null)
    val generationMessage = _generationMessage.asStateFlow()

    // --- Testimony form input states ---
    val testimonyName = MutableStateFlow("")
    val testimonyEmail = MutableStateFlow("")
    val testimonyContent = MutableStateFlow("")
    
    private val _isSubmittingTestimony = MutableStateFlow(false)
    val isSubmittingTestimony = _isSubmittingTestimony.asStateFlow()

    // --- Login form states ---
    val loginName = MutableStateFlow("")
    val loginEmail = MutableStateFlow("")
    val loginPassword = MutableStateFlow("")

    // --- Reader Settings (from the video!) ---
    val readerTheme = MutableStateFlow("Cosmos") // "Alvo", "Sepia", "Oliva", "Cosmos"
    val readerFontSize = MutableStateFlow("Padrão") // "Padrão", "Grande", "Enorme"
    
    // --- Developer click count to unlock dev mode ---
    private var logoClickCount = 0

    init {
        // Run database prepopulation on startup
        viewModelScope.launch {
            repository.checkAndPrepopulate()
            loadCurrentBibleChapter()
        }
    }

    fun navigateTo(route: String) {
        _currentRoute.value = route
    }

    // --- Bible Loading ---
    fun selectBibleChapter(book: String, chapter: Int) {
        _selectedBook.value = book
        _selectedChapter.value = chapter
        loadCurrentBibleChapter()
    }

    fun loadCurrentBibleChapter() {
        viewModelScope.launch {
            _isBibleLoading.value = true
            val verses = repository.getBibleChapter(_selectedBook.value, _selectedChapter.value)
            _bibleVerses.value = verses
            _isBibleLoading.value = false
        }
    }

    // --- Actions ---
    fun toggleVerseFavorite(id: Int, isFav: Boolean) {
        viewModelScope.launch {
            repository.toggleVerseFavorite(id, isFav)
        }
    }

    fun togglePrayerFavorite(id: Int, isFav: Boolean) {
        viewModelScope.launch {
            repository.togglePrayerFavorite(id, isFav)
        }
    }

    fun markDevotionalAsRead(id: Int, isRead: Boolean) {
        viewModelScope.launch {
            repository.markDevotionalAsRead(id, isRead)
        }
    }

    fun submitTestimony() {
        if (testimonyContent.value.isBlank()) return
        viewModelScope.launch {
            _isSubmittingTestimony.value = true
            val author = testimonyName.value.ifBlank { "Anônimo" }
            val email = testimonyEmail.value.ifBlank { "anonimo@misericordias.com" }
            repository.addTestimony(author, email, testimonyContent.value)
            
            // Clear inputs
            testimonyName.value = ""
            testimonyEmail.value = ""
            testimonyContent.value = ""
            _isSubmittingTestimony.value = false
        }
    }

    fun deleteTestimony(id: Int) {
        viewModelScope.launch {
            repository.deleteTestimony(id)
        }
    }

    fun performLogin() {
        if (loginName.value.isBlank() || loginEmail.value.isBlank()) return
        viewModelScope.launch {
            repository.loginUser(loginName.value, loginEmail.value)
        }
    }

    fun performLogout() {
        viewModelScope.launch {
            repository.logoutUser()
            loginName.value = ""
            loginEmail.value = ""
            loginPassword.value = ""
        }
    }

    fun setDevModeEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.setDevModeEnabled(enabled)
        }
    }

    // --- Developer Mode easter egg ---
    fun registerLogoClick() {
        logoClickCount++
        if (logoClickCount >= 7) {
            viewModelScope.launch {
                val current = user.value
                val newStatus = !(current?.devModeEnabled ?: false)
                repository.setDevModeEnabled(newStatus)
                logoClickCount = 0
            }
        }
    }

    // --- Hidden Dev Tool Actions ---
    fun triggerDevotionalGeneration() {
        viewModelScope.launch {
            _isGenerating.value = true
            _generationMessage.value = "Gerando devocional com Inteligência Artificial..."
            val success = repository.generateNewDailyDevotional()
            _isGenerating.value = false
            _generationMessage.value = if (success) "Devocional gerado com sucesso!" else "Falha ao gerar devocional. Verifique sua chave API."
        }
    }

    fun triggerPrayerGeneration() {
        viewModelScope.launch {
            _isGenerating.value = true
            _generationMessage.value = "Gerando oração com Inteligência Artificial..."
            val success = repository.generateNewDailyPrayer()
            _isGenerating.value = false
            _generationMessage.value = if (success) "Nova Oração Diária gerada!" else "Falha ao gerar oração. Verifique sua chave API."
        }
    }

    fun triggerVerseGeneration() {
        viewModelScope.launch {
            _isGenerating.value = true
            _generationMessage.value = "Selecionando novo versículo com Inteligência Artificial..."
            val success = repository.generateNewDailyVerse()
            _isGenerating.value = false
            _generationMessage.value = if (success) "Novo Versículo Diário gerado!" else "Falha ao gerar versículo. Verifique sua chave API."
        }
    }

    fun clearGenerationMessage() {
        _generationMessage.value = null
    }
}

class MisericordiasViewModelFactory(private val repository: MisericordiasRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MisericordiasViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MisericordiasViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

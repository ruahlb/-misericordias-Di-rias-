package com.example.ui

import com.example.R
import android.content.Context
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import android.content.Intent
import android.content.ClipboardManager
import android.content.ClipData
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.theme.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MisericordiasApp(viewModel: MisericordiasViewModel) {
    val currentRoute by viewModel.currentRoute.collectAsState()
    val userState by viewModel.user.collectAsState()
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val devModeActive = userState?.devModeEnabled ?: false
    var showDevPane by remember(devModeActive) { mutableStateOf(devModeActive) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = LogoBackground,
                drawerContentColor = LogoDarkBrown,
                modifier = Modifier.width(310.dp)
            ) {
                // Video Drawer Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = { coroutineScope.launch { drawerState.close() } },
                        colors = ButtonDefaults.buttonColors(containerColor = WarmCream, contentColor = LogoRoseGold),
                        shape = RoundedCornerShape(20.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                        modifier = Modifier.height(38.dp)
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Fechar", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Fechar", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "Misericórdias",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = LogoRoseGold
                        )
                        Text(
                            "SANTUÁRIO DIGITAL",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = GrayText,
                            letterSpacing = 1.2.sp
                        )
                    }
                }
                
                HorizontalDivider(color = BorderLight, modifier = Modifier.padding(vertical = 4.dp))
                
                // Scrollable 11 Drawer items exactly matching video
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    item {
                        DrawerItem(
                            label = "Bíblia King James  👑",
                            icon = Icons.Default.Book,
                            selected = currentRoute == "bible",
                            onClick = {
                                viewModel.navigateTo("bible")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Comunidade Cristã  👥",
                            icon = Icons.Default.People,
                            selected = currentRoute == "community",
                            onClick = {
                                viewModel.navigateTo("community")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Devocionais  🌸",
                            icon = Icons.Default.MenuBook,
                            selected = currentRoute == "devotionals",
                            onClick = {
                                viewModel.navigateTo("devotionals")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Palavra & Temas  📖",
                            icon = Icons.Default.AutoStories,
                            selected = currentRoute == "themes",
                            onClick = {
                                viewModel.navigateTo("themes")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Frases de Fé  💬",
                            icon = Icons.Default.FormatQuote,
                            selected = currentRoute == "phrases",
                            onClick = {
                                viewModel.navigateTo("phrases")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Louvores  🎵",
                            icon = Icons.Default.MusicNote,
                            selected = currentRoute == "praise",
                            onClick = {
                                viewModel.navigateTo("praise")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Planner Cristão  📅",
                            icon = Icons.Default.CalendarToday,
                            selected = currentRoute == "planner",
                            onClick = {
                                viewModel.navigateTo("planner")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Pedidos de Oração  🙏",
                            icon = Icons.Default.VolunteerActivism,
                            selected = currentRoute == "prayers",
                            onClick = {
                                viewModel.navigateTo("prayers")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Perfil Cristão  👤",
                            icon = Icons.Default.Person,
                            selected = currentRoute == "profile",
                            onClick = {
                                viewModel.navigateTo("profile")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Configurações  ⚙️",
                            icon = Icons.Default.Settings,
                            selected = currentRoute == "settings",
                            onClick = {
                                viewModel.navigateTo("settings")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                    item {
                        DrawerItem(
                            label = "Sair  🚪",
                            icon = Icons.Default.ExitToApp,
                            selected = false,
                            onClick = {
                                viewModel.performLogout()
                                viewModel.navigateTo("profile")
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }

                    if (devModeActive) {
                        item {
                            HorizontalDivider(color = BorderLight, modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp))
                            DrawerItem(
                                label = "Painel Dev  🛡️",
                                icon = Icons.Default.Build,
                                selected = currentRoute == "developer",
                                onClick = {
                                    viewModel.navigateTo("developer")
                                    coroutineScope.launch { drawerState.close() }
                                }
                            )
                        }
                    }
                }

                // Footer version matching video
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "v1.0.42_md",
                        fontSize = 9.sp,
                        color = GrayText.copy(alpha = 0.5f),
                        letterSpacing = 1.sp
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = LogoGold,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Misericórdias Diárias",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 19.sp,
                                color = LogoDarkBrown
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = { coroutineScope.launch { drawerState.open() } },
                            modifier = Modifier.testTag("menu_button")
                        ) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu Lateral", tint = LogoDarkBrown)
                        }
                    },
                    actions = {
                        IconButton(onClick = { shareApp(context) }) {
                            Icon(Icons.Default.Share, contentDescription = "Compartilhar App", tint = LogoDarkBrown)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = LogoBackground
                    )
                )
            },
            bottomBar = {
                // High-fidelity simplified bottom bar with only one single 'Menu' tab as requested
                Surface(
                    color = White,
                    tonalElevation = 8.dp,
                    border = BorderStroke(1.dp, BorderLight),
                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { viewModel.navigateTo("topics") },
                            modifier = Modifier
                                .fillMaxHeight()
                                .padding(vertical = 4.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Menu,
                                    contentDescription = "Menu Principal",
                                    tint = if (currentRoute == "topics") LogoGold else GrayText,
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    "Menu",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (currentRoute == "topics") LogoGold else GrayText
                                )
                            }
                        }
                    }
                }
            },
            containerColor = LogoBackground
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                // Full screen premium layout (without split pane)
                AnimatedContent(
                    targetState = currentRoute,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(220))
                    },
                    label = "screen_transition"
                ) { route ->
                    when (route) {
                        "home" -> HomeScreen(viewModel)
                        "bible" -> BibleScreen(viewModel)
                        "community" -> CommunityScreen(viewModel)
                        "devotionals" -> DevotionalsScreen(viewModel)
                        "themes" -> ThemesScreen(viewModel)
                        "phrases" -> PhrasesScreen(viewModel)
                        "praise" -> PraiseScreen(viewModel)
                        "planner" -> PlannerScreen(viewModel)
                        "prayers" -> PrayersScreen(viewModel)
                        "profile" -> ProfileLoginScreen(viewModel)
                        "settings" -> SettingsScreen(viewModel)
                        "developer" -> DeveloperScreen(viewModel)
                        "topics" -> TopicsScreen(viewModel)
                        else -> HomeScreen(viewModel)
                    }
                }
            }
        }
    }

    // Share Dialog
    globalSharingText?.let { textToShare ->
        AlertDialog(
            onDismissRequest = { globalSharingText = null },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = null,
                        tint = LogoGold
                    )
                    Text(
                        text = "Compartilhar",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = LogoDarkBrown
                    )
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    // Text preview box
                    Card(
                        colors = CardDefaults.cardColors(containerColor = WarmCream.copy(alpha = 0.4f)),
                        border = BorderStroke(1.dp, BorderLight),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 120.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(12.dp)
                                .verticalScroll(rememberScrollState())
                        ) {
                            Text(
                                text = textToShare,
                                fontSize = 12.sp,
                                color = LogoDarkBrown,
                                fontStyle = FontStyle.Italic
                            )
                        }
                    }

                    Text(
                        text = "Escolha como deseja compartilhar:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = GrayText
                    )

                    // Grid/Row of direct social share options
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        // WhatsApp
                        SocialShareIcon(
                            appName = "WhatsApp",
                            color = Color(0xFF25D366),
                            text = "WA",
                            onClick = {
                                shareToApp(context, "com.whatsapp", textToShare, "WhatsApp")
                                globalSharingText = null
                            }
                        )

                        // Telegram
                        SocialShareIcon(
                            appName = "Telegram",
                            color = Color(0xFF0088cc),
                            text = "TG",
                            onClick = {
                                shareToApp(context, "org.telegram.messenger", textToShare, "Telegram")
                                globalSharingText = null
                            }
                        )

                        // Instagram
                        SocialShareIcon(
                            appName = "Instagram",
                            color = Color(0xFFE1306C),
                            text = "IG",
                            onClick = {
                                copyAndOpenApp(context, "com.instagram.android", textToShare, "Instagram")
                                globalSharingText = null
                            }
                        )

                        // TikTok
                        SocialShareIcon(
                            appName = "TikTok",
                            color = Color(0xFF000000),
                            text = "TT",
                            onClick = {
                                copyAndOpenApp(context, "com.zhiliaoapp.musically", textToShare, "TikTok")
                                globalSharingText = null
                            }
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        // Copy to clipboard
                        Button(
                            onClick = {
                                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                val clip = ClipData.newPlainText("Misericórdias Diárias", textToShare)
                                clipboard.setPrimaryClip(clip)
                                Toast.makeText(context, "Copiado para a área de transferência!", Toast.LENGTH_SHORT).show()
                                globalSharingText = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = WarmCream, contentColor = LogoDarkBrown),
                            modifier = Modifier.weight(1f).padding(end = 4.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Copiar", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }

                        // System Share (Mais opções)
                        Button(
                            onClick = {
                                val sendIntent = Intent().apply {
                                    action = Intent.ACTION_SEND
                                    putExtra(Intent.EXTRA_TEXT, textToShare)
                                    type = "text/plain"
                                }
                                val shareIntent = Intent.createChooser(sendIntent, "Compartilhar via")
                                context.startActivity(shareIntent)
                                globalSharingText = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = LogoGold, contentColor = White),
                            modifier = Modifier.weight(1.2f).padding(start = 4.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp), tint = White)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Mais Opções", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { globalSharingText = null }) {
                    Text("Fechar", color = LogoRoseGold, fontWeight = FontWeight.Bold)
                }
            },
            containerColor = LogoBackground,
            shape = RoundedCornerShape(20.dp)
        )
    }
}

// --- Common UI Components ---

@Composable
fun DrawerHeader(viewModel: MisericordiasViewModel) {
    val userState by viewModel.user.collectAsState()
    val context = LocalContext.current
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        // Aesthetic representation of the logo
        Box(
            modifier = Modifier
                .size(72.dp)
                .shadow(4.dp, CircleShape)
                .background(White, CircleShape)
                .clip(CircleShape)
                .clickable { viewModel.registerLogoClick() },
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = LogoGold,
                    modifier = Modifier.size(24.dp)
                )
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    tint = LogoRosePink,
                    modifier = Modifier.size(12.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Misericórdias",
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            color = LogoDarkBrown
        )
        Text(
            text = "Diárias",
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
            fontSize = 20.sp,
            color = LogoRoseGold,
            modifier = Modifier.offset(y = (-4).dp)
        )
        Text(
            text = "FÉ • ORAÇÃO • RENOVO",
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = GrayText,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))
        if (userState?.isLoggedIn == true) {
            Text(
                text = "Olá, ${userState?.name}!",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = LogoDarkBrown
            )
            Text(
                text = userState?.email ?: "",
                fontSize = 12.sp,
                color = GrayText
            )
        } else {
            Text(
                text = "Seja bem-vindo(a)!",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = LogoDarkBrown
            )
            Text(
                text = "Entre na sua conta para salvar favoritos",
                fontSize = 11.sp,
                color = GrayText
            )
        }
    }
}

@Composable
fun DrawerItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    NavigationDrawerItem(
        label = { Text(label, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal) },
        selected = selected,
        onClick = onClick,
        icon = { Icon(icon, contentDescription = null) },
        colors = NavigationDrawerItemDefaults.colors(
            unselectedContainerColor = Color.Transparent,
            selectedContainerColor = WarmCream,
            selectedIconColor = LogoDarkBrown,
            selectedTextColor = LogoDarkBrown,
            unselectedIconColor = LogoRoseGold,
            unselectedTextColor = LogoDarkBrown
        ),
        modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
    )
}

// --- 1. HOME SCREEN ---

@Composable
fun HomeScreen(viewModel: MisericordiasViewModel) {
    val dailyVerse by viewModel.dailyVerse.collectAsState()
    val dailyPrayer by viewModel.dailyPrayer.collectAsState()
    val devotionals by viewModel.devotionals.collectAsState()
    val userState by viewModel.user.collectAsState()
    val context = LocalContext.current

    // Login Form State
    val loginNameInput by viewModel.loginName.collectAsState()
    val loginPasswordInput by viewModel.loginPassword.collectAsState()
    var isPasswordVisible by remember { mutableStateOf(false) }

    // Font size scaling
    val activeFontSize by viewModel.readerFontSize.collectAsState()
    
    // Scale helper
    val scaleText: (Float) -> androidx.compose.ui.unit.TextUnit = { base ->
        val factor = when (activeFontSize) {
            "Grande" -> 1.25f
            "Enorme" -> 1.5f
            else -> 1.0f
        }
        (base * factor).sp
    }

    val latestDevotional = devotionals.firstOrNull()

    // Light theme definitions to match user's screenshot perfectly!
    val LightBg = Color(0xFFFFFBF8)
    val CardWhite = Color(0xFFFFFFFF)
    val TextCharcoal = Color(0xFF2D2522)
    val TextRoseGold = Color(0xFFC08A7C)
    val TextGold = Color(0xFFC4A475)
    val LightBorder = Color(0xFFEFE8E2)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBg)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 32.dp, top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. TAMANHO DO TEXTO PILL/CARD
            item {
                Surface(
                    onClick = {
                        viewModel.readerFontSize.value = when (activeFontSize) {
                            "Padrão" -> "Grande"
                            "Grande" -> "Enorme"
                            else -> "Padrão"
                        }
                    },
                    color = CardWhite,
                    shape = RoundedCornerShape(50.dp),
                    border = BorderStroke(1.dp, TextGold.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .fillMaxWidth(0.95f)
                        .height(56.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "T",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextRoseGold,
                                modifier = Modifier.padding(end = 12.dp)
                            )
                            Text(
                                text = "Tamanho do Texto:",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextCharcoal
                            )
                        }
                        
                        val labelText = when (activeFontSize) {
                            "Grande" -> "GRANDE A+"
                            "Enorme" -> "MAIOR A++"
                            else -> "PADRÃO A"
                        }
                        
                        Text(
                            text = labelText,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextRoseGold
                        )
                    }
                }
            }

            // 2. LOGO CIRCULAR (as in the screenshot!)
            item {
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .size(130.dp)
                        .shadow(4.dp, CircleShape)
                        .background(CardWhite, CircleShape)
                        .border(1.dp, TextGold.copy(alpha = 0.4f), CircleShape)
                        .clip(CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(8.dp)
                    ) {
                        // Leaf branch top
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Spa,
                                contentDescription = null,
                                tint = TextRoseGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = TextGold,
                                modifier = Modifier.size(10.dp)
                            )
                            Icon(
                                imageVector = Icons.Default.Spa,
                                contentDescription = null,
                                tint = TextRoseGold,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(2.dp))
                        
                        Text(
                            text = "Misericórdias",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = TextCharcoal,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Diárias",
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = TextRoseGold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.offset(y = (-2).dp)
                        )
                        
                        Spacer(modifier = Modifier.height(2.dp))
                        
                        // Dove & bible representation
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Book,
                                contentDescription = null,
                                tint = TextGold,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = null,
                                tint = TextRoseGold,
                                modifier = Modifier.size(10.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(2.dp))
                        
                        Text(
                            text = "FÉ • ORAÇÃO • RENOVO",
                            fontSize = 7.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextCharcoal.copy(alpha = 0.6f),
                            letterSpacing = 0.5.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // 3. MAJESTIC TITLES
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Misericórdias",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = scaleText(32f),
                        color = TextCharcoal,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Diárias",
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.Bold,
                        fontSize = scaleText(30f),
                        color = TextCharcoal,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.offset(y = (-4).dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "SANTUÁRIO DE ESPIRITUALIDADE",
                        fontSize = scaleText(12f),
                        fontWeight = FontWeight.Bold,
                        color = TextGold,
                        letterSpacing = 1.8.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Premium Watercolor Banner
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, LightBorder),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_mercy_banner),
                            contentDescription = "Santuário Misericórdias Diárias",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        
                        // Subtle gradient overlay to guarantee text readability
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            Color.Black.copy(alpha = 0.55f)
                                        )
                                    )
                                )
                        )
                        
                        // Overlay Text
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                        ) {
                            Text(
                                text = "“As Suas misericórdias renovam-se a cada manhã.”",
                                fontFamily = FontFamily.Serif,
                                fontStyle = FontStyle.Italic,
                                fontSize = scaleText(14f),
                                color = Color.White,
                                fontWeight = FontWeight.Medium,
                                style = androidx.compose.ui.text.TextStyle(
                                    shadow = androidx.compose.ui.graphics.Shadow(
                                        color = Color.Black.copy(alpha = 0.7f),
                                        offset = androidx.compose.ui.geometry.Offset(1f, 1f),
                                        blurRadius = 4f
                                    )
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "LAMENTAÇÕES 3:22-23",
                                fontSize = scaleText(10f),
                                fontWeight = FontWeight.Bold,
                                color = TextGold,
                                letterSpacing = 1.5.sp
                            )
                        }
                    }
                }
            }

            // 4. BIBLE VERSE OF THE DAY (from Lamentations!)
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, LightBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (dailyVerse != null) {
                            Text(
                                text = "“${dailyVerse?.text}”",
                                fontFamily = FontFamily.Serif,
                                fontStyle = FontStyle.Italic,
                                fontSize = scaleText(16f),
                                lineHeight = scaleText(23f).value.sp,
                                color = TextCharcoal,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "— ${dailyVerse?.reference}",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = scaleText(13f),
                                color = TextRoseGold,
                                textAlign = TextAlign.Center
                            )
                        } else {
                            Text(
                                text = "“As misericórdias do Senhor são a causa de não sermos consumidos, porque as suas compaixões não têm fim; renovam-se cada manhã.”",
                                fontFamily = FontFamily.Serif,
                                fontStyle = FontStyle.Italic,
                                fontSize = scaleText(16f),
                                lineHeight = scaleText(23f).value.sp,
                                color = TextCharcoal,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "— Lamentações 3:22-23",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = scaleText(13f),
                                color = TextRoseGold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // --- CONDITION BASED ON USER LOGGED-IN STATUS ---
            if (userState?.isLoggedIn == false) {
                // USER IS NOT LOGGED IN -> DISPLAY HIGH-FIDELITY LOGIN FORM
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        shape = RoundedCornerShape(24.dp),
                        border = BorderStroke(1.5.dp, TextGold.copy(alpha = 0.3f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = TextRoseGold,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Acesso ao Diário",
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = scaleText(18f),
                                    color = TextCharcoal
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(16.dp))

                            // Name Input
                            OutlinedTextField(
                                value = loginNameInput,
                                onValueChange = { viewModel.loginName.value = it },
                                label = { Text("Nome do Usuário") },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        tint = TextGold
                                    )
                                },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = TextRoseGold,
                                    unfocusedBorderColor = LightBorder,
                                    focusedLabelColor = TextRoseGold,
                                    unfocusedLabelColor = GrayText,
                                    focusedTextColor = TextCharcoal,
                                    unfocusedTextColor = TextCharcoal,
                                    focusedContainerColor = LightBg,
                                    unfocusedContainerColor = LightBg
                                )
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Password Input (as requested!)
                            OutlinedTextField(
                                value = loginPasswordInput,
                                onValueChange = { viewModel.loginPassword.value = it },
                                label = { Text("Senha de Acesso") },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Lock,
                                        contentDescription = null,
                                        tint = TextGold
                                    )
                                },
                                trailingIcon = {
                                    IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                                        Icon(
                                            imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                            contentDescription = if (isPasswordVisible) "Ocultar senha" else "Mostrar senha",
                                            tint = GrayText
                                        )
                                    }
                                },
                                visualTransformation = if (isPasswordVisible) androidx.compose.ui.text.input.VisualTransformation.None else androidx.compose.ui.text.input.PasswordVisualTransformation(),
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = TextRoseGold,
                                    unfocusedBorderColor = LightBorder,
                                    focusedLabelColor = TextRoseGold,
                                    unfocusedLabelColor = GrayText,
                                    focusedTextColor = TextCharcoal,
                                    unfocusedTextColor = TextCharcoal,
                                    focusedContainerColor = LightBg,
                                    unfocusedContainerColor = LightBg
                                )
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Button(
                                onClick = {
                                    if (loginNameInput.isNotBlank()) {
                                        // Auto-generate email based on name to keep DB happy
                                        viewModel.loginEmail.value = "${loginNameInput.replace(" ", "").lowercase()}@misericordias.com"
                                        viewModel.performLogin()
                                    }
                                },
                                enabled = loginNameInput.isNotBlank() && loginPasswordInput.isNotBlank(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = TextCharcoal,
                                    contentColor = PureWhite
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = "Entrar no Santuário",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Text(
                                text = "Insira seu nome e uma senha de sua preferência para iniciar o seu diário devocional.",
                                fontSize = scaleText(11f),
                                color = GrayText,
                                textAlign = TextAlign.Center,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            } else {
                // USER IS LOGGED IN -> DISPLAY SECTIONS AND USER GREETING
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, LightBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Olá, ${userState?.name}! ✨",
                                fontSize = scaleText(17f),
                                fontWeight = FontWeight.Bold,
                                color = TextCharcoal,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Seja bem-vindo de volta ao seu refúgio diário de espiritualidade.",
                                fontSize = scaleText(12f),
                                color = GrayText,
                                textAlign = TextAlign.Center,
                                lineHeight = 18.sp
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            // Simple quick logout button
                            TextButton(
                                onClick = { viewModel.performLogout() }
                            ) {
                                Icon(Icons.Default.Logout, contentDescription = "Sair", tint = TextRoseGold, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Usar outro usuário", color = TextRoseGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // 5. SACRED ACTIONS GRID IN LIGHT DESIGN (from the photo!)
                item {
                    SacredActionsGrid(viewModel)
                }

                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0EA)),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Color(0xFFE2948A).copy(alpha = 0.5f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "FÉ QUE INSPIRA, PALAVRA QUE TRANSFORMA\nE UM PLANO PARA UMA VIDA COM PROPÓSITO! ❤️",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2D2522),
                                textAlign = TextAlign.Center,
                                letterSpacing = 0.5.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Misericórdias novas se renovam a cada manhã! 🌸",
                                fontFamily = FontFamily.Serif,
                                fontStyle = FontStyle.Italic,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFFCE6A6B),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                // 6. DAILY PRAYER IN LIGHT STYLE
                item {
                    SectionHeaderLight(title = "Oração Diária", icon = Icons.Default.Favorite, color = TextRoseGold)
                    
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, LightBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            if (dailyPrayer != null) {
                                Text(
                                    text = dailyPrayer!!.title,
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = scaleText(17f),
                                    color = TextCharcoal
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = dailyPrayer!!.content,
                                    fontSize = scaleText(13.sp.value),
                                    lineHeight = scaleText(19f).value.sp,
                                    color = TextCharcoal.copy(alpha = 0.85f),
                                    fontStyle = FontStyle.Italic
                                )
                            } else {
                                Text(
                                    text = "Oração não disponível.",
                                    fontSize = 14.sp,
                                    color = GrayText
                                )
                            }
                        }
                    }
                }

                // 7. DEVOCIONAL DE HOJE IN LIGHT STYLE
                if (latestDevotional != null) {
                    item {
                        SectionHeaderLight(title = "Devocional de Hoje", icon = Icons.Default.MenuBook, color = TextGold)
                        
                        Card(
                            colors = CardDefaults.cardColors(containerColor = CardWhite),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, LightBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.navigateTo("devotionals") }
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = latestDevotional!!.title,
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = scaleText(17f),
                                    color = TextCharcoal
                                )
                                Text(
                                    text = latestDevotional!!.passage,
                                    fontFamily = FontFamily.Serif,
                                    fontStyle = FontStyle.Italic,
                                    fontSize = scaleText(12f),
                                    color = TextRoseGold,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                                Text(
                                    text = latestDevotional!!.content,
                                    fontSize = scaleText(13.sp.value),
                                    maxLines = 4,
                                    lineHeight = scaleText(19f).value.sp,
                                    color = TextCharcoal.copy(alpha = 0.75f)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Toque para ler devocional completo e oração...",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextRoseGold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LightQuickAction(icon: ImageVector, label: String, onClick: () -> Unit, accentColor: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(accentColor.copy(alpha = 0.15f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = label, tint = accentColor, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2522))
    }
}

data class SacredAction(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val color: Color,
    val route: String
)

@Composable
fun SacredActionsGrid(viewModel: MisericordiasViewModel) {
    val items = listOf(
        SacredAction(
            title = "DEVOCIONAIS",
            description = "Inspiração diária para o seu coração",
            icon = Icons.Default.FilterVintage,
            color = Color(0xFFCE6A6B),
            route = "devotionals"
        ),
        SacredAction(
            title = "PALAVRA",
            description = "Estudos, planos de leitura e muito mais",
            icon = Icons.Default.Book,
            color = Color(0xFF8B9B85),
            route = "bible"
        ),
        SacredAction(
            title = "FRASES",
            description = "Mensagens de fé para edificar seu dia",
            icon = Icons.Default.Favorite,
            color = Color(0xFFE2948A),
            route = "phrases"
        ),
        SacredAction(
            title = "LOUVORES",
            description = "Adoração que toca a alma",
            icon = Icons.Default.MusicNote,
            color = Color(0xFFC4A475),
            route = "praise"
        ),
        SacredAction(
            title = "LIVROS",
            description = "Os melhores livros cristãos para você",
            icon = Icons.Default.ImportContacts,
            color = Color(0xFFE5A19C),
            route = "themes"
        ),
        SacredAction(
            title = "PLANNER",
            description = "Organize sua rotina e sua vida espiritual",
            icon = Icons.Default.EventAvailable,
            color = Color(0xFF94A790),
            route = "planner"
        ),
        SacredAction(
            title = "PEDIDOS DE ORAÇÃO",
            description = "Coloque nas mãos de Deus e veja milagres",
            icon = Icons.Default.VolunteerActivism,
            color = Color(0xFFE5A19C),
            route = "prayers"
        ),
        SacredAction(
            title = "FAVORITOS",
            description = "Salve o que toca seu coração",
            icon = Icons.Default.Star,
            color = Color(0xFF8B9B85),
            route = "phrases"
        ),
        SacredAction(
            title = "LEMBRETES",
            description = "Nunca esqueça seu tempo com Deus",
            icon = Icons.Default.Notifications,
            color = Color(0xFFE2948A),
            route = "settings"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Lay out in 3 rows
        for (rowIndex in 0..2) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (colIndex in 0..2) {
                    val itemIndex = rowIndex * 3 + colIndex
                    if (itemIndex < items.size) {
                        val action = items[itemIndex]
                        Card(
                            colors = CardDefaults.cardColors(containerColor = White),
                            border = BorderStroke(1.dp, BorderLight),
                            shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(125.dp)
                                .clickable { viewModel.navigateTo(action.route) }
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .background(action.color.copy(alpha = 0.15f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = action.icon,
                                        contentDescription = action.title,
                                        tint = action.color,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = action.title,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF2D2522),
                                    textAlign = TextAlign.Center,
                                    letterSpacing = 0.3.sp,
                                    maxLines = 1
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = action.description,
                                    fontSize = 7.5.sp,
                                    color = Color(0xFF756865),
                                    textAlign = TextAlign.Center,
                                    lineHeight = 10.sp,
                                    maxLines = 2,
                                    modifier = Modifier.padding(horizontal = 2.dp)
                                )
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun SectionHeaderLight(title: String, icon: ImageVector, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp, bottom = 4.dp)
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = title,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = Color(0xFF2D2522)
        )
    }
}

@Composable
fun QuickActionItem(icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(WarmCream, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = label, tint = LogoDarkBrown)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = LogoDarkBrown)
    }
}

@Composable
fun SectionHeader(title: String, icon: ImageVector) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp, bottom = 8.dp)
    ) {
        Icon(icon, contentDescription = null, tint = LogoRoseGold, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = title,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = LogoDarkBrown
        )
    }
}

// --- 2. BÍBLIA SCREEN ---

@Composable
fun BibleScreen(viewModel: MisericordiasViewModel) {
    val selectedBook by viewModel.selectedBook.collectAsState()
    val selectedChapter by viewModel.selectedChapter.collectAsState()
    val bibleVerses by viewModel.bibleVerses.collectAsState()
    val isBibleLoading by viewModel.isBibleLoading.collectAsState()
    val context = LocalContext.current

    val booksList = listOf("Salmos", "João", "Mateus", "Lamentações", "Gênesis", "Romanos", "Provérbios")
    val chaptersMap = mapOf(
        "Salmos" to listOf(23, 91, 119, 121),
        "João" to listOf(1, 3, 14, 15),
        "Mateus" to listOf(5, 6, 7),
        "Lamentações" to listOf(3),
        "Gênesis" to listOf(1, 2),
        "Romanos" to listOf(8, 12),
        "Provérbios" to listOf(3)
    )

    var showBookDropdown by remember { mutableStateOf(false) }
    var showChapterDropdown by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // Book & Chapter selectors
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Book Selector
            Box(modifier = Modifier.weight(1f)) {
                OutlinedButton(
                    onClick = { showBookDropdown = true },
                    modifier = Modifier.fillMaxWidth().testTag("book_selector"),
                    border = BorderStroke(1.dp, BorderLight),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = LogoDarkBrown)
                ) {
                    Text(selectedBook, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                }
                DropdownMenu(
                    expanded = showBookDropdown,
                    onDismissRequest = { showBookDropdown = false },
                    modifier = Modifier.background(White)
                ) {
                    booksList.forEach { bk ->
                        DropdownMenuItem(
                            text = { Text(bk, color = LogoDarkBrown) },
                            onClick = {
                                viewModel.selectBibleChapter(bk, chaptersMap[bk]?.first() ?: 1)
                                showBookDropdown = false
                            }
                        )
                    }
                }
            }

            // Chapter Selector
            Box(modifier = Modifier.weight(0.6f)) {
                OutlinedButton(
                    onClick = { showChapterDropdown = true },
                    modifier = Modifier.fillMaxWidth().testTag("chapter_selector"),
                    border = BorderStroke(1.dp, BorderLight),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = LogoDarkBrown)
                ) {
                    Text("Cap. $selectedChapter", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                }
                DropdownMenu(
                    expanded = showChapterDropdown,
                    onDismissRequest = { showChapterDropdown = false },
                    modifier = Modifier.background(White)
                ) {
                    val availableChapters = chaptersMap[selectedBook] ?: listOf(1)
                    availableChapters.forEach { ch ->
                        DropdownMenuItem(
                            text = { Text("Capítulo $ch", color = LogoDarkBrown) },
                            onClick = {
                                viewModel.selectBibleChapter(selectedBook, ch)
                                showChapterDropdown = false
                            }
                        )
                    }
                }
            }
        }

        // Share entire chapter option
        Card(
            colors = CardDefaults.cardColors(containerColor = WarmCream),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Bíblia King James (KJV)",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = LogoDarkBrown
                )
                Spacer(modifier = Modifier.weight(1f))
                TextButton(
                    onClick = {
                        val chapterContent = bibleVerses.joinToString("\n") { "${it.number}. ${it.text}" }
                        shareText(context, "Leitura Bíblica: $selectedBook $selectedChapter\n\n$chapterContent\n\nCompartilhado via App Misericórdias Diárias")
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = LogoRoseGold)
                ) {
                    Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Compartilhar Capítulo", fontSize = 12.sp)
                }
            }
        }

        // Bible verses display
        Box(
            modifier = Modifier
                .weight(1f)
                .padding(top = 8.dp)
        ) {
            if (isBibleLoading) {
                CircularProgressIndicator(
                    color = LogoRoseGold,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(bibleVerses) { verse ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = verse.number.toString(),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = LogoRoseGold,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = verse.text,
                                    fontSize = 16.sp,
                                    lineHeight = 24.sp,
                                    color = LogoDarkBrown,
                                    fontFamily = FontFamily.Serif
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    horizontalArrangement = Arrangement.End,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    IconButton(
                                        onClick = {
                                            shareText(context, "“${verse.text}” — $selectedBook $selectedChapter:${verse.number}")
                                        },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Share,
                                            contentDescription = "Compartilhar versículo",
                                            tint = LogoRoseGold,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                                HorizontalDivider(color = BorderLight, modifier = Modifier.padding(top = 8.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- 3. DEVOCIONAIS SCREEN ---

@Composable
fun DevotionalsScreen(viewModel: MisericordiasViewModel) {
    val devotionals by viewModel.devotionals.collectAsState()
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 12.dp)
    ) {
        item {
            Text(
                text = "Devocionais Diários",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = LogoDarkBrown
            )
            Text(
                text = "Meditações profundas para acalmar a alma e edificar o espírito.",
                fontSize = 14.sp,
                color = GrayText,
                modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )
        }

        items(devotionals) { devotional ->
            var expanded by remember { mutableStateOf(false) }

            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = devotional.title,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = LogoDarkBrown
                            )
                            Text(
                                text = devotional.passage,
                                fontFamily = FontFamily.Serif,
                                fontStyle = FontStyle.Italic,
                                fontSize = 13.sp,
                                color = LogoRoseGold
                            )
                        }
                        IconButton(onClick = { expanded = !expanded }) {
                            Icon(
                                imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = if (expanded) "Colapsar" else "Expandir",
                                tint = LogoDarkBrown
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = devotional.content,
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        color = GrayText,
                        maxLines = if (expanded) Int.MAX_VALUE else 3
                    )

                    if (expanded) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Card(
                            colors = CardDefaults.cardColors(containerColor = WarmCream),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.VolunteerActivism, contentDescription = null, tint = LogoRoseGold, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Oração de hoje", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = LogoDarkBrown)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = devotional.prayer,
                                    fontSize = 13.sp,
                                    fontStyle = FontStyle.Italic,
                                    color = LogoDarkBrown,
                                    lineHeight = 18.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.clickable { viewModel.markDevotionalAsRead(devotional.id, !devotional.isRead) }
                            ) {
                                Checkbox(
                                    checked = devotional.isRead,
                                    onCheckedChange = { viewModel.markDevotionalAsRead(devotional.id, it) },
                                    colors = CheckboxDefaults.colors(checkedColor = LogoRoseGold)
                                )
                                Text("Lido", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = LogoDarkBrown)
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            IconButton(
                                onClick = {
                                    shareText(
                                        context,
                                        "Devocional: ${devotional.title}\nPassagem: ${devotional.passage}\n\n${devotional.content}\n\nOração: ${devotional.prayer}\n\n(Compartilhado via App Misericórdias Diárias)"
                                    )
                                }
                            ) {
                                Icon(Icons.Default.Share, contentDescription = "Compartilhar", tint = LogoRoseGold)
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- 4. VERSÍCULOS & FRASES SCREEN ---

@Composable
fun VersesScreen(viewModel: MisericordiasViewModel) {
    val allVerses by viewModel.allVerses.collectAsState()
    val favoriteVerses by viewModel.favoriteVerses.collectAsState()
    val allPrayers by viewModel.allPrayers.collectAsState()
    val favoritePrayers by viewModel.favoritePrayers.collectAsState()
    val context = LocalContext.current

    var selectedTab by remember { mutableStateOf(0) } // 0 = Versículos, 1 = Orações, 2 = Favoritos

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = LogoBackground,
            contentColor = LogoDarkBrown,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = LogoRoseGold
                )
            }
        ) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Versículos") })
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Orações") })
            Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Favoritos") })
        }

        Spacer(modifier = Modifier.height(12.dp))

        Box(modifier = Modifier.weight(1f)) {
            when (selectedTab) {
                0 -> {
                    // Verses List
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 24.dp)
                    ) {
                        items(allVerses) { verse ->
                            VerseCard(verse, viewModel, context)
                        }
                    }
                }
                1 -> {
                    // Prayers List
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 24.dp)
                    ) {
                        items(allPrayers) { prayer ->
                            PrayerCard(prayer, viewModel, context)
                        }
                    }
                }
                2 -> {
                    // Favorites
                    if (favoriteVerses.isEmpty() && favoritePrayers.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.FavoriteBorder, contentDescription = null, modifier = Modifier.size(48.dp), tint = LogoRoseGold)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("Nenhum favorito ainda.", color = GrayText)
                            }
                        }
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(bottom = 24.dp)
                        ) {
                            if (favoriteVerses.isNotEmpty()) {
                                item {
                                    Text("Versículos Favoritos", fontWeight = FontWeight.Bold, color = LogoDarkBrown, modifier = Modifier.padding(vertical = 4.dp))
                                }
                                items(favoriteVerses) { verse ->
                                    VerseCard(verse, viewModel, context)
                                }
                            }
                            if (favoritePrayers.isNotEmpty()) {
                                item {
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text("Orações Favoritas", fontWeight = FontWeight.Bold, color = LogoDarkBrown, modifier = Modifier.padding(vertical = 4.dp))
                                }
                                items(favoritePrayers) { prayer ->
                                    PrayerCard(prayer, viewModel, context)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VerseCard(verse: VerseEntity, viewModel: MisericordiasViewModel, context: Context) {
    Card(
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, BorderLight),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SuggestionChip(
                    onClick = {},
                    label = { Text(verse.category, fontSize = 11.sp) },
                    colors = SuggestionChipDefaults.suggestionChipColors(labelColor = LogoRoseGold, containerColor = WarmCream),
                    border = BorderStroke(0.dp, Color.Transparent)
                )
                if (verse.isDaily) {
                    Spacer(modifier = Modifier.width(6.dp))
                    SuggestionChip(
                        onClick = {},
                        label = { Text("HOJE", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = SuggestionChipDefaults.suggestionChipColors(labelColor = PureWhite, containerColor = LogoRosePink),
                        border = BorderStroke(0.dp, Color.Transparent)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "“${verse.text}”",
                fontFamily = FontFamily.Serif,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = LogoDarkBrown
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = verse.reference,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp,
                    color = LogoRoseGold
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = { viewModel.toggleVerseFavorite(verse.id, !verse.isFavorite) }) {
                    Icon(
                        imageVector = if (verse.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favoritar",
                        tint = if (verse.isFavorite) LogoRosePink else LogoRoseGold,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(onClick = {
                    shareText(context, "“${verse.text}” — ${verse.reference} (Compartilhado via App Misericórdias Diárias)")
                }) {
                    Icon(Icons.Default.Share, contentDescription = "Compartilhar", tint = LogoRoseGold, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
fun PrayerCard(prayer: PrayerEntity, viewModel: MisericordiasViewModel, context: Context) {
    Card(
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, BorderLight),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SuggestionChip(
                    onClick = {},
                    label = { Text(prayer.category, fontSize = 11.sp) },
                    colors = SuggestionChipDefaults.suggestionChipColors(labelColor = LogoDarkBrown, containerColor = WarmCream),
                    border = BorderStroke(0.dp, Color.Transparent)
                )
                if (prayer.isDaily) {
                    Spacer(modifier = Modifier.width(6.dp))
                    SuggestionChip(
                        onClick = {},
                        label = { Text("HOJE", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = SuggestionChipDefaults.suggestionChipColors(labelColor = White, containerColor = LogoGold),
                        border = BorderStroke(0.dp, Color.Transparent)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = prayer.title,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = LogoDarkBrown
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = prayer.content,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = GrayText,
                fontStyle = FontStyle.Italic
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = { viewModel.togglePrayerFavorite(prayer.id, !prayer.isFavorite) }) {
                    Icon(
                        imageVector = if (prayer.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favoritar",
                        tint = if (prayer.isFavorite) LogoRosePink else LogoRoseGold,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(onClick = {
                    shareText(context, "Oração: ${prayer.title}\n\n“${prayer.content}”\n\n(Compartilhado via App Misericórdias Diárias)")
                }) {
                    Icon(Icons.Default.Share, contentDescription = "Compartilhar", tint = LogoRoseGold, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

// --- 5. TESTEMUNHOS SCREEN ---

@Composable
fun TestimoniesScreen(viewModel: MisericordiasViewModel) {
    val testimonies by viewModel.testimonies.collectAsState()
    val isSubmitting by viewModel.isSubmittingTestimony.collectAsState()
    val userState by viewModel.user.collectAsState()
    val context = LocalContext.current

    val nameInput by viewModel.testimonyName.collectAsState()
    val emailInput by viewModel.testimonyEmail.collectAsState()
    val contentInput by viewModel.testimonyContent.collectAsState()

    var showForm by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 12.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Mural de Testemunhos",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = LogoDarkBrown
                    )
                    Text(
                        text = "Glórias e vitórias compartilhadas para abençoar a todos.",
                        fontSize = 13.sp,
                        color = GrayText
                    )
                }
                IconButton(
                    onClick = { showForm = !showForm },
                    modifier = Modifier.testTag("add_testimony_fab")
                ) {
                    Icon(
                        imageVector = if (showForm) Icons.Default.Close else Icons.Default.Add,
                        contentDescription = "Novo testemunho",
                        tint = LogoDarkBrown,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }

        if (showForm) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = White),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, BorderLight),
                    modifier = Modifier.fillMaxWidth().testTag("testimony_form")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Compartilhe Sua Vitória",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = LogoDarkBrown
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = { viewModel.testimonyName.value = it },
                            label = { Text("Seu Nome") },
                            modifier = Modifier.fillMaxWidth().testTag("testimony_name_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = LogoRoseGold,
                                focusedLabelColor = LogoRoseGold
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = emailInput,
                            onValueChange = { viewModel.testimonyEmail.value = it },
                            label = { Text("Seu E-mail (não publicado)") },
                            modifier = Modifier.fillMaxWidth().testTag("testimony_email_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = LogoRoseGold,
                                focusedLabelColor = LogoRoseGold
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = contentInput,
                            onValueChange = { viewModel.testimonyContent.value = it },
                            label = { Text("Seu Testemunho") },
                            modifier = Modifier.fillMaxWidth().height(120.dp).testTag("testimony_content_input"),
                            singleLine = false,
                            maxLines = 5,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = LogoRoseGold,
                                focusedLabelColor = LogoRoseGold
                            )
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                viewModel.submitTestimony()
                                showForm = false
                            },
                            enabled = contentInput.isNotBlank() && !isSubmitting,
                            modifier = Modifier.fillMaxWidth().testTag("submit_testimony_button"),
                            colors = ButtonDefaults.buttonColors(containerColor = LogoRoseGold, contentColor = White)
                        ) {
                            if (isSubmitting) {
                                CircularProgressIndicator(color = White, modifier = Modifier.size(20.dp))
                            } else {
                                Text("Publicar Testemunho")
                            }
                        }
                    }
                }
            }
        }

        if (testimonies.isEmpty()) {
            item {
                Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                    Text("Nenhum testemunho enviado ainda. Compartilhe o primeiro!", color = GrayText)
                }
            }
        } else {
            items(testimonies) { testimony ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = White),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, BorderLight),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(WarmCream, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Person, contentDescription = null, tint = LogoDarkBrown)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = testimony.authorName,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = LogoDarkBrown
                                )
                                Text(
                                    text = java.text.SimpleDateFormat("dd/MM/yyyy HH:mm", java.util.Locale.getDefault()).format(java.util.Date(testimony.timestamp)),
                                    fontSize = 11.sp,
                                    color = GrayText
                                )
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            IconButton(onClick = {
                                shareText(context, "Testemunho de fé de ${testimony.authorName}: “${testimony.content}” (Compartilhado via App Misericórdias Diárias)")
                            }) {
                                Icon(Icons.Default.Share, contentDescription = "Compartilhar", tint = LogoRoseGold, modifier = Modifier.size(18.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = testimony.content,
                            fontSize = 14.sp,
                            lineHeight = 20.sp,
                            color = LogoDarkBrown
                        )
                    }
                }
            }
        }
    }
}

// --- 6. PERFIL & LOGIN SCREEN ---

@Composable
fun ProfileLoginScreen(viewModel: MisericordiasViewModel) {
    val userState by viewModel.user.collectAsState()
    val nameInput by viewModel.loginName.collectAsState()
    val emailInput by viewModel.loginEmail.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (userState?.isLoggedIn == true) {
            // Profile Screen
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth().testTag("profile_card")
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(WarmCream, CircleShape)
                            .clickable { viewModel.registerLogoClick() }, // Hidden dev mode trigger
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Avatar",
                            tint = LogoDarkBrown,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = userState?.name ?: "",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = LogoDarkBrown
                    )
                    Text(
                        text = userState?.email ?: "",
                        fontSize = 14.sp,
                        color = GrayText
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    HorizontalDivider(color = BorderLight)
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Modo Desenvolvedor", fontWeight = FontWeight.Bold, color = LogoDarkBrown)
                        Switch(
                            checked = userState?.devModeEnabled ?: false,
                            onCheckedChange = { viewModel.setDevModeEnabled(it) },
                            colors = SwitchDefaults.colors(checkedThumbColor = LogoGold, checkedTrackColor = LogoDarkBrown)
                        )
                    }

                    if (userState?.devModeEnabled == true) {
                        Button(
                            onClick = { viewModel.navigateTo("developer") },
                            colors = ButtonDefaults.buttonColors(containerColor = LogoGold, contentColor = LogoDarkBrown),
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                        ) {
                            Icon(Icons.Default.Build, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Abrir Painel Desenvolvedor")
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Button(
                        onClick = { viewModel.performLogout() },
                        colors = ButtonDefaults.buttonColors(containerColor = LogoRosePink, contentColor = PureWhite),
                        modifier = Modifier.fillMaxWidth().testTag("logout_button")
                    ) {
                        Icon(Icons.Default.Logout, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Sair da Conta")
                    }
                }
            }
        } else {
            // Login Form Screen
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth().testTag("login_card")
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .background(WarmCream, CircleShape)
                            .clickable { viewModel.registerLogoClick() }, // Hidden dev mode trigger
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolunteerActivism,
                            contentDescription = "Logo",
                            tint = LogoRoseGold,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Misericórdias Diárias",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = LogoDarkBrown
                    )
                    Text(
                        text = "Entre ou crie sua conta local",
                        fontSize = 13.sp,
                        color = GrayText
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { viewModel.loginName.value = it },
                        label = { Text("Nome Completo") },
                        modifier = Modifier.fillMaxWidth().testTag("login_name_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LogoRoseGold,
                            focusedLabelColor = LogoRoseGold
                        )
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = emailInput,
                        onValueChange = { viewModel.loginEmail.value = it },
                        label = { Text("Seu E-mail") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.fillMaxWidth().testTag("login_email_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LogoRoseGold,
                            focusedLabelColor = LogoRoseGold
                        )
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = { viewModel.performLogin() },
                        enabled = nameInput.isNotBlank() && emailInput.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().testTag("login_submit_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = LogoDarkBrown, contentColor = LogoBackground)
                    ) {
                        Text("Acessar Aplicativo")
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Toque 7 vezes no ícone de coração acima para desbloquear recursos especiais do desenvolvedor.",
                        fontSize = 11.sp,
                        color = GrayText,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

// --- 7. DEVELOPER SCREEN (HIDDEN DEV TOOL) ---

@Composable
fun DeveloperScreen(viewModel: MisericordiasViewModel) {
    val isGenerating by viewModel.isGenerating.collectAsState()
    val genMessage by viewModel.generationMessage.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { viewModel.navigateTo("profile") }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
            }
            Text(
                text = "Painel do Desenvolvedor",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = LogoDarkBrown
            )
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, BorderLight),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Geração Dinâmica de Conteúdo (Gemini AI)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = LogoDarkBrown
                )
                Text(
                    text = "Aperte os botões para forçar a criação de conteúdo ao vivo integrado à API do Gemini.",
                    fontSize = 12.sp,
                    color = GrayText,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Button(
                    onClick = { viewModel.triggerDevotionalGeneration() },
                    enabled = !isGenerating,
                    colors = ButtonDefaults.buttonColors(containerColor = LogoDarkBrown),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Gerar Devocional de Hoje")
                }
                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { viewModel.triggerPrayerGeneration() },
                    enabled = !isGenerating,
                    colors = ButtonDefaults.buttonColors(containerColor = LogoRoseGold),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Gerar Oração de Hoje")
                }
                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { viewModel.triggerVerseGeneration() },
                    enabled = !isGenerating,
                    colors = ButtonDefaults.buttonColors(containerColor = LogoGold, contentColor = LogoDarkBrown),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Selecionar Novo Versículo de Hoje")
                }
            }
        }

        if (genMessage != null) {
            Card(
                colors = CardDefaults.cardColors(containerColor = WarmCream),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Log do Sistema", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = LogoDarkBrown)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(genMessage!!, fontSize = 14.sp, color = LogoDarkBrown)
                    }
                    IconButton(onClick = { viewModel.clearGenerationMessage() }) {
                        Icon(Icons.Default.Close, contentDescription = "Fechar log", tint = LogoDarkBrown)
                    }
                }
            }
        }

        // Status variables
        Card(
            colors = CardDefaults.cardColors(containerColor = White),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, BorderLight),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Status da Integração", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = LogoDarkBrown)
                Spacer(modifier = Modifier.height(12.dp))
                StatusLine("Gemini API Key configurada", if (GeminiService.isApiKeyAvailable()) "SIM (Ativa)" else "NÃO (Usando fallback offline)")
                StatusLine("Banco de dados SQLite", "Room Ativo")
                StatusLine("Versão do App", "1.0.0 (Misericórdias Diárias)")
            }
        }
    }
}

@Composable
fun StatusLine(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 13.sp, color = GrayText)
        Text(value, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = LogoDarkBrown)
    }
}

// --- 8. TOPICS SCREEN (TODOS OS TÓPICOS DASHBOARD) ---

@Composable
fun TopicsScreen(viewModel: MisericordiasViewModel) {
    val userState by viewModel.user.collectAsState()
    val devModeActive = userState?.devModeEnabled ?: false

    val topics = remember(devModeActive) {
        buildList {
            add(Triple("Início 🏡", "Voltar para a tela inicial do aplicativo.", "home"))
            add(Triple("Bíblia King James 👑", "A Palavra de Deus em formato digital.", "bible"))
            add(Triple("Comunidade Cristã 👥", "Compartilhe sua fé e apoie irmãos.", "community"))
            add(Triple("Devocionais 🌸", "Reflexões diárias inspiradoras.", "devotionals"))
            add(Triple("Palavra & Temas 📖", "Versículos organizados por assunto.", "themes"))
            add(Triple("Frases de Fé 💬", "Cartões de fé prontos para compartilhar.", "phrases"))
            add(Triple("Louvores 🎵", "Melodias de oração e adoração.", "praise"))
            add(Triple("Planner Cristão 📅", "Organize sua vida e rotina espiritual.", "planner"))
            add(Triple("Pedidos de Oração 🙏", "Apoie e peça orações da comunidade.", "prayers"))
            add(Triple("Perfil Cristão 👤", "Gerencie seus dados e preferências.", "profile"))
            add(Triple("Configurações ⚙️", "Ajuste temas, fontes e notificações.", "settings"))
            if (devModeActive) {
                add(Triple("Painel Dev 🛡️", "Acessos especiais, gerador IA e simulações.", "developer"))
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Todos os Tópicos",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = LogoDarkBrown
                )
                Text(
                    text = "Navegue pelo ecossistema do Santuário Digital",
                    fontSize = 13.sp,
                    color = GrayText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        // Render topics as beautifully designed 2-card rows
        items(topics.chunked(2)) { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEach { item ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = White),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, BorderLight),
                        modifier = Modifier
                            .weight(1f)
                            .height(115.dp)
                            .clickable { viewModel.navigateTo(item.third) }
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(WarmCream, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    val icon = when (item.third) {
                                        "home" -> Icons.Default.Home
                                        "bible" -> Icons.Default.Book
                                        "community" -> Icons.Default.People
                                        "devotionals" -> Icons.Default.MenuBook
                                        "themes" -> Icons.Default.AutoStories
                                        "phrases" -> Icons.Default.FormatQuote
                                        "praise" -> Icons.Default.MusicNote
                                        "planner" -> Icons.Default.CalendarToday
                                        "prayers" -> Icons.Default.VolunteerActivism
                                        "profile" -> Icons.Default.Person
                                        "settings" -> Icons.Default.Settings
                                        else -> Icons.Default.Build
                                    }
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = null,
                                        tint = LogoGold,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = LogoRoseGold.copy(alpha = 0.3f),
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = item.first,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = LogoDarkBrown,
                                    maxLines = 1
                                )
                                Text(
                                    text = item.second,
                                    fontSize = 10.sp,
                                    color = GrayText,
                                    maxLines = 2,
                                    lineHeight = 12.sp,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                        }
                    }
                }
                // Placeholder card if odd number of items
                if (rowItems.size < 2) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

// --- 9. COMMUNITY SCREEN (COMUNIDADE CRISTÃ) ---

data class CommunityPost(
    val id: String,
    val author: String,
    val text: String,
    val timeAgo: String,
    var likes: Int,
    var hasLiked: Boolean,
    var amens: Int,
    var hasAmened: Boolean
)

@Composable
fun CommunityScreen(viewModel: MisericordiasViewModel) {
    val userState by viewModel.user.collectAsState()
    val authorName = userState?.name ?: "Irmão(ã) Anônimo"
    
    val postList = remember {
        mutableStateListOf(
            CommunityPost("1", "Ana Paula", "Glória a Deus pelas misericórdias de cada manhã! Hoje orei pela minha família e senti uma paz indescritível. Que o Senhor abençoe o dia de todos os irmãos!", "Há 10 min", 24, false, 32, false),
            CommunityPost("2", "Pastor Lucas", "Lembrai-vos: 'O choro pode durar uma noite, mas a alegria vem pela manhã' (Salmos 30:5). Tenham um dia repleto do favor do Senhor.", "Há 2 horas", 56, false, 89, false),
            CommunityPost("3", "Matheus Santos", "Peço orações pela restauração da saúde de meu tio Marcos. Cremos no poder do Deus que cura!", "Há 4 horas", 12, false, 15, false)
        )
    }

    var newPostText by remember { mutableStateOf("") }
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Compartilhe uma palavra de fé",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = LogoDarkBrown
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newPostText,
                        onValueChange = { newPostText = it },
                        placeholder = { Text("O que Deus tem feito em sua vida hoje?", color = GrayText) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LogoRoseGold,
                            unfocusedBorderColor = BorderLight,
                            focusedContainerColor = SoftPeach,
                            unfocusedContainerColor = SoftPeach
                        ),
                        maxLines = 4
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            if (newPostText.isNotBlank()) {
                                postList.add(0, CommunityPost(
                                    id = System.currentTimeMillis().toString(),
                                    author = authorName,
                                    text = newPostText,
                                    timeAgo = "Agora mesmo",
                                    likes = 0,
                                    hasLiked = false,
                                    amens = 0,
                                    hasAmened = false
                                ))
                                newPostText = ""
                            }
                        },
                        enabled = newPostText.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = LogoRosePink, contentColor = PureWhite),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Publicar")
                    }
                }
            }
        }

        items(postList) { post ->
            var likesCount by remember { mutableStateOf(post.likes) }
            var amensCount by remember { mutableStateOf(post.amens) }
            var isLiked by remember { mutableStateOf(post.hasLiked) }
            var isAmened by remember { mutableStateOf(post.hasAmened) }

            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(WarmCream, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    post.author.take(1).uppercase(),
                                    fontWeight = FontWeight.Bold,
                                    color = LogoRoseGold
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(post.author, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = LogoDarkBrown)
                                Text(post.timeAgo, fontSize = 11.sp, color = GrayText)
                            }
                        }
                        Icon(Icons.Default.Star, contentDescription = null, tint = LogoGold, modifier = Modifier.size(16.dp))
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = post.text,
                        fontSize = 14.sp,
                        color = DeepText,
                        lineHeight = 20.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = BorderLight)
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Amém Action
                        TextButton(
                            onClick = {
                                if (isAmened) {
                                    amensCount--
                                    isAmened = false
                                } else {
                                    amensCount++
                                    isAmened = true
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.VolunteerActivism,
                                contentDescription = null,
                                tint = if (isAmened) LogoGold else GrayText,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Amém ($amensCount)", color = if (isAmened) LogoGold else GrayText, fontSize = 12.sp)
                        }

                        // Curtir Action
                        TextButton(
                            onClick = {
                                if (isLiked) {
                                    likesCount--
                                    isLiked = false
                                } else {
                                    likesCount++
                                    isLiked = true
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = null,
                                tint = if (isLiked) LogoRosePink else GrayText,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Apoiar ($likesCount)", color = if (isLiked) LogoRosePink else GrayText, fontSize = 12.sp)
                        }

                        // Compartilhar Action
                        TextButton(
                            onClick = {
                                shareText(context, "Compartilhado da Comunidade de Fé do aplicativo Misericórdias Diárias:\n\n“${post.text}” — por ${post.author}")
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = null,
                                tint = GrayText,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Enviar", color = GrayText, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

// --- 10. THEMES SCREEN (PALAVRA & TEMAS) ---

@Composable
fun ThemesScreen(viewModel: MisericordiasViewModel) {
    val themesList = listOf(
        Pair("🛡️ FÉ", listOf(
            "“Ora, a fé é a certeza de coisas que se esperam, a convicção de fatos que se não veem.” — Hebreus 11:1",
            "“Porque vivemos por fé, e não pelo que vemos.” — 2 Coríntios 5:7",
            "“Tudo o que pedirdes em oração, crendo, recebereis.” — Mateus 21:22"
        )),
        Pair("🌸 GRAÇA & MISERICÓRDIA", listOf(
            "“Porque pela graça sois salvos, mediante a fé; e isto não vem de vós; é dom de Deus.” — Efésios 2:8",
            "“Aproximemo-nos, pois, confiadamente do trono da graça, para que recebamos misericórdia.” — Hebreus 4:16",
            "“As misericórdias do Senhor são a causa de não sermos consumidos, porque as suas compaixões não têm fim.” — Lamentações 3:22"
        )),
        Pair("🙏 ORAÇÃO", listOf(
            "“Orai sem cessar.” — 1 Tessalonicenses 5:17",
            "“Clama a mim, e responder-te-ei, e anunciar-te-ei coisas grandes e firmes que não sabes.” — Jeremias 33:3",
            "“Confessai as vossas culpas uns aos outros, e orai uns pelos outros, para que sareis.” — Tiago 5:16"
        )),
        Pair("💪 FORÇA & CORAGEM", listOf(
            "“O Senhor é a minha luz e a minha salvação; a quem temerei? O Senhor é a força da minha vida; de quem me recearei?” — Salmos 27:1",
            "“Não to mandei eu? Sê forte e corajoso; não temas, nem te espantes; porque o Senhor teu Deus é contigo, por onde quer que andares.” — Josué 1:9",
            "“Tudo posso naquele que me fortalece.” — Filipenses 4:13"
        )),
        Pair("❤️ AMOR & UNIÃO", listOf(
            "“O amor é sofredor, é benigno; o amor não é invejoso; o amor não trata com leviandade, não se ensoberbece.” — 1 Coríntios 13:4",
            "“Nisto todos conhecerão que sois meus discípulos, se vos amardes uns aos outros.” — João 13:35",
            "“Acima de tudo, porém, revistam-se do amor, que é o elo perfeito.” — Colossenses 3:14"
        )),
        Pair("🌟 ESPERANÇA", listOf(
            "“Porque sou eu que conheço os planos que tenho para vocês', diz o Senhor, 'planos de fazê-los prosperar e não de causar dano, planos de dar a vocês esperança e um futuro.” — Jeremias 29:11",
            "“Mas os que esperam no Senhor renovarão as suas forças; subirão com asas como águias; correrão, e não se cansarão; andarão, e não se fatigarão.” — Isaías 40:31",
            "“E a esperança não nos decepciona, porque Deus derramou seu amor em nossos corações por meio do Espírito Santo.” — Romanos 5:5"
        )),
        Pair("🌿 RENOVO", listOf(
            "“Portanto, se alguém está em Cristo, é nova criação. As coisas antigas já passaram; eis que surgiram coisas novas!” — 2 Coríntios 5:17",
            "“Cria em mim um coração puro, ó Deus, e renova dentro de mim um espírito estável.” — Salmos 51:10",
            "“Aquele que começou boa obra em vocês vai completá-la até o dia de Cristo Jesus.” — Filipenses 1:6"
        )),
        Pair("🙌 GRATIDÃO", listOf(
            "“Deem graças em todas as circunstâncias, pois esta é a vontade de Deus para vocês em Cristo Jesus.” — 1 Tessalonicenses 5:18",
            "“Rendam graças ao Senhor, pois ele é bom; o seu amor dura para sempre.” — Salmos 118:1",
            "“E a paz de Cristo, para a qual também fostes chamados em um só corpo, domine em vossos corações; e sede agradecidos.” — Colossenses 3:15"
        ))
    )

    var searchQuery by remember { mutableStateOf("") }
    var expandedTheme by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current

    val filteredThemes = remember(searchQuery) {
        if (searchQuery.isBlank()) {
            themesList
        } else {
            themesList.filter { it.first.contains(searchQuery, ignoreCase = true) }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Palavra & Temas",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = LogoDarkBrown
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Busque consolo, força e direção em Deus",
                    fontSize = 13.sp,
                    color = GrayText
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Buscar temas bíblicos...", color = GrayText) },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = LogoGold) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = LogoRoseGold,
                        unfocusedBorderColor = BorderLight,
                        focusedContainerColor = SoftPeach,
                        unfocusedContainerColor = SoftPeach
                    ),
                    singleLine = true
                )
            }
        }

        items(filteredThemes) { (theme, verses) ->
            val isExpanded = expandedTheme == theme
            
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expandedTheme = if (isExpanded) null else theme }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(WarmCream, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(theme.take(2), fontSize = 14.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(theme.drop(2).trim(), fontWeight = FontWeight.Bold, fontSize = 15.sp, color = LogoDarkBrown)
                                Text("${verses.size} Passagens Bíblicas", fontSize = 11.sp, color = GrayText)
                            }
                        }
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                            contentDescription = null,
                            tint = LogoGold
                        )
                    }

                    if (isExpanded) {
                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = BorderLight)
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        verses.forEach { verse ->
                            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                                Text(
                                    text = verse,
                                    fontSize = 14.sp,
                                    fontFamily = FontFamily.Serif,
                                    color = DeepText,
                                    lineHeight = 20.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    IconButton(
                                        onClick = {
                                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                                            val clip = android.content.ClipData.newPlainText("Versículo Bíblico", verse)
                                            clipboard.setPrimaryClip(clip)
                                        },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copiar", tint = LogoGold, modifier = Modifier.size(16.dp))
                                    }
                                    IconButton(
                                        onClick = { shareText(context, verse) },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(Icons.Default.Share, contentDescription = "Compartilhar", tint = LogoRosePink, modifier = Modifier.size(16.dp))
                                    }
                                }
                                HorizontalDivider(color = BorderLight.copy(alpha = 0.5f), modifier = Modifier.padding(top = 8.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- 11. PHRASES SCREEN (FRASES DE FÉ) ---

@Composable
fun PhrasesScreen(viewModel: MisericordiasViewModel) {
    val filters = listOf("Todas", "Fé", "Esperança", "Gratidão", "Motivação")
    var activeFilter by remember { mutableStateOf("Todas") }
    
    val allPhrases = listOf(
        Pair("“A fé dá o primeiro passo, mesmo quando você não consegue ver toda a escada.”", "Martin Luther King Jr. • Fé"),
        Pair("“A graça não é apenas o perdão de Deus que cobre o passado, é a força de Deus que nos transforma no presente.”", "John Piper • Fé"),
        Pair("“Deus nunca nos dá um sonho sem nos dar a força para realizá-lo.”", "Billy Graham • Motivação"),
        Pair("“A esperança não é um otimismo ingênuo, é a certeza de que Deus está no controle de todas as coisas.”", "C.S. Lewis • Esperança"),
        Pair("“A gratidão transforma o que temos em suficiente, e mais: transforma caos em ordem e incerteza em clareza.”", "Dietrich Bonhoeffer • Gratidão"),
        Pair("“Não ore por uma vida fácil, ore por forças para suportar uma vida difícil de pé.”", "Charles Spurgeon • Motivação")
    )

    val filteredPhrases = remember(activeFilter) {
        if (activeFilter == "Todas") {
            allPhrases
        } else {
            allPhrases.filter { it.second.contains(activeFilter, ignoreCase = true) }
        }
    }

    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Frases de Fé",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = LogoDarkBrown
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Inspire sua caminhada espiritual e compartilhe amor",
                    fontSize = 13.sp,
                    color = GrayText
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                // Horizontal Filter bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    filters.forEach { filter ->
                        val selected = filter == activeFilter
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (selected) LogoRoseGold else White
                            ),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(1.dp, if (selected) Color.Transparent else BorderLight),
                            modifier = Modifier
                                .weight(1f)
                                .clickable { activeFilter = filter }
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    filter,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selected) PureWhite else LogoDarkBrown
                                )
                            }
                        }
                    }
                }
            }
        }

        items(filteredPhrases) { (text, author) ->
            var isLiked by remember { mutableStateOf(false) }
            var likesCount by remember { mutableStateOf((30..150).random()) }
            var fontStyleSerif by remember { mutableStateOf(true) }
            var cardColorGoldTint by remember { mutableStateOf(false) }

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (cardColorGoldTint) WarmCream else White
                ),
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Icon(
                        imageVector = Icons.Default.FormatQuote,
                        contentDescription = null,
                        tint = LogoGold,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = text,
                        fontFamily = if (fontStyleSerif) FontFamily.Serif else FontFamily.SansSerif,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Medium,
                        lineHeight = 24.sp,
                        color = LogoDarkBrown
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = author,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = LogoRoseGold
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    HorizontalDivider(color = BorderLight)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Personalize button (exactly matching video at 00:20)
                        IconButton(
                            onClick = {
                                if (!cardColorGoldTint && fontStyleSerif) {
                                    cardColorGoldTint = true
                                } else if (cardColorGoldTint && fontStyleSerif) {
                                    fontStyleSerif = false
                                } else if (cardColorGoldTint && !fontStyleSerif) {
                                    cardColorGoldTint = false
                                } else {
                                    fontStyleSerif = true
                                }
                            }
                        ) {
                            Icon(Icons.Default.Palette, contentDescription = "Personalizar", tint = LogoGold, modifier = Modifier.size(18.dp))
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = {
                                    if (isLiked) {
                                        likesCount--
                                        isLiked = false
                                    } else {
                                        likesCount++
                                        isLiked = true
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Gostei",
                                    tint = if (isLiked) LogoRosePink else GrayText,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                "$likesCount",
                                fontSize = 12.sp,
                                color = GrayText,
                                modifier = Modifier.padding(end = 8.dp)
                            )

                            IconButton(
                                onClick = {
                                    shareText(context, "$text — $author\n\nCompartilhado via aplicativo Misericórdias Diárias.")
                                }
                            ) {
                                Icon(Icons.Default.Share, contentDescription = "Compartilhar", tint = LogoRoseGold, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- 12. PRAISE SCREEN (LOUVORES MUSIC PLAYER) ---

data class WorshipSong(
    val title: String,
    val artist: String,
    val duration: String,
    val durationSec: Int,
    val lyrics: String
)

@Composable
fun PraiseScreen(viewModel: MisericordiasViewModel) {
    val songs = listOf(
        WorshipSong(
            "Ruah (Sopro de Vida)",
            "Misericórdias Diárias • Santuário da Graça",
            "5:12", 312,
            "Vem como o vento neste lugar...\nSopra o Teu Ruah, vem respirar...\nOnde há cansaço, traz o vigor...\nOnde há deserto, derrama amor...\nRuah, sopra vida em mim...\nRuah, vem guiar-me até o fim...\nTua presença é o meu doce lar,\nNesse altar hoje quero adorar..."
        ),
        WorshipSong(
            "Doce Abrigo",
            "Grupo Adorar • Estações da Fé",
            "4:20", 260,
            "Tu és o meu refúgio e escudo...\nEm ti repouso seguro...\nQuando a tempestade lá fora rugir,\nTua mansa voz vem me conduzir...\nDoce abrigo, rocha inabalável,\nTua graça é inesgotável..."
        ),
        WorshipSong(
            "Luz do Mundo",
            "Ministério Aliança de Amor",
            "5:45", 345,
            "Brilha em mim Tua luz divina...\nTua Palavra me ilumina...\nToda treva se dissipa diante de Ti,\nO Teu amor me resgatou aqui...\nTu és a luz que guia os meus passos,\nSustentado em Teus fortes braços..."
        )
    )

    var currentSongIndex by remember { mutableStateOf(0) }
    val activeSong = songs[currentSongIndex]
    
    var isPlaying by remember { mutableStateOf(false) }
    var progressSeconds by remember { mutableStateOf(25) }
    var volume by remember { mutableStateOf(0.85f) }
    var soundOn by remember { mutableStateOf(true) }
    var autoMelodyOn by remember { mutableStateOf(false) }

    // Simulation of progress bar playback
    LaunchedEffect(isPlaying) {
        if (isPlaying) {
            while (isPlaying && progressSeconds < activeSong.durationSec) {
                kotlinx.coroutines.delay(1000)
                progressSeconds++
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Louvor & Adoração",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = LogoDarkBrown
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Harmonização de fé para seus momentos devocionais",
                    fontSize = 13.sp,
                    color = GrayText
                )
            }
        }

        // Active Player View exactly matching video styling at 00:34
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Rotating Disc representation
                    Box(
                        modifier = Modifier
                            .size(130.dp)
                            .background(WarmCream, CircleShape)
                            .border(2.dp, LogoGold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(110.dp)
                                .background(LogoBackground, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.MusicNote,
                                contentDescription = null,
                                tint = LogoRosePink,
                                modifier = Modifier.size(48.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = activeSong.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = LogoDarkBrown,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = activeSong.artist,
                        fontSize = 12.sp,
                        color = LogoRoseGold,
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Progress bar slider
                    val currentMin = progressSeconds / 60
                    val currentSec = progressSeconds % 60
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(String.format("%d:%02d", currentMin, currentSec), fontSize = 11.sp, color = GrayText)
                        Slider(
                            value = progressSeconds.toFloat(),
                            onValueChange = { progressSeconds = it.toInt() },
                            valueRange = 0f..activeSong.durationSec.toFloat(),
                            modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                            colors = SliderDefaults.colors(
                                thumbColor = LogoGold,
                                activeTrackColor = LogoGold,
                                inactiveTrackColor = BorderLight
                            )
                        )
                        Text(activeSong.duration, fontSize = 11.sp, color = GrayText)
                    }

                    // Music controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = {
                            currentSongIndex = if (currentSongIndex > 0) currentSongIndex - 1 else songs.size - 1
                            progressSeconds = 0
                        }) {
                            Icon(Icons.Default.SkipPrevious, contentDescription = "Anterior", tint = LogoDarkBrown, modifier = Modifier.size(28.dp))
                        }

                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(LogoRosePink, CircleShape)
                                .clickable { isPlaying = !isPlaying },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = "Play/Pause",
                                tint = PureWhite,
                                modifier = Modifier.size(32.dp)
                            )
                        }

                        IconButton(onClick = {
                            currentSongIndex = (currentSongIndex + 1) % songs.size
                            progressSeconds = 0
                        }) {
                            Icon(Icons.Default.SkipNext, contentDescription = "Próximo", tint = LogoDarkBrown, modifier = Modifier.size(28.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Volume slider bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.VolumeDown, contentDescription = null, tint = GrayText, modifier = Modifier.size(16.dp))
                        Slider(
                            value = volume,
                            onValueChange = { volume = it },
                            modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                            colors = SliderDefaults.colors(
                                thumbColor = LogoRoseGold,
                                activeTrackColor = LogoRoseGold,
                                inactiveTrackColor = BorderLight
                            )
                        )
                        Icon(Icons.Default.VolumeUp, contentDescription = null, tint = GrayText, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }

        // Sound config toggle buttons (matching layout at 00:34)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Santuário de Áudio", fontSize = 11.sp, color = GrayText)
                        Spacer(modifier = Modifier.height(4.dp))
                        Button(
                            onClick = { soundOn = !soundOn },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (soundOn) LogoGold else WarmCream,
                                contentColor = if (soundOn) PureWhite else LogoDarkBrown
                            ),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Text(if (soundOn) "Som On ✅" else "Som Off ❌", fontSize = 12.sp)
                        }
                    }
                    VerticalDivider(color = BorderLight, modifier = Modifier.height(40.dp))
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Auto-Melodia Espiritual", fontSize = 11.sp, color = GrayText)
                        Spacer(modifier = Modifier.height(4.dp))
                        Button(
                            onClick = { autoMelodyOn = !autoMelodyOn },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (autoMelodyOn) LogoRosePink else WarmCream,
                                contentColor = if (autoMelodyOn) PureWhite else LogoDarkBrown
                            ),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Text(if (autoMelodyOn) "Auto-Melodia On ✅" else "Auto-Melodia Off ❌", fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // Scrollable Lyrics card (exactly like the sheet in the video)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "Letras do Louvor",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = LogoDarkBrown
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = BorderLight)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = activeSong.lyrics,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        fontStyle = FontStyle.Italic,
                        color = DeepText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Simple Worship Playlist track switching list
        item {
            Text("Nossa Playlist", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = LogoDarkBrown)
        }

        items(songs.indices.toList()) { index ->
            val isCurrent = index == currentSongIndex
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isCurrent) WarmCream else White),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        currentSongIndex = index
                        progressSeconds = 0
                    }
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .background(if (isCurrent) LogoRosePink else BorderLight, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isCurrent) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = if (isCurrent) PureWhite else LogoGold,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(songs[index].title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = LogoDarkBrown)
                        Text(songs[index].artist, fontSize = 11.sp, color = GrayText)
                    }
                    Text(songs[index].duration, fontSize = 11.sp, color = GrayText)
                }
            }
        }
    }
}

// --- 13. PLANNER SCREEN (PLANNER CRISTÃO / DIÁRIO) ---

@Immutable
data class PlannerItem(val id: String, val title: String, val done: Boolean)

@Composable
fun PlannerScreen(viewModel: MisericordiasViewModel) {
    var plannerItems by remember {
        mutableStateOf(
            listOf(
                PlannerItem("1", "Ler o Versículo do Dia 📖", true),
                PlannerItem("2", "Fazer a Oração da Manhã 🙏", false),
                PlannerItem("3", "Meditação Silenciosa (10 min) 🧘", false),
                PlannerItem("4", "Diário de Gratidão diário ✍️", false)
            )
        )
    }

    val doneCount = plannerItems.count { it.done }
    val progressPercent = if (plannerItems.isNotEmpty()) (doneCount * 100) / plannerItems.size else 0

    val insightsList = remember {
        mutableStateListOf(
            "Em Provérbios 3:5-6, Deus me lembrou de confiar com todo o meu coração e não me apoiar em meu próprio entendimento.",
            "Grato pelas palavras consoladoras no Salmo 23 hoje de manhã. O Senhor verdadeiramente supre minhas necessidades corporais e espirituais."
        )
    }

    var insightInputText by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Planner Cristão",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = LogoDarkBrown
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Organize suas tarefas de fé e rotina de espiritualidade",
                    fontSize = 13.sp,
                    color = GrayText
                )
            }
        }

        // Beautiful circular progress bar widget matching video
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .background(WarmCream, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "$progressPercent%",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = LogoGold
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Progresso Diário", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = LogoDarkBrown)
                        Text("$doneCount de ${plannerItems.size} atividades de devoção realizadas hoje", fontSize = 12.sp, color = GrayText)
                    }
                }
            }
        }

        // Action checklist items
        item {
            Text("Minhas Atividades de Fé", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = LogoDarkBrown)
        }

        items(plannerItems) { item ->
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        plannerItems = plannerItems.map {
                            if (it.id == item.id) it.copy(done = !it.done) else it
                        }
                    }
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(if (item.done) LogoGold else SoftPeach, RoundedCornerShape(6.dp))
                            .border(1.dp, if (item.done) Color.Transparent else BorderLight, RoundedCornerShape(6.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        if (item.done) {
                            Icon(Icons.Default.Check, contentDescription = null, tint = PureWhite, modifier = Modifier.size(16.dp))
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = item.title,
                        fontSize = 14.sp,
                        fontWeight = if (item.done) FontWeight.Normal else FontWeight.Medium,
                        color = if (item.done) GrayText else LogoDarkBrown,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Bible reading annual tracker
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Leitura Bíblica Anual", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = LogoDarkBrown)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Objetivo: Ler Gênesis a Apocalipse este ano.", fontSize = 11.sp, color = GrayText)
                    Spacer(modifier = Modifier.height(10.dp))
                    
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Slider(
                            value = 12f,
                            onValueChange = {},
                            valueRange = 0f..100f,
                            enabled = false,
                            modifier = Modifier.weight(1f),
                            colors = SliderDefaults.colors(
                                disabledActiveTrackColor = LogoRosePink,
                                disabledInactiveTrackColor = BorderLight
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("12% Concluído", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = LogoRosePink)
                    }
                }
            }
        }

        // Insights journal diary section
        item {
            Text("Diário de Reflexões & Insights", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = LogoDarkBrown)
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = insightInputText,
                        onValueChange = { insightInputText = it },
                        placeholder = { Text("O que o Espírito Santo falou ao seu coração?", color = GrayText) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LogoRoseGold,
                            unfocusedBorderColor = BorderLight,
                            focusedContainerColor = SoftPeach,
                            unfocusedContainerColor = SoftPeach
                        ),
                        maxLines = 3
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            if (insightInputText.isNotBlank()) {
                                insightsList.add(0, insightInputText)
                                insightInputText = ""
                            }
                        },
                        enabled = insightInputText.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = LogoGold, contentColor = PureWhite),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Salvar Insight", fontSize = 12.sp)
                    }
                }
            }
        }

        items(insightsList) { insight ->
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.FormatQuote, contentDescription = null, tint = LogoRoseGold, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Insight Guardado", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = LogoRoseGold)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(insight, fontSize = 13.sp, color = DeepText, lineHeight = 18.sp)
                }
            }
        }
    }
}

// --- 14. PRAYERS SCREEN (PEDIDOS DE ORAÇÃO INTERATIVOS) ---

data class PrayerRequest(
    val id: String,
    val author: String,
    val text: String,
    val category: String,
    var intercessionCount: Int,
    var hasInterceded: Boolean
)

@Composable
fun PrayersScreen(viewModel: MisericordiasViewModel) {
    val userState by viewModel.user.collectAsState()
    val authorName = userState?.name ?: "Membro"

    val prayersList = remember {
        mutableStateListOf(
            PrayerRequest("1", "Sandra Helena", "Minha irmã Maria Antônia fará uma cirurgia cardíaca nesta sexta-feira às 08h. Clamamos por mãos cirúrgicas guiadas por Deus e pleno reestabelecimento de sua saúde.", "Saúde", 14, false),
            PrayerRequest("2", "Roberto Carlos", "Tenho passado por tribulações financeiras extremas. Peço sabedoria para administrar minhas dívidas e que portas de trabalho lícitas se abram na minha vida.", "Finanças", 8, false),
            PrayerRequest("3", "Cleide Maria", "Oração pela minha família e pela libertação e restauração espiritual de meus dois filhos. Que voltem aos caminhos do Senhor.", "Família", 19, false),
            PrayerRequest("4", "Geraldo Pereira", "Agradeço as respostas de oração pela nossa congregação e rogo por paz espiritual no Brasil.", "Espiritual", 25, false)
        )
    }

    var newPrayerText by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Espiritual") }
    val categories = listOf("Saúde", "Família", "Finanças", "Espiritual")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Pedidos de Oração",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = LogoDarkBrown
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Apoie seus irmãos intercedendo e clamando em oração",
                    fontSize = 13.sp,
                    color = GrayText
                )
            }
        }

        // Submitting card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Escrever Pedido de Oração", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = LogoDarkBrown)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newPrayerText,
                        onValueChange = { newPrayerText = it },
                        placeholder = { Text("Compartilhe o seu clamor aqui...", color = GrayText) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LogoRoseGold,
                            unfocusedBorderColor = BorderLight,
                            focusedContainerColor = SoftPeach,
                            unfocusedContainerColor = SoftPeach
                        ),
                        maxLines = 3
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    
                    // Category pills selectors
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        categories.forEach { cat ->
                            val active = cat == selectedCategory
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = if (active) LogoGold else WarmCream
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { selectedCategory = cat }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(cat, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = if (active) PureWhite else LogoDarkBrown)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            if (newPrayerText.isNotBlank()) {
                                prayersList.add(0, PrayerRequest(
                                    id = System.currentTimeMillis().toString(),
                                    author = authorName,
                                    text = newPrayerText,
                                    category = selectedCategory,
                                    intercessionCount = 0,
                                    hasInterceded = false
                                ))
                                newPrayerText = ""
                            }
                        },
                        enabled = newPrayerText.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = LogoRosePink, contentColor = PureWhite),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Icon(Icons.Default.VolunteerActivism, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Enviar Pedido")
                    }
                }
            }
        }

        // List prayers
        items(prayersList) { prayer ->
            var intercessorsCount by remember { mutableStateOf(prayer.intercessionCount) }
            var isInterceding by remember { mutableStateOf(prayer.hasInterceded) }

            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(WarmCream, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(prayer.author.take(1).uppercase(), fontWeight = FontWeight.Bold, color = LogoGold)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(prayer.author, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = LogoDarkBrown)
                                Text("Membro da Comunidade", fontSize = 10.sp, color = GrayText)
                            }
                        }
                        Card(
                            colors = CardDefaults.cardColors(containerColor = WarmCream),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, BorderLight)
                        ) {
                            Text(
                                prayer.category,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = LogoRoseGold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "“${prayer.text}”",
                        fontSize = 14.sp,
                        fontStyle = FontStyle.Italic,
                        color = DeepText,
                        lineHeight = 20.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = BorderLight)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (intercessorsCount == 1) "1 irmão intercedendo" else "$intercessorsCount irmãos intercedendo",
                            fontSize = 11.sp,
                            color = if (isInterceding) LogoGold else GrayText,
                            fontWeight = if (isInterceding) FontWeight.Bold else FontWeight.Normal
                        )
                        
                        // Active intercession prayer trigger button
                        Button(
                            onClick = {
                                if (isInterceding) {
                                    intercessorsCount--
                                    isInterceding = false
                                } else {
                                    intercessorsCount++
                                    isInterceding = true
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isInterceding) LogoGold else WarmCream,
                                contentColor = if (isInterceding) PureWhite else LogoRoseGold
                            ),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.VolunteerActivism,
                                contentDescription = null,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (isInterceding) "Orando! 🙏" else "Orar Junto", fontSize = 11.sp)
                        }
                    }
                }
            }
        }
    }
}

// --- 15. CONFIGURAÇÕES SCREEN (FONTE & TEMA EXTRAS DO VIDEO) ---

@Composable
fun SettingsScreen(viewModel: MisericordiasViewModel) {
    val activeTheme by viewModel.readerTheme.collectAsState()
    val activeFontSize by viewModel.readerFontSize.collectAsState()
    
    var dailyReminderEnabled by remember { mutableStateOf(true) }
    var preferredLanguage by remember { mutableStateOf("Português") }

    val themes = listOf("Alvo", "Sepia", "Oliva", "Cosmos")
    val fontSizes = listOf("Padrão", "Grande", "Enorme")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Configurações",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = LogoDarkBrown
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Ajuste e customize sua experiência de oração e leitura",
                    fontSize = 13.sp,
                    color = GrayText
                )
            }
        }

        // Reader Appearance Panel (from the video at 00:01)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("APARÊNCIA DO LEITOR", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = LogoGold, letterSpacing = 1.sp)
                    Spacer(modifier = Modifier.height(16.dp))

                    // Reading background selector
                    Text("Fundo de Leitura", fontSize = 12.sp, color = GrayText, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        themes.forEach { t ->
                            val active = t == activeTheme
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = if (active) LogoRoseGold else WarmCream
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { viewModel.readerTheme.value = t }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        t,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (active) PureWhite else LogoDarkBrown
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Font Size selector
                    Text("Tamanho da Fonte", fontSize = 12.sp, color = GrayText, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        fontSizes.forEach { f ->
                            val active = f == activeFontSize
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = if (active) LogoRoseGold else WarmCream
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { viewModel.readerFontSize.value = f }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        f,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (active) PureWhite else LogoDarkBrown
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Preferences Panel
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("NOTIFICAÇÕES & PREFERÊNCIAS", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = LogoGold, letterSpacing = 1.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Notificações Diárias", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = LogoDarkBrown)
                            Text("Receba o versículo da manhã às 07:00", fontSize = 11.sp, color = GrayText)
                        }
                        Switch(
                            checked = dailyReminderEnabled,
                            onCheckedChange = { dailyReminderEnabled = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = LogoGold,
                                checkedTrackColor = WarmCream
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = BorderLight)
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Idioma das Escrituras", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = LogoDarkBrown)
                            Text("Versão preferida para exibição do texto", fontSize = 11.sp, color = GrayText)
                        }
                        Button(
                            onClick = { preferredLanguage = if (preferredLanguage == "Português") "Inglês" else "Português" },
                            colors = ButtonDefaults.buttonColors(containerColor = WarmCream, contentColor = LogoDarkBrown),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(preferredLanguage, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // About section
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BorderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Misericórdias Diárias",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = LogoDarkBrown
                    )
                    Text(
                        text = "Santuário Digital para Fortalecimento Diário",
                        fontSize = 11.sp,
                        color = GrayText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Desenvolvido com carinho e oração. Todos os direitos reservados. Versão v1.0.42_md",
                        fontSize = 10.sp,
                        color = GrayText,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

// --- Dynamic sharing engines ---

var globalSharingText by mutableStateOf<String?>(null)

fun shareText(context: Context, text: String) {
    globalSharingText = text
}

fun shareApp(context: Context) {
    val text = "Aproxime-se de Deus todos os dias com o aplicativo Misericórdias Diárias! Receba versículos diários, belas orações, devocionais profundos e leia a Bíblia Sagrada King James. Baixe e renove a sua fé diariamente!"
    shareText(context, text)
}

@Composable
fun SocialShareIcon(
    appName: String,
    color: Color,
    text: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .shadow(2.dp, CircleShape)
                .background(color, CircleShape)
                .clip(CircleShape)
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                fontFamily = FontFamily.SansSerif
            )
        }
        Text(
            text = appName,
            fontSize = 10.sp,
            color = LogoDarkBrown,
            fontWeight = FontWeight.Medium
        )
    }
}

fun shareToApp(context: Context, packageName: String, text: String, appName: String) {
    try {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, text)
            type = "text/plain"
            setPackage(packageName)
        }
        context.startActivity(sendIntent)
    } catch (e: Exception) {
        // App not installed, copy to clipboard and notify, then open standard chooser
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Misericórdias Diárias", text)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(context, "$appName não instalado. Texto copiado!", Toast.LENGTH_LONG).show()
        
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Compartilhar com"))
    }
}

fun copyAndOpenApp(context: Context, packageName: String, text: String, appName: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("Misericórdias Diárias", text)
    clipboard.setPrimaryClip(clip)
    Toast.makeText(context, "Texto copiado! Abrindo $appName para você colar...", Toast.LENGTH_LONG).show()
    
    try {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(packageName)
        if (launchIntent != null) {
            context.startActivity(launchIntent)
        } else {
            val intent = Intent(Intent.ACTION_VIEW, android.net.Uri.parse("market://details?id=$packageName"))
            context.startActivity(intent)
        }
    } catch (e: Exception) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, android.net.Uri.parse("https://play.google.com/store/apps/details?id=$packageName"))
            context.startActivity(intent)
        } catch (e2: Exception) {
            // Safe fallback
        }
    }
}



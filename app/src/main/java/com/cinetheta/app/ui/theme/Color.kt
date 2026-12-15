package com.cinetheta.app.ui.theme

import androidx.compose.ui.graphics.Color

// ── CineTheta Design Tokens ──────────────────────────────────────────────────
// Mirrors globals.css CSS variables for Android ↔ Web visual parity

// Backgrounds
val SFBgPrimary       = Color(0xFF0B0B0F)
val SFBgSecondary     = Color(0xFF111116)
val SFBgCard          = Color(0xFF17171D)
val SFBgSurface       = Color(0xFF17171D)
val SFBgElevated      = Color(0xFF202027)
val SFBgNavBar        = Color(0xFF111116)
val SFBgTopBar        = Color(0x99000000)  // Scrolled top bar (60% black)

// Brand Accent
val SFAccent          = Color(0xFFE50914)
val SFAccentDim       = Color(0xFFB20710)
val SFAccentAlt       = Color(0xFFB20710)
val SFAccentGlow      = Color(0x26E50914)

// Text
val SFTextPrimary     = Color(0xFFFFFFFF)
val SFTextSecondary   = Color(0xFFA1A1AA)
val SFTextDisabled    = Color(0xFF5A5D63)  // Disabled / placeholder text
val SFTextOnAccent    = Color(0xFFFFFFFF)  // Text on accent-colored buttons

// Semantic / Badge
val SFDubBg           = Color(0xFF3B65F5)  // DUB badge background
val SFSubBg           = Color(0xFFF53B66)  // SUB badge background
val SFRatingBg        = Color(0xFFFF9800)  // IMDB-style rating chip
val SFRatingText      = Color(0xFF1A1000)  // Rating text
val SFHDTag           = Color(0xFF00C896)  // HD / 4K quality tag

// Divider / Outline
val SFOutline         = Color(0xFF292930)
val SFDivider         = Color(0x1AFFFFFF)  // 10% white divider

// Overlays
val SFPosterOverlay   = Color(0xB3000000)  // 70% black on poster hover
val SFHeroGradStart   = Color(0x00000000)  // Transparent (gradient top)
val SFHeroGradEnd     = Color(0xFF0B0B0F)  // Full bg color (gradient end)

// Player
val SFPlayerBg        = Color(0xFF000000)  // Pure black player background
val SFProgressActive  = Color(0xFFE50914)
val SFProgressBg      = Color(0x33FFFFFF)  // Seek bar track

// State
val SFSuccess         = Color(0xFF22C55E)
val SFWarning         = Color(0xFFF59E0B)
val SFError           = Color(0xFFEA596E)  // Provider offline / error

// Legacy aliases (kept so existing references still compile)
val Purple80          = SFAccent
val PurpleGrey80      = SFBgSurface
val Pink80            = SFAccentAlt
val Purple40          = SFAccentDim
val PurpleGrey40      = SFBgElevated
val Pink40            = SFSubBg
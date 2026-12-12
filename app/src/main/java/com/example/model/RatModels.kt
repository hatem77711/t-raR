package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

enum class RatVariety(
    val displayName: String,
    val primaryFurColor: Color,
    val secondaryFurColor: Color,
    val earInnerColor: Color,
    val noseColor: Color,
    val eyeColor: Color,
    val isDumboEars: Boolean,
    val isCurlyWhiskers: Boolean,
    val hasHoodPattern: Boolean,
    val hasPointedSnout: Boolean
) {
    HOODED(
        displayName = "Black Hooded",
        primaryFurColor = Color(0xFFF6F2EC),
        secondaryFurColor = Color(0xFF332D2B),
        earInnerColor = Color(0xFFEAAFA6),
        noseColor = Color(0xFFE58C8A),
        eyeColor = Color(0xFF1D1816),
        isDumboEars = false,
        isCurlyWhiskers = false,
        hasHoodPattern = true,
        hasPointedSnout = false
    ),
    DUMBO_FAWN(
        displayName = "Silver-Fawn Dumbo",
        primaryFurColor = Color(0xFFD6C5B2),
        secondaryFurColor = Color(0xFFB59F88),
        earInnerColor = Color(0xFFF0BCB4),
        noseColor = Color(0xFFE89B96),
        eyeColor = Color(0xFF231C19),
        isDumboEars = true,
        isCurlyWhiskers = false,
        hasHoodPattern = false,
        hasPointedSnout = false
    ),
    SIAMESE(
        displayName = "Seal Point Siamese",
        primaryFurColor = Color(0xFFF3E7D3),
        secondaryFurColor = Color(0xFF6B4E3D),
        earInnerColor = Color(0xFF8C6B58),
        noseColor = Color(0xFFD98784),
        eyeColor = Color(0xFF3B1218),
        isDumboEars = false,
        isCurlyWhiskers = false,
        hasHoodPattern = false,
        hasPointedSnout = true
    ),
    REX_BLUE(
        displayName = "Russian Blue Rex",
        primaryFurColor = Color(0xFF8C97A4),
        secondaryFurColor = Color(0xFF697482),
        earInnerColor = Color(0xFFE3A6A1),
        noseColor = Color(0xFFD98E8C),
        eyeColor = Color(0xFF1A1C20),
        isDumboEars = true,
        isCurlyWhiskers = true,
        hasHoodPattern = false,
        hasPointedSnout = false
    ),
    BERKSHIRE(
        displayName = "Cinnamon Berkshire",
        primaryFurColor = Color(0xFFA66B46),
        secondaryFurColor = Color(0xFFF7F2EA),
        earInnerColor = Color(0xFFEAB2A8),
        noseColor = Color(0xFFE8908C),
        eyeColor = Color(0xFF1F1815),
        isDumboEars = false,
        isCurlyWhiskers = false,
        hasHoodPattern = false,
        hasPointedSnout = false
    )
}

enum class RatMood(val label: String) {
    CURIOUS("Curious & Sniffing"),
    BOOPED("Nose Booped!"),
    BRUXING("Bruxing & Boggling"),
    POPCORNING("Happy Popcorning!"),
    MUNCHING("Nibbling Happily"),
    NAPPING("Cozy Hammock Nap"),
    GROOMING("Tidying Whiskers")
}

enum class TreatKind {
    BLUEBERRY,
    CHEDDAR,
    YOGURT_DROP,
    SUNFLOWER_SEED,
    GREEN_PEA
}

data class RatTreat(
    val id: String,
    val name: String,
    val note: String,
    val kind: TreatKind,
    val contentmentBoost: Float,
    val energyBoost: Float,
    val trustBoost: Float
)

data class RatAction(
    val id: String,
    val label: String,
    val mood: RatMood,
    val statusText: String
)

enum class BreedCategory(val label: String) {
    ALL("All"),
    EAR_TYPE("Ear Types"),
    COAT_TYPE("Coat Types"),
    MARKING("Markings")
}

data class RatBreedInfo(
    val id: String,
    val name: String,
    val category: BreedCategory,
    val tagline: String,
    val earType: String,
    val coatType: String,
    val temperament: String,
    val careTip: String,
    val geneticsNote: String,
    @DrawableRes val imageResId: Int? = null,
    val stageVariety: RatVariety
)

data class RatBehavior(
    val id: String,
    val title: String,
    val cueLabel: String,
    val meaningTag: String,
    val summary: String,
    val deepDive: String,
    val isPositive: Boolean = true
)

enum class FoodSafety(val label: String) {
    SAFE("Rat Safe"),
    MODERATION("Occasional"),
    TOXIC("Avoid / Unsafe")
}

data class PantryItem(
    val id: String,
    val name: String,
    val safety: FoodSafety,
    val detail: String,
    val servingTip: String
)

data class RatFact(
    val id: String,
    val title: String,
    val body: String
)

data class ReactionEvent(
    val id: Long,
    val label: String,
    val kind: ReactionKind
)

enum class ReactionKind {
    BOOP,
    HEART,
    SPARKLE,
    TREAT,
    ZZZ
}

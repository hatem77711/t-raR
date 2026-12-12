package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.RatCatalog
import com.example.model.BreedCategory
import com.example.model.FoodSafety
import com.example.model.RatAction
import com.example.model.RatBreedInfo
import com.example.model.RatMood
import com.example.model.RatTreat
import com.example.model.RatVariety
import com.example.model.ReactionEvent
import com.example.model.ReactionKind
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RatUiState(
    val companionName: String = "Barnaby",
    val variety: RatVariety = RatVariety.HOODED,
    val mood: RatMood = RatMood.CURIOUS,
    val contentment: Float = 0.72f,
    val energy: Float = 0.68f,
    val trust: Float = 0.78f,
    val boopCount: Int = 0,
    val treatsShared: Int = 0,
    val statusQuip: String = "Barnaby is sniffing the morning breeze and waiting for a nose boop.",
    val lastReaction: ReactionEvent? = null,
    val factIndex: Int = 0,
    val selectedBreedCategory: BreedCategory = BreedCategory.ALL,
    val breedSearchQuery: String = "",
    val inspectedBreed: RatBreedInfo? = null,
    val guideSectionIndex: Int = 0, // 0 = Behavior Decoder, 1 = Safe Pantry
    val pantryQuery: String = "",
    val pantrySafetyFilter: FoodSafety? = null
)

class RatSanctuaryViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(RatUiState())
    val uiState: StateFlow<RatUiState> = _uiState.asStateFlow()

    private var eventCounter = 0L

    fun boopNose() {
        _uiState.update { state ->
            val nextBoops = state.boopCount + 1
            state.copy(
                mood = RatMood.BOOPED,
                boopCount = nextBoops,
                contentment = (state.contentment + 0.05f).coerceAtMost(1f),
                trust = (state.trust + 0.03f).coerceAtMost(1f),
                statusQuip = "${state.companionName} twitched those pink whiskers! (Boop #$nextBoops)",
                lastReaction = ReactionEvent(++eventCounter, "Boop!", ReactionKind.BOOP)
            )
        }
    }

    fun scritchEars() {
        _uiState.update { state ->
            state.copy(
                mood = RatMood.BRUXING,
                contentment = (state.contentment + 0.08f).coerceAtMost(1f),
                trust = (state.trust + 0.05f).coerceAtMost(1f),
                statusQuip = "${state.companionName} is bruxing softly and boggling with bliss!",
                lastReaction = ReactionEvent(++eventCounter, "Brux~", ReactionKind.HEART)
            )
        }
    }

    fun tickleBelly() {
        _uiState.update { state ->
            state.copy(
                mood = RatMood.POPCORNING,
                energy = (state.energy + 0.06f).coerceAtMost(1f),
                contentment = (state.contentment + 0.07f).coerceAtMost(1f),
                statusQuip = "${state.companionName} popped into the air with 50 kHz rat giggles!",
                lastReaction = ReactionEvent(++eventCounter, "Popcorn!", ReactionKind.SPARKLE)
            )
        }
    }

    fun feedTreat(treat: RatTreat) {
        _uiState.update { state ->
            state.copy(
                mood = RatMood.MUNCHING,
                treatsShared = state.treatsShared + 1,
                contentment = (state.contentment + treat.contentmentBoost).coerceAtMost(1f),
                energy = (state.energy + treat.energyBoost).coerceAtMost(1f),
                trust = (state.trust + treat.trustBoost).coerceAtMost(1f),
                statusQuip = "${state.companionName} holds the ${treat.name.lowercase()} in both tiny paws!",
                lastReaction = ReactionEvent(++eventCounter, "+${treat.name}", ReactionKind.TREAT)
            )
        }
    }

    fun performAction(action: RatAction) {
        _uiState.update { state ->
            val kind = when (action.mood) {
                RatMood.NAPPING -> ReactionKind.ZZZ
                RatMood.BRUXING -> ReactionKind.HEART
                else -> ReactionKind.SPARKLE
            }
            val energyDelta = if (action.mood == RatMood.NAPPING) 0.14f else -0.04f
            state.copy(
                mood = action.mood,
                energy = (state.energy + energyDelta).coerceIn(0.2f, 1f),
                contentment = (state.contentment + 0.06f).coerceAtMost(1f),
                statusQuip = "${state.companionName}: ${action.statusText}",
                lastReaction = ReactionEvent(++eventCounter, action.label, kind)
            )
        }
    }

    fun selectVariety(variety: RatVariety) {
        _uiState.update { state ->
            state.copy(
                variety = variety,
                mood = RatMood.CURIOUS,
                statusQuip = "${state.companionName} is now rocking the ${variety.displayName} look!",
                lastReaction = ReactionEvent(++eventCounter, variety.displayName, ReactionKind.SPARKLE)
            )
        }
    }

    fun renameCompanion(newName: String) {
        val trimmed = newName.trim().take(18)
        if (trimmed.isNotEmpty()) {
            _uiState.update { state ->
                state.copy(
                    companionName = trimmed,
                    statusQuip = "$trimmed wiggles their ears at the sound of their name!"
                )
            }
        }
    }

    fun nextFact() {
        _uiState.update { state ->
            state.copy(factIndex = (state.factIndex + 1) % RatCatalog.facts.size)
        }
    }

    fun setBreedCategory(category: BreedCategory) {
        _uiState.update { it.copy(selectedBreedCategory = category) }
    }

    fun setBreedSearchQuery(query: String) {
        _uiState.update { it.copy(breedSearchQuery = query) }
    }

    fun openBreedDetail(breed: RatBreedInfo?) {
        _uiState.update { it.copy(inspectedBreed = breed) }
    }

    fun setGuideSection(index: Int) {
        _uiState.update { it.copy(guideSectionIndex = index) }
    }

    fun setPantryQuery(query: String) {
        _uiState.update { it.copy(pantryQuery = query) }
    }

    fun setPantrySafetyFilter(safety: FoodSafety?) {
        _uiState.update { it.copy(pantrySafetyFilter = safety) }
    }
}

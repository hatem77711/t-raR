package com.example

import com.example.data.RatCatalog
import com.example.model.FoodSafety
import com.example.model.RatMood
import com.example.model.RatVariety
import com.example.viewmodel.RatSanctuaryViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun companionInteractionsUpdateState() {
        val vm = RatSanctuaryViewModel()
        val initialContentment = vm.uiState.value.contentment

        vm.boopNose()
        assertEquals(RatMood.BOOPED, vm.uiState.value.mood)
        assertEquals(1, vm.uiState.value.boopCount)
        assertTrue(vm.uiState.value.contentment > initialContentment)

        vm.scritchEars()
        assertEquals(RatMood.BRUXING, vm.uiState.value.mood)

        vm.tickleBelly()
        assertEquals(RatMood.POPCORNING, vm.uiState.value.mood)

        val treat = RatCatalog.treats.first()
        vm.feedTreat(treat)
        assertEquals(RatMood.MUNCHING, vm.uiState.value.mood)
        assertEquals(1, vm.uiState.value.treatsShared)

        vm.selectVariety(RatVariety.DUMBO_FAWN)
        assertEquals(RatVariety.DUMBO_FAWN, vm.uiState.value.variety)

        vm.renameCompanion("Pippin")
        assertEquals("Pippin", vm.uiState.value.companionName)
    }

    @Test
    fun catalogHasCompleteBreedsBehaviorsAndPantrySafety() {
        assertTrue(RatCatalog.breeds.size >= 5)
        assertTrue(RatCatalog.behaviors.size >= 5)
        assertTrue(RatCatalog.pantryItems.any { it.safety == FoodSafety.SAFE })
        assertTrue(RatCatalog.pantryItems.any { it.safety == FoodSafety.TOXIC })
    }
}

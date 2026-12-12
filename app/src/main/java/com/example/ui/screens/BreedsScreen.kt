package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RatCatalog
import com.example.model.BreedCategory
import com.example.model.RatBreedInfo
import com.example.model.RatVariety
import com.example.viewmodel.RatUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BreedsScreen(
    uiState: RatUiState,
    onCategorySelect: (BreedCategory) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onBreedClick: (RatBreedInfo?) -> Unit,
    onBringToSanctuary: (RatVariety) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredBreeds = RatCatalog.breeds.filter { breed ->
        val matchesCategory = uiState.selectedBreedCategory == BreedCategory.ALL ||
            breed.category == uiState.selectedBreedCategory
        val q = uiState.breedSearchQuery.trim().lowercase()
        val matchesQuery = q.isEmpty() ||
            breed.name.lowercase().contains(q) ||
            breed.tagline.lowercase().contains(q) ||
            breed.coatType.lowercase().contains(q)
        matchesCategory && matchesQuery
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = stringResource(R.string.breeds_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Explore iconic ear shapes, coat mutations, and markings",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = uiState.breedSearchQuery,
                    onValueChange = onSearchQueryChange,
                    placeholder = { Text("Search Dumbo, Rex, Siamese...") },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                    trailingIcon = {
                        if (uiState.breedSearchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchQueryChange("") }) {
                                Icon(Icons.Outlined.Close, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("breed_search_input")
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(BreedCategory.entries) { category ->
                        FilterChip(
                            selected = uiState.selectedBreedCategory == category,
                            onClick = { onCategorySelect(category) },
                            label = { Text(category.label) },
                            modifier = Modifier.testTag("breed_filter_${category.name.lowercase()}")
                        )
                    }
                }
            }

            if (filteredBreeds.isEmpty()) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        ),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Pets,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(36.dp)
                            )
                            Text(
                                text = "No matching varieties",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Try clearing your search or choosing All varieties.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(filteredBreeds, key = { it.id }) { breed ->
                    BreedAtlasCard(
                        breed = breed,
                        isCurrentCompanion = breed.stageVariety == uiState.variety,
                        onClick = { onBreedClick(breed) }
                    )
                }
            }
        }
    }

    uiState.inspectedBreed?.let { breed ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { onBreedClick(null) },
            sheetState = sheetState
        ) {
            BreedDetailSheetContent(
                breed = breed,
                onBringToSanctuary = {
                    onBringToSanctuary(breed.stageVariety)
                    onBreedClick(null)
                }
            )
        }
    }
}

@Composable
private fun BreedAtlasCard(
    breed: RatBreedInfo,
    isCurrentCompanion: Boolean,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("breed_card_${breed.id}")
            .clickable(onClick = onClick)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(176.dp)
                    .background(MaterialTheme.colorScheme.surfaceContainer)
            ) {
                if (breed.imageResId != null) {
                    Image(
                        painter = painterResource(id = breed.imageResId),
                        contentDescription = breed.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    VarietyPortraitFallback(
                        variety = breed.stageVariety,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = breed.category.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    if (isCurrentCompanion) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "In Sanctuary",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = breed.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = breed.tagline,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${breed.earType} • ${breed.coatType}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun VarietyPortraitFallback(variety: RatVariety, modifier: Modifier = Modifier) {
    val bgTop = MaterialTheme.colorScheme.surfaceContainerLow
    val bgBottom = MaterialTheme.colorScheme.surfaceContainer
    Canvas(modifier = modifier) {
        drawRect(Brush.verticalGradient(listOf(bgTop, bgBottom)))
        val cx = size.width * 0.5f
        val cy = size.height * 0.56f
        val u = minOf(size.width, size.height) * 0.34f

        // Cozy botanical halo
        drawCircle(
            color = variety.secondaryFurColor.copy(alpha = 0.16f),
            radius = u * 1.45f,
            center = Offset(cx, cy - u * 0.1f)
        )

        // Body & head silhouette
        drawOval(
            color = variety.primaryFurColor,
            topLeft = Offset(cx - u * 1.1f, cy - u * 0.35f),
            size = Size(u * 2.1f, u * 1.25f)
        )
        if (variety == RatVariety.BERKSHIRE) {
            drawOval(
                color = variety.secondaryFurColor,
                topLeft = Offset(cx - u * 0.65f, cy + u * 0.25f),
                size = Size(u * 1.3f, u * 0.55f)
            )
        }
        // Ears
        val earY = if (variety.isDumboEars) cy - u * 0.45f else cy - u * 0.85f
        val earR = if (variety.isDumboEars) u * 0.42f else u * 0.32f
        drawCircle(variety.primaryFurColor, radius = earR, center = Offset(cx - u * 0.25f, earY))
        drawCircle(variety.earInnerColor, radius = earR * 0.6f, center = Offset(cx - u * 0.23f, earY + earR * 0.1f))
        drawCircle(variety.primaryFurColor, radius = earR, center = Offset(cx + u * 0.42f, earY + u * 0.04f))
        drawCircle(variety.earInnerColor, radius = earR * 0.6f, center = Offset(cx + u * 0.44f, earY + earR * 0.12f))

        // Eye & nose
        drawCircle(variety.eyeColor, radius = u * 0.11f, center = Offset(cx + u * 0.45f, cy - u * 0.20f))
        drawCircle(Color.White, radius = u * 0.04f, center = Offset(cx + u * 0.48f, cy - u * 0.23f))
        drawCircle(variety.noseColor, radius = u * 0.10f, center = Offset(cx + u * 0.96f, cy + u * 0.05f))

        // Curly whiskers for Rex
        if (variety.isCurlyWhiskers) {
            val wPath = Path().apply {
                moveTo(cx + u * 0.92f, cy + u * 0.08f)
                quadraticTo(cx + u * 1.2f, cy - u * 0.08f, cx + u * 1.45f, cy + u * 0.06f)
            }
            drawPath(wPath, color = Color(0xFF473B35), style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))
        }
    }
}

@Composable
private fun BreedDetailSheetContent(
    breed: RatBreedInfo,
    onBringToSanctuary: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (breed.imageResId != null) {
            Image(
                painter = painterResource(id = breed.imageResId),
                contentDescription = breed.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(MaterialTheme.shapes.large)
            )
        }

        Text(
            text = breed.name,
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = breed.tagline,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        DetailFactBlock("Temperament", breed.temperament)
        DetailFactBlock("Coat & Ears", "${breed.coatType} • ${breed.earType}")
        DetailFactBlock("Care Tip", breed.careTip)
        DetailFactBlock("Genetics & History", breed.geneticsNote)

        Button(
            onClick = onBringToSanctuary,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("bring_to_sanctuary_button")
        ) {
            Icon(
                imageVector = Icons.Outlined.Pets,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.size(8.dp))
            Text(stringResource(R.string.action_set_companion))
        }
    }
}

@Composable
private fun DetailFactBlock(title: String, body: String) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RatCatalog
import com.example.model.RatAction
import com.example.model.RatTreat
import com.example.model.RatVariety
import com.example.model.TreatKind
import com.example.ui.components.InteractiveRatStage
import com.example.viewmodel.RatUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SanctuaryScreen(
    uiState: RatUiState,
    onBoopNose: () -> Unit,
    onScritchEars: () -> Unit,
    onTickleBelly: () -> Unit,
    onFeedTreat: (RatTreat) -> Unit,
    onPerformAction: (RatAction) -> Unit,
    onSelectVariety: (RatVariety) -> Unit,
    onRenameCompanion: (String) -> Unit,
    onNextFact: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showRenameDialog by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Cozy Sanctuary Hero Banner
            item {
                SanctuaryHeroHeader(
                    companionName = uiState.companionName,
                    varietyName = uiState.variety.displayName,
                    moodLabel = uiState.mood.label,
                    onEditNameClick = { showRenameDialog = true }
                )
            }

            // 2. Interactive Rat Stage + Direct Tactile Actions
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ),
                    shape = MaterialTheme.shapes.large,
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        InteractiveRatStage(
                            variety = uiState.variety,
                            mood = uiState.mood,
                            lastReaction = uiState.lastReaction,
                            onBoopNose = onBoopNose,
                            onScritchEars = onScritchEars,
                            onTickleBelly = onTickleBelly
                        )

                        Text(
                            text = uiState.statusQuip,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Text(
                            text = stringResource(R.string.tap_hint),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AssistChip(
                                onClick = onBoopNose,
                                label = { Text("Boop Nose") },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Outlined.Pets,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("boop_nose_button")
                            )
                            AssistChip(
                                onClick = onScritchEars,
                                label = { Text("Scritch Ears") },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Outlined.FavoriteBorder,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("scritch_ears_button")
                            )
                        }
                    }
                }
            }

            // 3. Companion Coat Switcher
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Companion Coat & Ears",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(RatVariety.entries) { variety ->
                            val selected = variety == uiState.variety
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectVariety(variety) },
                                label = { Text(variety.displayName) },
                                modifier = Modifier.testTag("variety_chip_${variety.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            // 4. Wellness & Bond Meters
            item {
                WellnessMetersCard(
                    contentment = uiState.contentment,
                    energy = uiState.energy,
                    trust = uiState.trust,
                    boopCount = uiState.boopCount,
                    treatsShared = uiState.treatsShared
                )
            }

            // 5. Treat Tray
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Offer a Rat-Safe Treat",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(RatCatalog.treats, key = { it.id }) { treat ->
                            TreatCard(
                                treat = treat,
                                onClick = { onFeedTreat(treat) }
                            )
                        }
                    }
                }
            }

            // 6. Play & Cozy Behaviors
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Cozy Rituals",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RatCatalog.actions.forEach { action ->
                            AssistChip(
                                onClick = { onPerformAction(action) },
                                label = { Text(action.label) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Outlined.AutoAwesome,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                modifier = Modifier.testTag("action_chip_${action.id}")
                            )
                        }
                    }
                }
            }

            // 7. Fun Fact Card
            item {
                val fact = RatCatalog.facts[uiState.factIndex]
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                    ),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Field Note: ${fact.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = onNextFact,
                                modifier = Modifier.testTag("next_fact_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Refresh,
                                    contentDescription = "Next rat fact",
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                        Text(
                            text = fact.body,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }
    }

    if (showRenameDialog) {
        RenameCompanionDialog(
            currentName = uiState.companionName,
            onDismiss = { showRenameDialog = false },
            onConfirm = { newName ->
                onRenameCompanion(newName)
                showRenameDialog = false
            }
        )
    }
}

@Composable
private fun SanctuaryHeroHeader(
    companionName: String,
    varietyName: String,
    moodLabel: String,
    onEditNameClick: () -> Unit
) {
    Card(
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(156.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_sanctuary),
                contentDescription = "Cozy sunlit rat sanctuary nook",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xDD221914),
                                Color(0x99221914),
                                Color(0x22221914)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = moodLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = companionName,
                            style = MaterialTheme.typography.displaySmall,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "$varietyName • ${stringResource(R.string.sanctuary_subtitle)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF3E7D9)
                        )
                    }
                    Surface(
                        color = Color.White.copy(alpha = 0.22f),
                        shape = CircleShape
                    ) {
                        IconButton(
                            onClick = onEditNameClick,
                            modifier = Modifier.testTag("rename_rat_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Edit,
                                contentDescription = stringResource(R.string.action_rename),
                                tint = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WellnessMetersCard(
    contentment: Float,
    energy: Float,
    trust: Float,
    boopCount: Int,
    treatsShared: Int
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Companion Bond",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "$boopCount boops • $treatsShared treats",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            MeterRow("Contentment", contentment, MaterialTheme.colorScheme.primary)
            MeterRow("Energy", energy, MaterialTheme.colorScheme.tertiary)
            MeterRow("Trust", trust, MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
private fun MeterRow(label: String, value: Float, color: Color) {
    val animated by animateFloatAsState(
        targetValue = value.coerceIn(0f, 1f),
        animationSpec = tween(350),
        label = label
    )
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "${(animated * 100).toInt()}%",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        LinearProgressIndicator(
            progress = { animated },
            color = color,
            trackColor = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
        )
    }
}

@Composable
private fun TreatCard(
    treat: RatTreat,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier
            .width(144.dp)
            .testTag("treat_card_${treat.id}")
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)),
                contentAlignment = Alignment.Center
            ) {
                TreatBadgeCanvas(kind = treat.kind, modifier = Modifier.size(28.dp))
            }
            Text(
                text = treat.name,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = treat.note,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun TreatBadgeCanvas(kind: TreatKind, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * 0.36f
        when (kind) {
            TreatKind.GREEN_PEA -> {
                drawCircle(Color(0xFF5D9A54), radius = r, center = Offset(cx, cy))
                drawCircle(Color(0xFF8CD07E), radius = r * 0.32f, center = Offset(cx - r * 0.25f, cy - r * 0.25f))
            }
            TreatKind.BLUEBERRY -> {
                drawCircle(Color(0xFF42548B), radius = r, center = Offset(cx, cy))
                drawCircle(Color(0xFF7084BF), radius = r * 0.3f, center = Offset(cx - r * 0.28f, cy - r * 0.28f))
            }
            TreatKind.YOGURT_DROP -> {
                drawCircle(Color(0xFFF9EFE4), radius = r * 0.95f, center = Offset(cx, cy + r * 0.12f))
                drawCircle(Color(0xFFF9EFE4), radius = r * 0.5f, center = Offset(cx, cy - r * 0.38f))
            }
            TreatKind.SUNFLOWER_SEED -> {
                drawOval(
                    color = Color(0xFF3E3530),
                    topLeft = Offset(cx - r * 0.65f, cy - r * 0.95f),
                    size = androidx.compose.ui.geometry.Size(r * 1.3f, r * 1.9f)
                )
                drawLine(
                    color = Color(0xFFDCD3C8),
                    start = Offset(cx, cy - r * 0.7f),
                    end = Offset(cx, cy + r * 0.7f),
                    strokeWidth = 2.dp.toPx()
                )
            }
            TreatKind.CHEDDAR -> {
                drawRect(
                    color = Color(0xFFE7A538),
                    topLeft = Offset(cx - r * 0.8f, cy - r * 0.7f),
                    size = androidx.compose.ui.geometry.Size(r * 1.6f, r * 1.4f)
                )
                drawCircle(Color(0xFFC5821D), radius = r * 0.2f, center = Offset(cx - r * 0.2f, cy - r * 0.1f))
                drawCircle(Color(0xFFC5821D), radius = r * 0.16f, center = Offset(cx + r * 0.35f, cy + r * 0.25f))
            }
        }
    }
}

@Composable
private fun RenameCompanionDialog(
    currentName: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var text by remember { mutableStateOf(currentName) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Name Your Rat") },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = { if (it.length <= 18) text = it },
                singleLine = true,
                label = { Text("Companion name") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("rename_rat_input")
            )
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(text) },
                enabled = text.isNotBlank(),
                modifier = Modifier.testTag("rename_rat_confirm")
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

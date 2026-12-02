package com.armsx2.ui.home

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.armsx2.GameInfo
import com.armsx2.i18n.str
import com.armsx2.ui.settings.controllerFocusable

/**
 * ArnaSX2: Lichii-style "spotlight" hero at the top of the library. It shows the focused game, or
 * otherwise the last game played: blurred cover backdrop, a sharp cover card, a big title, chips
 * and a Play pill. Blur needs Android 12+; older devices get the scrimmed cover without blur.
 * Needs proper testing on phones in portrait (narrow width) and on controller navigation.
 */
object ArnaUi {
    /** Shows the spotlight hero above the library. */
    val showHero = mutableStateOf(true)
}

@Composable
internal fun SpotlightHero(
    game: GameInfo,
    fromRecents: Boolean,
    onPlay: () -> Unit,
    onMore: () -> Unit,
) {
    val compactWidth = LocalConfiguration.current.screenWidthDp < 600
    val heroHeight = if (compactWidth) 196.dp else 232.dp
    val scheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(24.dp)

    Box(
        Modifier
            .fillMaxWidth()
            .padding(top = 6.dp, bottom = 4.dp)
            .height(heroHeight)
            .clip(shape)
            .background(scheme.surfaceVariant)
            .border(1.dp, Color.White.copy(alpha = 0.07f), shape),
    ) {
        Crossfade(targetState = game, label = "arna-hero-backdrop") { shown ->
            GameCover(
                game = shown,
                modifier = Modifier.fillMaxWidth().fillMaxHeight().blur(28.dp),
                cornerRadius = 0.dp,
                contentScale = ContentScale.Crop,
                placeholderText = false,
            )
        }
        // Readability scrim: solid on the text side, fading toward the art.
        Box(
            Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .background(
                    Brush.horizontalGradient(
                        0f to scheme.background.copy(alpha = 0.94f),
                        0.6f to scheme.background.copy(alpha = 0.72f),
                        1f to scheme.background.copy(alpha = 0.30f),
                    ),
                ),
        )
        Box(
            Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .background(
                    Brush.verticalGradient(
                        0.5f to Color.Transparent,
                        1f to scheme.background.copy(alpha = 0.55f),
                    ),
                ),
        )

        Row(
            Modifier.fillMaxWidth().fillMaxHeight().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Crossfade(targetState = game, label = "arna-hero-cover") { shown ->
                GameCover(
                    game = shown,
                    modifier = Modifier.fillMaxHeight().aspectRatio(0.72f),
                    cornerRadius = 14.dp,
                    contentScale = ContentScale.Crop,
                    placeholderText = true,
                )
            }
            Spacer(Modifier.width(18.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.Center) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = game.platform.name,
                        color = scheme.onPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(scheme.primary)
                            .padding(horizontal = 10.dp, vertical = 3.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = listOfNotNull(game.serial, game.extension.ifBlank { null }).joinToString("  •  "),
                        color = scheme.onSurfaceVariant,
                        style = MaterialTheme.typography.labelMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    text = game.displayTitle(false),
                    color = scheme.onSurface,
                    style = if (compactWidth) MaterialTheme.typography.titleLarge else MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (fromRecents) str("arna.hero.continue") else str("arna.hero.selected"),
                    color = scheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                )
                Spacer(Modifier.height(14.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val pill = RoundedCornerShape(22.dp)
                    Row(
                        Modifier
                            .height(44.dp)
                            .clip(pill)
                            .controllerFocusable("arna-hero-play", pill, onConfirm = onPlay)
                            .clickable(onClick = onPlay)
                            .background(scheme.primary)
                            .padding(horizontal = 22.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text("▶", color = scheme.onPrimary, fontSize = 14.sp)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            str("arna.hero.play"),
                            color = scheme.onPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                    Box(
                        Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .controllerFocusable("arna-hero-more", RoundedCornerShape(22.dp), onConfirm = onMore)
                            .clickable(onClick = onMore)
                            .background(Color.White.copy(alpha = 0.10f))
                            .border(1.dp, Color.White.copy(alpha = 0.14f), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("⋯", color = scheme.onSurface, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

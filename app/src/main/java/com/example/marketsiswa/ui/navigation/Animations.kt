package com.example.marketsiswa.ui.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally

/**
 * Material Design Transition Animations
 * Motion provides meaning dan helps user understand screen changes
 */

fun slideInFromRight(): EnterTransition = slideInHorizontally(
    initialOffsetX = { fullWidth -> fullWidth }
) + fadeIn()

fun slideOutToRight(): ExitTransition = slideOutHorizontally(
    targetOffsetX = { fullWidth -> fullWidth }
) + fadeOut()

fun slideInFromLeft(): EnterTransition = slideInHorizontally(
    initialOffsetX = { fullWidth -> -fullWidth }
) + fadeIn()

fun slideOutToLeft(): ExitTransition = slideOutHorizontally(
    targetOffsetX = { fullWidth -> -fullWidth }
) + fadeOut()

fun fadeInOut(): EnterTransition = fadeIn()

fun fadeOutIn(): ExitTransition = fadeOut()

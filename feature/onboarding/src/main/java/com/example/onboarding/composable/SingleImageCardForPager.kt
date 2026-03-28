package com.example.onboarding.composable

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import coil.compose.AsyncImage
import com.example.onboarding.data.Page
import kotlin.math.absoluteValue


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun SingleImageCard(page : Int, pagerState: PagerState, item: Page){
    val pageOffset =
        (pagerState.currentPage - page) + (pagerState.currentPageOffsetFraction).absoluteValue

    Card (modifier = Modifier.graphicsLayer{
        androidx.compose.ui.util.lerp(
            0.8f,
            stop = 1f,
            fraction = 1f - pageOffset.coerceIn(0f,1f).also { scale ->
                scaleX = scale
                scaleY = scale
        })
    }, shape = RoundedCornerShape(12.dp), elevation = CardDefaults.cardElevation(8.dp)){
        AsyncImage(
            model = item.image,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }

}
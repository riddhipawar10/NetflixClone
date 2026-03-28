package com.example.onboarding.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.onboarding.composable.SingleImageCard
import com.example.onboarding.data.pageList
import com.example.common.composable.CustomButton

@Composable
fun OnBoardScreen(navigation: () -> Unit, modifier: Modifier = Modifier){

    val pagerState = rememberPagerState(initialPage = 0) {
        pageList.size
    }

    val currentItem by remember{
        derivedStateOf {
            pagerState.settledPage
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(
            contentPadding = PaddingValues(horizontal = 65.dp),
            state = pagerState,
            modifier = Modifier.height(500.dp)
        ) {
            SingleImageCard(it, pagerState, pageList[it])
        }
        Text(
            text = pageList[currentItem].title,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 15.dp),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = pageList[currentItem].description,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 15.dp),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(15.dp))
        if (currentItem == pageList.lastIndex) {
            CustomButton(onClick = {
                navigation()
            })
        }
    }
}

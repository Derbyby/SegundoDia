package com.example.segundodia.onBoardViews

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.segundodia.data.PageData
import com.example.segundodia.dataStore.StoreBoarding
import com.example.segundodia.R

@Composable
fun MainOnBoarding(navController: NavController, store: StoreBoarding){
    val items = ArrayList<PageData>()

    items.add(
        PageData(
            image = R.raw.robot,
            titulo = "Primer titulo",
            descripcion = "Descripcion 1"
        )
    )

    items.add(
        PageData(
            image = R.raw.orange,
            titulo = "Segundo titulo",
            descripcion = "Descripcion 2"
        )
    )

    items.add(
        PageData(
            image = R.raw.tick,
            titulo = "Tercer titulo",
            descripcion = "Descripcion 3"
        )
    )

    val pagerState  = rememberPagerState(
        pageCount = { items.size }, // Changed this line
        // infiniteLoop = false, // This parameter is deprecated
        initialPage = 0
    )

    OnBoardingPager(
        item=items,pagerState = pagerState,modifier= Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .background(Color.White),
        navController,store
    )
}
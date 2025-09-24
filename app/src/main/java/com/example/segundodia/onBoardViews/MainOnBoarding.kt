package com.example.segundodia.onBoardViews

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.segundodia.R
import com.example.segundodia.data.PageData
import com.example.segundodia.dataStore.StoreBoarding

@Composable
fun mainOnBoarding(navController: NavController, store: StoreBoarding){
    val items = ArrayList<PageData>()

    items.add(
        PageData(
            imagen = R.raw.robot,
            titulo = "Hola",
            descripcion = "Bienvenido a Orange Skate"
        )
    )
}
package com.example.noticieroapp.screens

import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noticieroapp.R
import com.example.noticieroapp.ui.theme.NoticieroAppTheme
import com.google.accompanist.systemuicontroller.rememberSystemUiController


@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun NewsScreen() {
    val systemUiController = rememberSystemUiController()

    listOf("Noticias", "Eventos", "Clima")

    SideEffect {
        systemUiController.setStatusBarColor(
            color = Color.Black,
            darkIcons = true
        )
    }

    Column(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxSize()
            .background(Color.White)
    ) {

        TopAppBar(
            title = {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    leadingIcon = {
                        Icon(Icons.Default.Home, contentDescription = null)
                    },
                    placeholder = { Text("Buscar") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true
                )
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
        )

        // Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TabButton(
                text = "Noticias",
                selected = true,
                enabled = true,
                onClick = { }
            )
            TabButton(
                text = "Eventos",
                selected = false,
                enabled = true,
                onClick = { }
            )
            TabButton(
                text = "Clima",
                selected = false,
                enabled = true,
                onClick = { }
            )
        }

        Column(modifier = Modifier.padding(8.dp)) {
            Text(
                "Últimas noticias",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp)
            )


            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    listOf(
                        "El presidente de EE.UU. no muestra signos...",
                        "Bañarse en la piscina del desierto de Cleopatra",
                        "Gigantes tecnológicos"
                    )
                ) { title ->
                    NewsCarouselCard(title, subtitle = "01 de Septiembre")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Alrededor del mundo",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            // Grid vertical de noticias
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.height(420.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(2.dp)
            ) {
                items(
                    listOf(
                        Pair(
                            "El presidente de EE.UU. no muestra signos de arrepentimiento ...",
                            R.drawable.trump
                        ),
                        Pair(
                            "Bañarse en la piscina del desierto de Cleopatra",
                            R.drawable.cleopatra
                        ),
                        Pair("Gigantes tecnológicos", R.drawable.tecnologia),
                        Pair("El rover de Marte envía...", R.drawable.marte)
                    )
                ) { (title, imageRes) ->
                    NewsGridCard(title, imageRes)
                }
            }
        }
    }
}

@Composable
fun NewsCarouselCard(title: String, subtitle: String) {
    Box(
        modifier = Modifier
            .width(270.dp)
            .height(150.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF1976D2))
            .padding(12.dp),

        contentAlignment = Alignment.BottomEnd
    ) {
        Column {
            Text(
                title,
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                maxLines = 15,
                color = Color.White,
                modifier = Modifier.padding(10.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                subtitle,
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp,
                maxLines = 1,
                color = Color.White
            )
        }
    }
}

@Composable
fun NewsGridCard(title: String, imageRes: Int?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(175.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {

        imageRes?.let {
            Image(
                painter = painterResource(id = it),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .background(
                    Color.LightGray,
                    shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                )
                .padding(8.dp)
        ) {
            Text(
                title,
                fontWeight = FontWeight.Black,
                fontSize = 15.sp,
                maxLines = 3,
            )
        }
    }
}


@Composable
fun TabButton(text: String, selected: Boolean, enabled: Boolean, onClick: () -> Unit) {
    var textWidth by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .wrapContentWidth()
            .clickable(enabled = enabled, onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = text,
            fontSize = 30.sp,
            color = if (selected) Color.Black else Color.Gray,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.onSizeChanged { textWidth = it.width }
        )

        if (selected) {

            Box(
                modifier = Modifier

                    .padding(top = 0.dp)
                    .height(4.dp)
                    .width(with(LocalDensity.current) { (textWidth / 2).toDp() })
                    .background(Color(0xFF1976D2))
            )
        }
    }
}


@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun HomeScreenPreview() {
    NoticieroAppTheme {
        NewsScreen()
    }
}

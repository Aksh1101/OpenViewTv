package com.aksh.openviewtv.feature.home.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun HomeHeader(modifier: Modifier = Modifier) {

    Column(modifier = modifier.fillMaxWidth()
        .padding(horizontal = 32.dp, vertical = 24.dp))
    {
        Text(text = "OpenView Tv",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(text = "Discover free videos from across the web",
            style = MaterialTheme.typography.titleMedium)
    }

}
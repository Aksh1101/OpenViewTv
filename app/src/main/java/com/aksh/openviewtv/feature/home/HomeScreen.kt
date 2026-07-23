package com.aksh.openviewtv.feature.home

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aksh.openviewtv.core.data.FakeVideoRepository
import com.aksh.openviewtv.feature.home.components.CategorySection
import com.aksh.openviewtv.feature.home.components.HomeHeader


@Composable
fun HomeScreen(
    onVideoClick: (String) -> Unit
) {

    val categories = remember  {FakeVideoRepository.getCategories()}

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {

        item {
            HomeHeader()
        }

        items(
            items = categories,
            key = { it.id }
        ) { category ->

            CategorySection(
                category = category,
                onVideoClick = {
                    Log.d("OpenViewTV", "HomeScreen: ${it.id}")
                    onVideoClick(it.id)
                }
            )
        }
    }
}
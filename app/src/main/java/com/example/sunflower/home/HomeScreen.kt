package com.example.sunflower.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.sunflower.R
import com.example.sunflower.component.HomeTopAppBar
import com.example.sunflower.garden.GardenScreen
import com.example.sunflower.plantlist.PlantListScreen
import com.example.sunflower.plantlist.PlantListViewModel
import kotlinx.coroutines.launch

enum class HomePage(val title: String, @DrawableRes val drawable: Int) {
    MY_GARDEN("My garden", R.drawable.ic_my_garden_active),
    PLANT_LIST("Plant list", R.drawable.ic_plant_list_active)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onPlantClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PlantListViewModel = hiltViewModel()
) {
    val pages = HomePage.entries
    val pagerState = rememberPagerState(pageCount = { pages.size })
    val coroutineScope = rememberCoroutineScope()
    val isPlantListPage = pagerState.currentPage == HomePage.PLANT_LIST.ordinal
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    Scaffold(topBar = {
        HomeTopAppBar(
            "Sunflower",
            onFilterClick = viewModel::filterPlantList,
            showFilterAction = isPlantListPage,
            scrollBehavior = scrollBehavior
        )
    }, modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection)) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            TabRow(selectedTabIndex = pagerState.currentPage) {
                pages.forEachIndexed { index, homePage ->
                    Tab(selected = index == pagerState.currentPage, onClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    }, text = { Text(text = homePage.title) }, icon = {
                        Icon(
                            painter = painterResource(homePage.drawable), homePage.title
                        )
                    })
                }
            }
            HorizontalPager(state = pagerState) { index ->
                when (pages[index]) {
                    HomePage.MY_GARDEN -> GardenScreen(addPlantClick = {
                        coroutineScope.launch {
                            pagerState.scrollToPage(
                                HomePage.PLANT_LIST.ordinal
                            )
                        }
                    }, onPlantClick = onPlantClick, modifier = Modifier.fillMaxSize())

                    HomePage.PLANT_LIST -> PlantListScreen(
                        onPlantClick = onPlantClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
package com.example.sunflower.plantlist

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.model.Plant

@Composable
fun PlantListScreen(
    onPlantClick: (String) -> Unit,
    modifier: Modifier = Modifier, viewModel: PlantListViewModel = hiltViewModel()
) {
    val plantList by viewModel.plantList.collectAsStateWithLifecycle()
    PlantList(plantList, onPlantClick, modifier)
}

@Composable
fun PlantList(plantList: List<Plant>, onPlantClick: (String) -> Unit, modifier: Modifier) {
    LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = modifier) {
        items(items = plantList, key = { it.plantId }) { plant ->
            PlantListItem(plant, onPlantClick, modifier = Modifier.padding(8.dp))
        }
    }
}

@Composable
fun PlantListItem(plant: Plant, onPlantClick: (String) -> Unit, modifier: Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
        modifier = modifier.clickable(onClick = { onPlantClick(plant.plantId) })
    ) {
        Column() {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("https://mars.nasa.gov/msl-raw-images/msss/01000/mcam/1000MR0044631300503690E01_DXXX.jpg")
                    .crossfade(true)
                    .build(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(95.dp),
                contentDescription = "",
                contentScale = ContentScale.Crop
            )
            /*Image(
                painterResource(1), contentDescription = "",
                modifier = Modifier
                    .size(12.dp)
                    .clip(shape= CircleShape),
                contentScale=ContentScale.Crop
            )*/
            Text(
                text = plant.name,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp, horizontal = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun PlantListScreenPreview() {
    PlantList(
        listOf(
            Plant(
                "1",
                "Apple apple apple apple apple apple apple apple apple",
                "Apple",
                growZoneNumber = 1
            ),
            Plant(
                "2",
                "Banana",
                "Banana",
                growZoneNumber = 2,
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/5/55/Apple_orchard_in_Tasmania.jpg"
            ),
            Plant("3", "Carrot", "Carrot", growZoneNumber = 3),
            Plant("4", "Dill", "Dill", growZoneNumber = 3),
        ), {}, modifier = Modifier.fillMaxSize()
    )
}
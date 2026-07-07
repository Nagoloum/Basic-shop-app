package com.example.jetpackcompose.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.jetpackcompose.data.listeBiens
import com.example.jetpackcompose.ui.components.BienCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeBiensScreen(
    navController: NavController
) {

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text("Liste des biens")
                }
            )
        }

    ) { paddingValues ->

        LazyColumn(

            modifier = Modifier
                .padding(paddingValues)
                .padding(8.dp),

            contentPadding = PaddingValues(8.dp)

        ) {

            items(listeBiens) { bien ->

                BienCard(

                    bien = bien,

                    onClick = {

                        navController.navigate("detail/${bien.id}")

                    }

                )

                Spacer(modifier = Modifier.height(8.dp))

            }

        }

    }

}
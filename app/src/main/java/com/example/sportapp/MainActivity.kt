package com.example.sportsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sportsapp.data.SportsData
import com.example.sportsapp.ui.SportsViewModel
import androidx.compose.runtime.Composable

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            Surface(
                modifier = Modifier.fillMaxSize()
            ) {

                SportsScreen()
            }
        }
    }
}

@Composable
fun SportsScreen(
    viewModel: SportsViewModel = viewModel()
) {

    val selectedSport by
    viewModel.selectedSport.collectAsStateWithLifecycle()

    Column {

        Text(
            text = "Sports App",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(
                SportsData.sports
            ) { sport ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {

                            viewModel.updateSport(
                                sport
                            )
                        }
                ) {

                    Column(
                        modifier = Modifier.padding(
                            16.dp
                        )
                    ) {

                        Text(
                            sport.name
                        )

                        Text(
                            "${sport.players} players"
                        )
                    }
                }
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Column(
                modifier = Modifier.padding(
                    16.dp
                )
            ) {

                Text(
                    selectedSport.name,
                    style =
                        MaterialTheme.typography.titleLarge
                )

                Spacer(
                    modifier =
                        Modifier.height(8.dp)
                )

                Text(
                    selectedSport.description
                )
            }
        }
    }
}
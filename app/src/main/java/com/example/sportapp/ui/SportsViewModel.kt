package com.example.sportsapp.ui

import androidx.lifecycle.ViewModel
import com.example.sportsapp.data.SportsData
import com.example.sportsapp.model.Sport
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SportsViewModel : ViewModel() {

    private val _selectedSport =
        MutableStateFlow(SportsData.sports[0])

    val selectedSport =
        _selectedSport.asStateFlow()

    fun updateSport(
        sport: Sport
    ) {
        _selectedSport.value = sport
    }
}
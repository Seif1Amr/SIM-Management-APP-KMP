package org.example.project

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.example.project.data.SimRepository
import org.example.project.models.Offer
import org.example.project.models.SimInfo
import org.example.project.models.Usage

data class SimUiState(
    val simInfo: SimInfo? = null,
    val usage: Usage? = null,
    val offers: List<Offer> = emptyList()
)

class SimViewModel {
    private val repository = SimRepository()
    
    private val _uiState = MutableStateFlow(SimUiState())
    val uiState: StateFlow<SimUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        _uiState.value = SimUiState(
            simInfo = repository.getSimInfo(),
            usage = repository.getUsage(),
            offers = repository.getOffers()
        )
    }
}

package com.example.weatherapp.presentation.search


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class SearchPresenter @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel(), SearchContract.Presenter {

    private val _uiState =
        MutableStateFlow<SearchUiState>(SearchUiState.Idle)

    override val uiState: StateFlow<SearchUiState> =
        _uiState.asStateFlow()

    private var searchJob: Job? = null

    override fun searchCities(query: String) {

        searchJob?.cancel()

        if (query.isBlank()) {
            _uiState.value = SearchUiState.Idle
            return
        }

        searchJob = viewModelScope.launch {

            delay(400)

            _uiState.value = SearchUiState.Loading

            try {
                val cities = repository.searchCities(query.trim())

                _uiState.value = if (cities.isEmpty()) {
                    SearchUiState.Empty
                } else {
                    SearchUiState.Success(cities)
                }

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = SearchUiState.Error(
                    e.message ?: "Unable to search cities"
                )
            }
        }
    }
}

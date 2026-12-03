package ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import data.Amphibian
import data.AmphibianApi
import data.AmphibianRepository
import data.DefaultAmphibianRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AmphibiansUiState(
    val amphibians: List<Amphibian> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

class AmphibiansViewModel(
    private val repository: AmphibianRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AmphibiansUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getAmphibians()
    }

    fun getAmphibians() {
        viewModelScope.launch {
            _uiState.value = AmphibiansUiState(isLoading = true)
            try {
                val result = repository.getAmphibians()
                _uiState.value = AmphibiansUiState(
                    amphibians = result,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = AmphibiansUiState(
                    isLoading = false,
                    errorMessage = "Unable to load amphibians. Please try again."
                )
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {

                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(
                    modelClass: Class<T>
                ): T {
                    if (modelClass.isAssignableFrom(
                            AmphibiansViewModel::class.java
                        )
                    ) {
                        val repository = DefaultAmphibianRepository(
                            AmphibianApi.retrofitService
                        )
                        return AmphibiansViewModel(repository) as T
                    }
                    throw IllegalArgumentException(
                        "Unknown ViewModel class"
                    )
                }
            }
    }
}

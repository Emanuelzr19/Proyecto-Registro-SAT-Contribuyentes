package com.manez.elsat2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.manez.elsat2.cache.Contribuyente
import com.manez.elsat2.cache.repository.ContribuyenteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetailUiState(
    val contribuyente: Contribuyente? = null,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val deleteSuccess: Boolean = false
)

class ContribuyenteDetailViewModel(
    private val repository: ContribuyenteRepository
) : ViewModel() {

    private val _state = MutableStateFlow(DetailUiState())
    val state: StateFlow<DetailUiState> = _state.asStateFlow()

    fun load(id: Long) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            val c = repository.getContribuyenteById(id)
            _state.update { it.copy(contribuyente = c, isLoading = false) }
        }
    }

    fun delete(id: Long) {
        viewModelScope.launch {
            runCatching { repository.deleteContribuyente(id) }
                .onSuccess { _state.update { it.copy(deleteSuccess = true) } }
                .onFailure { e -> _state.update { it.copy(errorMessage = e.message) } }
        }
    }
}

package com.manez.elsat2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.manez.elsat2.cache.Contribuyente
import com.manez.elsat2.cache.repository.ContribuyenteRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ContribuyenteListUiState(
    val contribuyentes: List<Contribuyente> = emptyList(),
    val isLoading: Boolean = true,
    val searchQuery: String = "",
    val errorMessage: String? = null,
    val deleteSuccess: Boolean = false
)

@OptIn(ExperimentalCoroutinesApi::class)
class ContribuyenteListViewModel(
    private val repository: ContribuyenteRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _deleteSuccess = MutableStateFlow(false)
    private val _errorMessage = MutableStateFlow<String?>(null)

    val uiState: StateFlow<ContribuyenteListUiState> = combine(
        _searchQuery.flatMapLatest { query ->
            if (query.isBlank()) repository.getAllContribuyentes()
            else repository.searchContribuyentes(query)
        },
        _searchQuery,
        _deleteSuccess,
        _errorMessage
    ) { list, query, deleted, error ->
        ContribuyenteListUiState(
            contribuyentes = list,
            isLoading = false,
            searchQuery = query,
            errorMessage = error,
            deleteSuccess = deleted
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ContribuyenteListUiState()
    )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun deleteContribuyente(id: Long) {
        viewModelScope.launch {
            runCatching { repository.deleteContribuyente(id) }
                .onSuccess { _deleteSuccess.value = true }
                .onFailure { _errorMessage.value = "Error al eliminar: ${it.message}" }
        }
    }

    fun clearError() { _errorMessage.value = null }
    fun clearDeleteSuccess() { _deleteSuccess.value = false }
}

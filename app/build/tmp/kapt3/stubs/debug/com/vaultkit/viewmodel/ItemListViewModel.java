package com.vaultkit.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0016"}, d2 = {"Lcom/vaultkit/viewmodel/ItemListViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/vaultkit/data/repo/VaultRepository;", "(Lcom/vaultkit/data/repo/VaultRepository;)V", "filter", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/vaultkit/viewmodel/ItemFilter;", "query", "", "sort", "Lcom/vaultkit/viewmodel/ItemSort;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/vaultkit/viewmodel/ItemListState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "setFilter", "", "value", "setQuery", "setSort", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ItemListViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vaultkit.viewmodel.ItemFilter> filter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.vaultkit.viewmodel.ItemSort> sort = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> query = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.vaultkit.viewmodel.ItemListState> uiState = null;
    
    @javax.inject.Inject()
    public ItemListViewModel(@org.jetbrains.annotations.NotNull()
    com.vaultkit.data.repo.VaultRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.vaultkit.viewmodel.ItemListState> getUiState() {
        return null;
    }
    
    public final void setFilter(@org.jetbrains.annotations.NotNull()
    com.vaultkit.viewmodel.ItemFilter value) {
    }
    
    public final void setSort(@org.jetbrains.annotations.NotNull()
    com.vaultkit.viewmodel.ItemSort value) {
    }
    
    public final void setQuery(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
}
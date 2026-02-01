package com.example.alkewallet.viewmodel;

import androidx.lifecycle.ViewModel;

import com.example.alkewallet.domain.GastosDomain;
import com.example.alkewallet.repository.MainRepository;
import java.util.List;
public class MainViewModel extends ViewModel {
    private final MainRepository repository = new MainRepository();

    public List<GastosDomain> loadData() {
        return repository.loadItems();
    }
}
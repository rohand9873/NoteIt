package com.example.noteit;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.SearchView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.noteit.Activity.InsertNoteActivity;
import com.example.noteit.Adapter.NotesAdapter;
import com.example.noteit.ViewModel.NotesViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    FloatingActionButton newNotesBtn;
    NotesViewModel notesViewModel;
    RecyclerView notesRecycler;
    NotesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        notesViewModel = new ViewModelProvider(this).get(NotesViewModel.class);

        newNotesBtn = findViewById(R.id.newNotesBtn);

        notesRecycler = findViewById(R.id.notesRecycler);

        newNotesBtn.setOnClickListener(view -> startActivity(
                new Intent(MainActivity.this, InsertNoteActivity.class)));



        notesViewModel.getAllNotes.observe(this,notes -> {
            notesRecycler.setLayoutManager(new StaggeredGridLayoutManager(2,StaggeredGridLayoutManager.VERTICAL));
            adapter = new NotesAdapter(MainActivity.this ,notes);
            notesRecycler.setAdapter(adapter);

        });

    }

    @Override
    public boolean onCreateOptionsMenu(@NonNull Menu menu) {

        getMenuInflater().inflate(R.menu.search_notes,menu);
        MenuItem menuItem = menu.findItem(R.id.app_bar_search);
        SearchView searchView =(SearchView)menuItem.getActionView();
        searchView.setQueryHint("Search Notes...");
        searchView.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {

            }
        });
        return super.onCreateOptionsMenu(menu);
    }
}
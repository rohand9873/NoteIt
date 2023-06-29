package com.example.noteit.Activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;

import com.example.noteit.ModelClass.Notes;
import com.example.noteit.R;
import com.example.noteit.ViewModel.NotesViewModel;
import com.example.noteit.databinding.ActivityInsertNoteBinding;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class InsertNoteActivity extends AppCompatActivity {

    ActivityInsertNoteBinding binding;
    String title;
    String subtitle;
    String notes;
    NotesViewModel notesViewModel;
    String priority = "1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityInsertNoteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

       notesViewModel = new ViewModelProvider(this).get(NotesViewModel.class);

       binding.greenPriority.setOnClickListener(view ->{
            binding.greenPriority.setImageResource(R.drawable.baseline_done_24);
            binding.yellowPriority.setImageResource(0);
            binding.redPriority.setImageResource(0);
            priority="1";
        } );
        binding.yellowPriority.setOnClickListener(view ->{
            binding.greenPriority.setImageResource(0);
            binding.yellowPriority.setImageResource(R.drawable.baseline_done_24);
            binding.redPriority.setImageResource(0);
            priority = "2";
        } );
        binding.redPriority.setOnClickListener(view ->{
            binding.greenPriority.setImageResource(0);
            binding.yellowPriority.setImageResource(0);
            binding.redPriority.setImageResource(R.drawable.baseline_done_24);
            priority = "3";
        } );


        binding.doneNotesBtn.setOnClickListener(view -> {

            title = binding.notesTitle.getText().toString();
            subtitle = binding.notesSubTitle.getText().toString();
            notes = binding.notesData.getText().toString();

            CreateNotes(title, subtitle, notes);

        });
    }

        private void CreateNotes(String title,String subtitle,String notes){

          //  Date date = new Date();
           // CharSequence sequence = DateFormat.getDateInstance().format(("MMMM d,YYYY"));
            //date.getTime();
            Date date = new Date();
            CharSequence sequence = DateFormat.getDateInstance().format(date);


        Notes notes1 = new Notes();
        notes1.notesTitle = title;
        notes1.notesSubTitle = subtitle;
        notes1.notes = notes;
        notes1.notesPriority=priority;
        notes1.notesDate = sequence.toString();
        notesViewModel.insertNote(notes1);

            Toast.makeText(this,"Notes Created Successfully",Toast.LENGTH_SHORT).show();

            finish();

        }
    }

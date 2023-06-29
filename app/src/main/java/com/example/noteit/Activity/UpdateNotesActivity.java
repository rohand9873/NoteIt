package com.example.noteit.Activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.noteit.ModelClass.Notes;
import com.example.noteit.R;
import com.example.noteit.ViewModel.NotesViewModel;
import com.example.noteit.databinding.ActivityUpdateNotesBinding;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.text.DateFormat;
import java.util.Date;

public class UpdateNotesActivity extends AppCompatActivity {

    ActivityUpdateNotesBinding binding;
    String priority = "1";
    String stitle,ssubtile,snotes,spriority;
    int sid;


    NotesViewModel notesViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding  = ActivityUpdateNotesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sid = getIntent().getIntExtra("id",0);
        stitle = getIntent().getStringExtra("title");
        ssubtile = getIntent().getStringExtra("subtitle");
        spriority = getIntent().getStringExtra("priority");
        snotes = getIntent().getStringExtra("note");

        binding.upTitle.setText(stitle);
        binding.upSubTitle.setText(ssubtile);
        binding.upNotes.setText(snotes);

        switch (spriority) {
            case "1":
                binding.greenPriority.setImageResource(R.drawable.baseline_done_24);
                break;
            case "2":
                binding.yellowPriority.setImageResource(R.drawable.baseline_done_24);
                break;
            case "3":
                binding.redPriority.setImageResource(R.drawable.baseline_done_24);
                break;
        }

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

        binding.updateNotesBtn.setOnClickListener(v ->{
        String title = binding.upTitle.getText().toString();
        String subtitle = binding.upSubTitle.getText().toString();
        String notes = binding.upNotes.getText().toString();

            UpdateNotes(title, subtitle, notes);

        });
    }

    private void UpdateNotes(String title, String subtitle, String notes) {

        Date date = new Date();
        CharSequence sequence = DateFormat.getDateInstance().format(date);

        Notes updateNotes = new Notes();

        updateNotes.id=sid;
        updateNotes.notesTitle = title;
        updateNotes.notesSubTitle = subtitle;
        updateNotes.notes = notes;
        updateNotes.notesPriority=priority;
        updateNotes.notesDate = sequence.toString();

        notesViewModel.updateNote(updateNotes);


        Toast.makeText(this,"Notes Updated Successfully",Toast.LENGTH_SHORT).show();

        finish();
    }

    @Override
    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        getMenuInflater().inflate(R.menu.delete_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId() == R.id.ic_delete){
            BottomSheetDialog sheetDialog = new BottomSheetDialog(UpdateNotesActivity.this);

            View view = LayoutInflater.from(UpdateNotesActivity.this).inflate(R.layout.delete_bottom_sheet,(LinearLayout)findViewById(R.id.bottomSheet));

            sheetDialog.setContentView(view);

            TextView yes,no;
            yes = view.findViewById(R.id.delete_yes);
            no = view.findViewById(R.id.delete_no);

            yes.setOnClickListener(view1 -> {

                notesViewModel.deleteNote(sid);
                Toast.makeText(this,"Note deleted Successfully",Toast.LENGTH_SHORT).show();
                finish();

            });

            no.setOnClickListener(view1 -> sheetDialog.dismiss());


            sheetDialog.show();
        }
        return true;
    }
}
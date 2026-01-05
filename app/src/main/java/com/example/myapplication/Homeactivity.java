package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Homeactivity extends AppCompatActivity {

    TextView tvWelcome;
    Button btnLogout, btnAddNote;
    RecyclerView recyclerView;

    DBHelper dbHelper;
    NoteAdaptor adapter;  // Make sure your adapter class is named NoteAdapter

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homeactivity);

        // Initialize views
        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);
        btnAddNote = findViewById(R.id.btnAddNote);
        recyclerView = findViewById(R.id.recyclerView);

        tvWelcome.setText("Welcome to Study Notes App");

        // RecyclerView setup
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Database
        dbHelper = new DBHelper(this);

        // Load notes
        loadNotes();

        // Add Note button
        btnAddNote.setOnClickListener(v ->
                startActivity(new Intent(this, AddNoteActivity.class)));

        // Logout button
        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(Homeactivity.this, Loginactivity.class));
            finish();
        });
    }

    private void loadNotes() {
        ArrayList<Note> notes = dbHelper.getAllNotes();
        adapter = new NoteAdaptor(this, notes);  // Adapter constructor: context + list
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes(); // Refresh notes after adding new note
    }
}


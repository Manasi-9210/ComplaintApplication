package com.example.quickfixhub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UpdateActivity extends AppCompatActivity {

    EditText updatetitle,updatedescription;
    Button updatebutton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);
        updatebutton=findViewById(R.id.updatebutton);
        updatedescription=findViewById(R.id.updateDescription);
        updatetitle=findViewById(R.id.Updatetitle);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);

        String title=getIntent().getStringExtra("title");
        String desc=getIntent().getStringExtra("Description");
        int id=getIntent().getIntExtra("id",0);
        updatetitle.setText(title);
        updatedescription.setText(desc);

        String sId=String.valueOf(id);
        updatebutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                NotesHelper notesHelper=new NotesHelper(UpdateActivity.this);
                notesHelper.updatedata(updatetitle.getText().toString(),updatedescription.getText().toString(),sId);
                Toast.makeText(UpdateActivity.this, "The Data is Successfully Added...!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(UpdateActivity.this,CompaintActivity.class));

            }
        });
    }
}
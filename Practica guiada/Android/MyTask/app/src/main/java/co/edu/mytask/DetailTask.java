package co.edu.mytask;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class DetailTask extends AppCompatActivity {
    private EditText etTaskDetail;
    private Button btnUpdateTask;
    private Button btnRemoveTask;
    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initObjects();
        receiverData();
        this.btnRemoveTask.setOnClickListener(this::removeTask);
        this.btnUpdateTask.setOnClickListener(this::updateTask);
        ;
    }

    private void updateTask(View view) {
        String cambioTarea = etTaskDetail.getText().toString();
        MainActivity.listTasks.set(position, cambioTarea);
        finish();
    }

    private void removeTask(View view){
        MainActivity.listTasks.remove(position);
        finish();
    }

    private void receiverData(){
        String tarea = getIntent().getStringExtra("tarea");
        int position = getIntent().getIntExtra("position", 0);
        etTaskDetail.setText(tarea);
        Toast.makeText(this, "Index: "+position, Toast.LENGTH_SHORT).show();
    }
    private void initObjects(){
        this.etTaskDetail = findViewById(R.id.etDetailTask);
        this.btnUpdateTask = findViewById(R.id.btnUpdateTask);
        this.btnRemoveTask = findViewById(R.id.btnRemoveTask);
    }
}
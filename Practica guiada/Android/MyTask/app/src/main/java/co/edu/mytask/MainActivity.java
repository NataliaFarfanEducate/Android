package co.edu.mytask;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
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


public class MainActivity extends AppCompatActivity {

    private EditText etTask;
    private Button btnNewTask;
    private ListView lvTasks;
    public static ArrayList<String> listTasks;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initObjects();
        this.btnNewTask.setOnClickListener(this::addNewTask);
        this.lvTasks.setOnItemClickListener(this::onTaskItem);
    }

    private void onTaskItem(AdapterView<?> adapterView, View view, int position, long id) {
        String element = listTasks.get(position);
        Intent intent = new Intent(this, DetailTask.class);
        intent.putExtra("tarea",element);
        intent.putExtra("position",position);
        startActivity(intent);
    }

    private void addNewTask(View view) {
        String task = etTask.getText().toString();
        if(!task.isEmpty()){
            this.listTasks.add(task);
            this.adapter.notifyDataSetChanged();
            this.etTask.setText("");
        }else{
            Toast.makeText(this, "Debe ingresar una tarea", Toast.LENGTH_LONG).show();
        }
    }
    public ArrayList<String> getListTasks() {
        return listTasks;
    }
    public void setListTasks(ArrayList<String> listTasks) {
        this.listTasks = listTasks;
    }


    private void initObjects(){
        this.etTask = findViewById(R.id.etTask);
        this.btnNewTask = findViewById(R.id.btnAddTask);
        this.lvTasks = findViewById(R.id.lvTasks);
        listTasks =new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listTasks);
        lvTasks.setAdapter(adapter);
    }
    @Override
    protected void onResume(){
        super.onResume();
        adapter.notifyDataSetChanged();
    }
}
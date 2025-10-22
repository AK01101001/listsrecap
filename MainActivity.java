package com.example.listrecap;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.listrecap.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {


    ActivityMainBinding binding;
    ArrayList<Integer> liczby;
    ArrayAdapter<Integer> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        liczby= new ArrayList<>();

        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            liczby.add(random.nextInt(101));

        }
        adapter = new ArrayAdapter<Integer>(this, android.R.layout.simple_list_item_1,liczby);
        binding.list.setAdapter(adapter);
        binding.list.setOnItemClickListener((adapterView, view1, i, l) -> elementClicked((TextView)view1,i));
        binding.list.setOnItemLongClickListener((adapterView, view1, i, l) -> elementPressed(i));
        binding.dodaj.setOnClickListener(view1 -> dodaj());
    }

    private boolean elementPressed(int i) {
        liczby.remove(i);
        adapter.notifyDataSetChanged();
        return false;
    }

    private void dodaj()
    {
        if (binding.input.getText().toString().equals("")){return;}
        int number = Integer.parseInt(binding.input.getText().toString());
        liczby.add(number);
        adapter.notifyDataSetChanged();
    }

    private void elementClicked(TextView view, int i) {
        if (view.getPaintFlags()== Paint.STRIKE_THRU_TEXT_FLAG)
        {
            view.setPaintFlags(Paint.ANTI_ALIAS_FLAG);
        }
        else
        {
            view.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
        }
    }
}
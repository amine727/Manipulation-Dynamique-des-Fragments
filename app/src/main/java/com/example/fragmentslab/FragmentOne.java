package com.example.fragmentslab;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

public class FragmentOne extends Fragment {

    TextView tv;
    Button btn;

    public FragmentOne() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_one, container, false);

        tv = view.findViewById(R.id.textView);
        btn = view.findViewById(R.id.btnHello);

        btn.setOnClickListener(v ->
                tv.setText("Bonjour depuis Fragment 1 !")
        );

        return view;
    }
}
package com.example.lab5;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FirstFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FirstFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public FirstFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment FirstFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static FirstFragment newInstance(String param1, String param2) {
        FirstFragment fragment = new FirstFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_first, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        EditText fio = view.findViewById(R.id.inputFioFirst);
        fio.setOnFocusChangeListener((v, hasFocus) -> {
            String thisText = fio.getText().toString();

            if (hasFocus) {
                if (thisText.equals("Введите ФИО")) {
                    fio.setText("");
                    fio.setTextColor(Color.BLACK);
                }
            }
            else {
                if (thisText.isEmpty()) {
                    fio.setText("Введите ФИО");
                    fio.setTextColor(Color.GRAY);
                }
            }
        });

        EditText email = view.findViewById(R.id.inputEmailFirst);
        email.setOnFocusChangeListener((v, hasFocus) -> {
            String thisText = email.getText().toString();

            if (hasFocus) {
                if (thisText.equals("Введите Email")) {
                    email.setText("");
                    email.setTextColor(Color.BLACK);
                }
            }
            else {
                if (thisText.isEmpty()) {
                    email.setText("Введите Email");
                    email.setTextColor(Color.GRAY);
                }
            }
        });

        final Dialog dialogSend = new Dialog(requireContext());
        dialogSend.setCancelable(false);
        dialogSend.setContentView(R.layout.dialog_email);
        ImageButton closeBtn = dialogSend.findViewById(R.id.imageButton);
        closeBtn.setOnClickListener(v -> dialogSend.cancel());

        Button button = view.findViewById(R.id.button);
        button.setOnClickListener(v -> {
            if (!fio.getText().toString().equals("Введите ФИО") && !email.getText().toString().equals("Введите Email")) {
                dialogSend.show();
            }
            else {
                Toast toast = Toast.makeText(requireContext(), "Данные не заполнены", Toast.LENGTH_LONG);
                toast.show();
            }
        });
    }
}
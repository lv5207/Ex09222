package com.example.ex09222;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
TextView tvType, tvEquipment;
Button btnType, btnEquipment, btnPersonalMsg, btnReset;
LinearLayout llMain;
final int[] colors = {Color.rgb(231, 91, 12), Color.rgb(250, 100, 252), Color.rgb(85, 172, 61), Color.rgb(56, 0, 78)};
final String[] types = {"Movie", "Restaurant", "Show", "Night Trip"};
final String[] extras = {"Portable Camera", "Snacks", "Drinks", "Sleeping Bag"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvType = findViewById(R.id.tvType);
        tvEquipment = findViewById(R.id.tvEquipment);
        btnType = findViewById(R.id.btnType);
        btnEquipment = findViewById(R.id.btnEquipment);
        btnPersonalMsg = findViewById(R.id.btnPersonalMsg);
        btnReset = findViewById(R.id.btnReset);
        llMain = findViewById(R.id.llMain);
    }

    public void setType(View view) {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Select Type:");
        adb.setItems(types, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                tvType.setText("Type: " + types[i]);
                llMain.setBackgroundColor(colors[i]);
            }
        });
        AlertDialog ad = adb.create();
        ad.show();
    }

    public void setExtras(View view) {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setCancelable(false);
        adb.setTitle("Select Extras:");
        boolean[] extrasFlags = {false, false, false, false};
        adb.setMultiChoiceItems(extras, null, new DialogInterface.OnMultiChoiceClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i, boolean b) {
                extrasFlags[i] = b;
            }
        });
        adb.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                tvEquipment.setText("");
                for(int j = 0; j < extras.length; j++)
                {
                    String curr = tvEquipment.getText().toString();
                    String upd = curr + (curr.isEmpty() ? "Extras: " : ", ") + extras[j];
                    if(extrasFlags[j]) tvEquipment.setText(upd);
                }
            }
        });
        adb.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        AlertDialog ad = adb.create();
        ad.show();
    }

    public void showPersonalMsg(View view) {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Personal Message");
        final EditText et = new EditText(this);
        et.setInputType(InputType.TYPE_TEXT_VARIATION_PERSON_NAME);
        et.setHint("Type text here");
        adb.setView(et);
        adb.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                String name = et.getText().toString();
                Toast.makeText(MainActivity.this, "Enjoy your night out, " + name + "!", Toast.LENGTH_LONG).show();
            }
        });
        AlertDialog ad = adb.create();
        ad.show();
    }
}
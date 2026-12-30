package com.example.ex09222;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;

/**
 * Activity for allowing a user to plan a night out.
 *
 * @author Lavi Vainer
 * @since 30/12/2026
 * @version 1.0
 */
public class MainActivity extends AppCompatActivity {
    private TextView tvType, tvEquipment;
    private LinearLayout llMain;
    private final int[] colors = {Color.rgb(231, 91, 12), Color.rgb(250, 100, 252), Color.rgb(85, 172, 61), Color.rgb(56, 0, 78)};
    private final String[] types = {"Movie", "Restaurant", "Show", "Night Trip"};
    private final String[] extras = {"Portable Camera", "Snacks", "Drinks", "Sleeping Bag"};
    private final boolean[] extrasFlags = {false, false, false, false};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvType = findViewById(R.id.tvType);
        tvEquipment = findViewById(R.id.tvEquipment);
        llMain = findViewById(R.id.llMain);
    }

    /**
     * Displays the main.xml file options menu in the res/menu folder.
     * @param menu  The menu to display in.
     * @return      True if the process of initializing the menu with the options in the aforementioned file was successful, false otherwise
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        getMenuInflater().inflate(R.menu.main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    /**
     * Creates an intent if the user wants to go to CreditsActivity.
     * @param item  The MenuItem selected in the options menu.
     * @return      True if the MenuItem was handled, false otherwise
     */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item)
    {
        int id = item.getItemId();

        if(id == R.id.miCredits)
        {
            Intent si = new Intent(this, CreditsActivity.class);
            startActivity(si);
        }

        return super.onOptionsItemSelected(item);
    }

    /**
     * Creates and shows the user an alert dialog that allows them to set a type for their night out.
     * @param view  The view that triggered the method
     */
    public void setType(View view) {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setCancelable(false);
        adb.setTitle("Select Type:");

        adb.setItems(types, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                tvType.setText("Type: " + types[i]);
                llMain.setBackgroundColor(colors[i]);
            }
        });

        adb.setNeutralButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });

        AlertDialog ad = adb.create();
        ad.show();
    }

    /**
     * Creates and shows the user an alert dialog that allows them to choose extras for their night out.
     * @param view  The view that triggered the method
     */
    public void setExtras(View view) {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setCancelable(false);
        adb.setTitle("Select Extras:");

        // Initially, I set the second parameter to null, as shown in the presentation
        // After I noticed the array flags kept getting mixed up, I looked up each parameter and found out about the second one, which is meant to show the current choices
        adb.setMultiChoiceItems(extras, extrasFlags, new DialogInterface.OnMultiChoiceClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i, boolean b) {
                extrasFlags[i] = b;
            }
        });

        adb.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                String update = "Extras: ";
                for(int j = 0; j < extras.length; j++)
                {
                    if(extrasFlags[j]) update += extras[j] + ", ";
                }

                // Trailing comma removal
                update = update.stripTrailing();
                if(update.charAt(update.length() - 1) == ',')
                    update = update.substring(0, update.length() - 1);

                tvEquipment.setText(update);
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

    /**
     * Creates and shows the user an alert dialog that allows them to generate a personalized message with their name.
     * @param view  The view that triggered the method
     */
    public void showPersonalMsg(View view) {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setCancelable(false);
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

        adb.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });

        AlertDialog ad = adb.create();
        ad.show();
    }

    /**
     * Creates and shows the user an alert dialog that allows them to reset their night out plan.
     * @param view  The view that triggered the method
     */
    public void reset(View view) {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setCancelable(false);
        adb.setTitle("Reset plan");
        adb.setMessage("Are you sure you'd like to reset your choices?");

        adb.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                llMain.setBackgroundColor(Color.rgb(255, 255, 255));
                tvEquipment.setText("Extras: "); tvType.setText("Type: ");
                Arrays.fill(extrasFlags, false);
                Toast.makeText(MainActivity.this, "Reset successful", Toast.LENGTH_LONG).show();
            }
        });
        
        adb.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        AlertDialog ad = adb.create();
        ad.show();
    }
}
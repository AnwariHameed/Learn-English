package app.my.learnenglish;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.Switch;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import app.my.learnenglish.R;

public class MainActivity extends AppCompatActivity {
    private ViewPager mpage;
    FloatingActionButton btn;
    DrawerLayout draw;

    ListView lv;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        if (AppCompatDelegate.getDefaultNightMode()==AppCompatDelegate.MODE_NIGHT_YES){
            setTheme(R.style.Theme_Dark);
        }else {

            setTheme(R.style.Base_Theme_LearnEnglish);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

       

         lv=findViewById(R.id.lv);
         lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
             @Override
             public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                 if(i==5){
                     Intent in=new Intent(MainActivity.this, GrammerAcitivty.class);
                     startActivity(in);

                 } else if (i==0) {
                     Intent in=new Intent(MainActivity.this, gerunddata.class);
                     startActivity(in);

                 } else if (i==1) {
                     Intent in=new Intent(MainActivity.this, noncount.class);
                     startActivity(in);


                 } else if (i==2) {
                     Intent in=new Intent(MainActivity.this, either.class);
                     startActivity(in);

                 } else if (i==4) {
                     Intent in=new Intent(MainActivity.this, agreement.class);
                     startActivity(in);


                 } else if (i==3) {
                     Intent in=new Intent(MainActivity.this, article.class);
                     startActivity(in);


                 }
             }
         });


        typecust();
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (draw.isDrawerOpen(Gravity.LEFT)) {
                    draw.closeDrawer(Gravity.LEFT);
                } else {
                    draw.openDrawer(Gravity.LEFT);
                }
            }
        });
        String[] mheadings = getResources().getStringArray(R.array.headings);
        String[] mdescribitions = getResources().getStringArray(R.array.descriptions);
        CustomeSlider customeSlider = new CustomeSlider(this, mheadings, mdescribitions);
        mpage.setAdapter(customeSlider);



    }

    private void restart() {
        Intent intent=new Intent(getApplicationContext(), MainActivity.class);
        startActivity(intent);
        finish();
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
         super.onCreateOptionsMenu(menu);
         getMenuInflater().inflate(R.menu.menu_bar,menu);
         return true;
    }





    private void typecust() {


        mpage = findViewById(R.id.pager);
        btn = findViewById(R.id.btn);
        draw = findViewById(R.id.draw);


    }

}


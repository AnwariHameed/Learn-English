package app.my.learnenglish;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import app.my.learnenglish.R;

public class CustomeSlider extends PagerAdapter {
    Context context;
    String[]headings;
    String[]descriptions;
    int images[]={R.drawable.one, R.drawable.relative, R.drawable.either, R.drawable.idiom, R.drawable.agreement, R.drawable.test, };

    public CustomeSlider(Context context, String[]headings, String[]descriptions){
        this.context=context;
        this.headings=headings;
        this.descriptions=descriptions;

    }
    @Override
    public int getCount() {
        return headings.length;
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view==(RelativeLayout)object;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        LayoutInflater inflater= (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
       View view= inflater.inflate(R.layout.slider_page,container,false);
        ImageView imag=view.findViewById(R.id.image);
        TextView heading=view.findViewById(R.id.heading);
        TextView description=view.findViewById(R.id.description);
        imag.setImageResource(images[position]);
        heading.setText(headings[position]);
        description.setText(descriptions[position]);
        imag.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sliderpromotdialog(position);
            }
        });
        container.addView(view);
        return view;
    }

    private void sliderpromotdialog(int position) {
        AlertDialog.Builder builder=new AlertDialog.Builder(context);
        int array_title[]={R.array.gerund_title, R.array.Count_title, R.array.either_title,R.array.article_title,R.array.subject_title,R.array.quiz_title};
        builder.setItems(array_title[position], new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

               if(position==0){
                   Intent intent=new Intent(CustomeSlider.this.context, gerunddata.class);
                   Toast.makeText(context, "Position : "+i , Toast.LENGTH_SHORT).show();
                   context.startActivity(intent);
               } else if (position==1) {
                 Intent intent=new Intent(CustomeSlider.this.context, noncount.class) ;
                   Toast.makeText(context, "Position : 1" , Toast.LENGTH_SHORT).show();
                 context.startActivity(intent);
               } else if (position==2) {
                   Intent intent=new Intent(CustomeSlider.this.context, either.class) ;
                   Toast.makeText(context, "Position : 2" , Toast.LENGTH_SHORT).show();
                   context.startActivity(intent);


               }else if(position==3){
                   Intent intent=new Intent(CustomeSlider.this.context, article.class) ;
                   Toast.makeText(context, "Position : 3" , Toast.LENGTH_SHORT).show();
                   context.startActivity(intent);

               } else if (position==4) {
                   Intent intent=new Intent(CustomeSlider.this.context, agreement.class) ;
                   Toast.makeText(context, "Position : 4" , Toast.LENGTH_SHORT).show();
                   context.startActivity(intent);


               } else if (position==5) {
                   Intent intent=new Intent(CustomeSlider.this.context, GrammerAcitivty.class);
                   Toast.makeText(context, "Position : 5" , Toast.LENGTH_SHORT).show();
                   context.startActivity(intent);


               }
            }
        });
        builder.show();
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((RelativeLayout)object);
    }
}

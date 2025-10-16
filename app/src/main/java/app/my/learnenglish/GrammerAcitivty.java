package app.my.learnenglish;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import app.my.learnenglish.R;

import java.util.ArrayList;

public class GrammerAcitivty extends AppCompatActivity {
    private ArrayList<Questionbar> questionbundle;
    private TextView number;
    private TextView question;
    private RadioGroup group;
    private RadioButton option_a;
    private RadioButton option_b;
    private RadioButton option_c;
    private RadioButton option_d;
    private Button submit;
    private int current_question = 0;
    private int test_points_counters=0;

    private TextView test_points_tv;

    private TextView report_total_question, report_correct_question, report_question_wrong, report_total_points;
     private  int setlevelforquestiontag;









    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grammer_acitivty);

        typecust();
        setlevelforquestion();
        setquestionelementonview(current_question);
       submit.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               if (group.getCheckedRadioButtonId()==-1){
                   Toast.makeText(GrammerAcitivty.this, "Please choose one option", Toast.LENGTH_SHORT).show();


               }else{

                   if (select_right_answer()){


                       Toast.makeText(GrammerAcitivty.this, "Right", Toast.LENGTH_SHORT).show();
                         test_points_counters++;






                       gonext();
                   }else {


                       Toast.makeText(GrammerAcitivty.this, "Wrong", Toast.LENGTH_SHORT).show();
                       gonext();
                   }
               }

           }
       });







    }

    private void gonext() {
        current_question++;
        if (current_question<questionbundle.size()){
            setquestionelementonview(current_question);

        }else{
            Toast.makeText(this, "The Test has been finished", Toast.LENGTH_SHORT).show();
            submit.setEnabled(false);
            resultshow(setlevelforquestiontag);


        }


    }

    private void resultshow(int setlevelforquestiontag) {
        LayoutInflater inflater=(LayoutInflater) this.getSystemService(LAYOUT_INFLATER_SERVICE);
        View view=inflater.inflate(R.layout.testresult,null, false);
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setTitle("Test Report");
        builder.setView(view);

        report_total_question=view.findViewById(R.id.total_question);
        report_correct_question=view.findViewById(R.id.question_correct);
        report_question_wrong=view.findViewById(R.id.question_wrong);
        report_total_points=view.findViewById(R.id.total_points);

        report_total_question.setText(Integer.toString(questionbundle.size()));
        report_correct_question.setText(Integer.toString(test_points_counters));
        report_question_wrong.setText(Integer.toString(questionbundle.size()-test_points_counters));
        report_total_points.setText(Integer.toString(test_points_counters));

        Dialog dialog=builder.create();
        dialog.show();
    }


    private boolean select_right_answer() {
        String answer="";
        RadioButton selected_answer=findViewById(group.getCheckedRadioButtonId());
        if (selected_answer==option_a){
            answer="a";
        } else if (selected_answer==option_b) {
            answer="b";
            
        } else if (selected_answer==option_c) {
            answer="c";

        } else if (selected_answer==option_d) {
            answer="d";

        }
        return questionbundle.get(current_question).is_answer_correct(answer);
    }

    private void setquestionelementonview(int current_question) {

        question.setText(questionbundle.get(current_question).getText());
        number.setText(Integer.toString(current_question+1) +" : ");
        option_a.setText(questionbundle.get(current_question).getOption_a());
        option_b.setText(questionbundle.get(current_question).getOption_b());
        option_c.setText(questionbundle.get(current_question).getOption_c());
        option_d.setText(questionbundle.get(current_question).getOption_d());
        group.clearCheck();
        test_points_tv.setText("  Test Points   "+" "+Integer.toString(test_points_counters));






    }

    private void setlevelforquestion() {
         setlevelforquestiontag=getIntent().getIntExtra("child id", 0);
        switch (setlevelforquestiontag){
            case 0:
                questionbundle.add(new Questionbar("There is__________ information to learn.",
                        "many", "much", "to many", "too much", "d"));
                questionbundle.add(new Questionbar("Would you like___________ coffee than this?",
                        "little", "a little", "less", "few", "d"));
                questionbundle.add(new Questionbar("I do not want______________ water.",
                        "those", "these", "that", "this", "d"));
                questionbundle.add(new Questionbar("Last night, there was ___________ birth singing outside my house. ",
                        "an", "a ", "nothing", "the", "b"));
                questionbundle.add(new Questionbar("_____________ declaration of independence was drawn up in 1776.",
                        "A", "An", "The", "None", "c"));
                questionbundle.add(new Questionbar("Florida state univeristy is smaller than_________________ university of Florida.",
                        "the", "in", "at", "in the", "a"));
                questionbundle.add(new Questionbar("The picture of the soliders______________________ back many memories.",
                        "has", "brings", "bring", "brought", "b"));
                questionbundle.add(new Questionbar("The effects of ciggarette smoking________________ been proven to be exteremly harmful.",
                        "has", "were", "have", "was", "c"));
                questionbundle.add(new Questionbar("Advertisments on television______________________ becoming more competative than ever before. ",
                        "has been more", "were", "is", "are", "d"));
                questionbundle.add(new Questionbar("If the duities of these officers________________________reduced, there will not be enough time to finish the project. ",
                        "isn't", "weren't", "aren't", "haven't", "c"));
                questionbundle.add(new Questionbar("Neither Ali_________________ Ahmad is going to the party tonight.",
                        "not", "and", "nor", "either", "c"));
                questionbundle.add(new Questionbar("Either the director____________________ the secertary wants to leave early. ",
                        "or", "nor", "and", "none", "a"));
                questionbundle.add(new Questionbar("Because Tom did so poorly on the exam, he wishes that he___________ harder last night. ",
                        "studies", "has been studied", "has studied", "had studied", "d"));
                questionbundle.add(new Questionbar("Instead of_________________, John went to London with some of his friends.",
                        "studies", "studying", "studied", "None", "b"));
                questionbundle.add(new Questionbar("Hameed Anwari is a young Afghan programmer, who want____________ something whose fame would never die.",
                        "doing", "None", "to do", "to does", "c"));
                questionbundle.add(new Questionbar("Jinai instead on___________________ able to do all the things.",
                        "not", "being", "the", "Option B", "d"));
                questionbundle.add(new Questionbar("My childhood dream was_________________ an airplane.",
                        "flying", "traveling", "to fly", "option A", "c"));
                questionbundle.add(new Questionbar("I hate___________ water in plastic bottles.",
                        "drinking", "to drink", "drunk", "eating", "b"));
                questionbundle.add(new Questionbar("She is not old enough_________________.",
                        "for marrying", "to get marry", "to marry", "in order to get marry", "c"));
                questionbundle.add(new Questionbar("Are you writing a letter?",
                        "Does a letter being written by you?", "Is a letter being written by you?", "Do a letter write by you?", "Option B", "d"));
                questionbundle.add(new Questionbar("There are only___________ few seats left for tonight music party.",
                        "an", "the", "a", "some", "c"));
                questionbundle.add(new Questionbar("Queen Elizabeth is_________________ monrach of Great Britain.",
                        "a", "an", "the", "Option A", "c"));
                questionbundle.add(new Questionbar("She has ___________________ time to finish the project. ",
                        "many", "much", "little", "Option B", "d"));
                break;

        }


    }

    private void typecust() {
        questionbundle=new ArrayList<Questionbar>();
        number=findViewById(R.id.number);
        question=findViewById(R.id.question);
        option_a=findViewById(R.id.option_a);
        option_b=findViewById(R.id.option_b);
        option_c=findViewById(R.id.option_c);
        option_d=findViewById(R.id.option_d);
        test_points_tv=findViewById(R.id.test_points_textview);


        group=findViewById(R.id.group);


        submit=findViewById(R.id.submit);
    }



    }




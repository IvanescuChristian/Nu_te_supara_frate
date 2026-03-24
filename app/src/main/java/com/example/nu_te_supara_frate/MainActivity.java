package com.example.nu_te_supara_frate;

import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.sax.StartElementListener;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.ContentView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {
    protected final int delay = 33;
    protected int focus = 0;
    RelativeLayout start_button,gamescreen,start_menu,sigiliu,block,dice,pawn_greenprep,pawn_blueprep,pawn_yellowprep,pawn_redprep;
    RelativeLayout[] blocks = new RelativeLayout[57];//nu te supara frate are 56
    RelativeLayout[] pawn_green = new RelativeLayout[5];
    RelativeLayout[] pawn_red = new RelativeLayout[5];
    RelativeLayout[] pawn_yellow = new RelativeLayout[5];
    RelativeLayout[] pawn_blue= new RelativeLayout[5];
    TextView text1,text2,text3,text4;
    TextView[] textViews = new TextView[17];
    ConstraintLayout mainlayout;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        final Handler handler = new Handler();
        //cat.layout=findViewById(R.id.cat); //cat va fi o pisica(ii fac si o casuta de dialog in dr sus) care iti prezinta intructiunile.
        this.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        //generate_map(map);
        setDefaultValues();
        handler.postDelayed(new Runnable() {
            public void run() {
                handler.postDelayed(this, delay);
                if(focus == 0) {
                    //start_menu
                    start_button.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View v, MotionEvent event) {
                            if(event.getAction()==MotionEvent.ACTION_DOWN) {
                                startGame();
                                focus = 1;
                            }
                            return true;
                        }
                    });
                }
                if(focus == 1){
                    //ingame
                    /*dice.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View v, MotionEvent event) {
                            if(event.getAction()==MotionEvent.ACTION_MOVE) {
                                dice.setX(event.getX());
                            }
                            return true;
                        }
                    });*/
                }
                if(focus == 2){

                }
                //handler.removeCallbacks(this);
            }
        }, delay);

    }
    public void setDefaultValues(){
        mainlayout = (ConstraintLayout) findViewById(R.id.main);
        start_button = findViewById(R.id.startbutton);
        start_menu = findViewById(R.id.start_menu);
        gamescreen = findViewById(R.id.gamescreen);
        sigiliu= findViewById(R.id.sigiliu);
        block=findViewById(R.id.box);
        dice = findViewById(R.id.dice);
        for(int i = 1;i<=56;++i){
            blocks[i] = new RelativeLayout(getApplicationContext());
            mainlayout.addView(blocks[i]);
        }
        for(int i=0;i<=4;++i){
            pawn_green[i] = new RelativeLayout(getApplicationContext());
            mainlayout.addView(pawn_green[i]);
            pawn_red[i] = new RelativeLayout(getApplicationContext());
            mainlayout.addView(pawn_red[i]);
            pawn_yellow[i] = new RelativeLayout(getApplicationContext());
            mainlayout.addView(pawn_yellow[i]);
            pawn_blue[i] = new RelativeLayout(getApplicationContext());
            mainlayout.addView(pawn_blue[i]);
        }
        text1 = findViewById(R.id.text1);
        text1.setBackgroundColor(Color.GREEN);
        text1.setTextColor(Color.BLACK);
        text2 = findViewById(R.id.text2);
        text2.setBackgroundColor(Color.YELLOW);
        text2.setTextColor(Color.BLACK);
        text3 = findViewById(R.id.text3);
        text3.setBackgroundColor(Color.RED);
        text3.setTextColor(Color.BLACK);
        text4 = findViewById(R.id.text4);
        text4.setBackgroundColor(Color.BLUE);
        text4.setTextColor(Color.BLACK);
        for(int i=1;i<=16;++i) {
            textViews[i] = new TextView(getApplicationContext());
            mainlayout.addView(textViews[i]);
            if((i-1)/4 == 0){
                textViews[i].setBackgroundColor(Color.GREEN);
                cloneText(textViews[i],text1);
            }
            if((i-1)/4 == 1){
                textViews[i].setBackgroundColor(Color.YELLOW);
                cloneText(textViews[i],text2);
            }
            if((i-1)/4 == 2){
                textViews[i].setBackgroundColor(Color.RED);
                cloneText(textViews[i],text3);
            }
            if((i-1)/4 == 3){
                textViews[i].setBackgroundColor(Color.BLUE);
                cloneText(textViews[i],text4);
            }
        }
    }

    public void startGame(){
        start_button.setVisibility(View.GONE);
        start_menu.setVisibility(View.GONE);//keep in mind that gone = delete
        gamescreen.setVisibility(View.VISIBLE);
        text1.setVisibility(View.INVISIBLE);
        text2.setVisibility(View.INVISIBLE);
        text3.setVisibility(View.INVISIBLE);
        text4.setVisibility(View.INVISIBLE);
        dice.setVisibility(View.VISIBLE);
        dice.setX(500);
        //de verificat daca merge acasa
        block.setY(sigiliu.getY()+sigiliu.getLayoutParams().height);
        cloneLayout(blocks[1],block);
        textViews[1].setVisibility(View.VISIBLE);
        textViews[1].setHeight(blocks[1].getLayoutParams().height);
        textViews[1].setWidth(blocks[1].getLayoutParams().width);
        textViews[1].setAlpha(0.5f);
        textViews[1].setText(" "+4);
        textViews[1].setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        textViews[1].setX(blocks[1].getX());
        textViews[1].setY(blocks[1].getY());
        for(int i=2;i<=5;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setY(blocks[i-1].getY()+blocks[i-1].getLayoutParams().height);
            if(i<=4){
                textViews[i].setVisibility(View.VISIBLE);//coincidenta face ca e textViews[i]
                textViews[i].setX(blocks[i].getX());
                textViews[i].setY(blocks[i].getY());
                textViews[i].setAlpha(0.5f);
                textViews[i].setText(" "+(5-i));
                textViews[i].setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            }
        }
        int d;
        cloneLayout(blocks[6],blocks[5]);;
        blocks[6].setX(blocks[5].getX()+blocks[5].getLayoutParams().width);
        for(int i=7;i<=10;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setY(blocks[i-1].getY()-blocks[i-1].getLayoutParams().height);

        }
        for(int i=11;i<=14;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setX(blocks[i-1].getX()+blocks[i-1].getLayoutParams().width);

        }
        cloneLayout(blocks[15],blocks[10]);
        blocks[15].setY(blocks[10].getY()-blocks[10].getLayoutParams().height);
        d= 4;//:)
        textViews[++d].setVisibility(View.VISIBLE);//coincidenta face ca e textViews[i]
        textViews[d].setX(blocks[15].getX());
        textViews[d].setY(blocks[15].getY());
        textViews[d].setAlpha(0.5f);
        textViews[d].setText(" " + 4);
        textViews[d].setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        for(int i = 16;i<=19;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setX(blocks[i-1].getX()+blocks[i-1].getLayoutParams().width);
            if(i<=18) {
                textViews[++d].setVisibility(View.VISIBLE);//coincidenta face ca e textViews[i]
                textViews[d].setX(blocks[i].getX());
                textViews[d].setY(blocks[i].getY());
                textViews[d].setAlpha(0.5f);
                textViews[d].setText(" " + (19-i));
                textViews[d].setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            }
        }
        cloneLayout(blocks[20],blocks[19]);
        blocks[20].setY(blocks[19].getY()-blocks[19].getLayoutParams().height);
        for(int i = 21;i<=24;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setX(blocks[i-1].getX()-blocks[i-1].getLayoutParams().width);
        }
        for(int i= 25;i<=28;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setY(blocks[i-1].getY()-blocks[i-1].getLayoutParams().height);
        }
        cloneLayout(blocks[29],blocks[24]);
        blocks[29].setX(blocks[24].getX()-blocks[24].getLayoutParams().width);
        textViews[++d].setVisibility(View.VISIBLE);//coincidenta face ca e textViews[i]
        textViews[d].setX(blocks[29].getX());
        textViews[d].setY(blocks[29].getY());
        textViews[d].setAlpha(0.5f);
        textViews[d].setText(" " + 4);
        textViews[d].setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        for(int i=30;i<=33;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setY(blocks[i-1].getY()-blocks[i].getLayoutParams().height);
            if(i<=32){
                textViews[++d].setVisibility(View.VISIBLE);//coincidenta face ca e textViews[i]
                textViews[d].setX(blocks[i].getX());
                textViews[d].setY(blocks[i].getY());
                textViews[d].setAlpha(0.5f);
                textViews[d].setText(" " + (33-i));
                textViews[d].setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            }
        }
        cloneLayout(blocks[34],blocks[33]);
        blocks[34].setX(blocks[33].getX()-blocks[33].getLayoutParams().width);
        for(int i = 35;i<=38;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setY(blocks[i-1].getY()+blocks[i-1].getLayoutParams().height);
        }
        for(int i= 39;i<=42;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setX(blocks[i-1].getX()-blocks[i-1].getLayoutParams().width);
        }
        cloneLayout(blocks[43],blocks[38]);
        blocks[43].setY(blocks[38].getY()+blocks[38].getLayoutParams().height);
        textViews[++d].setVisibility(View.VISIBLE);//coincidenta face ca e textViews[i]
        textViews[d].setX(blocks[43].getX());
        textViews[d].setY(blocks[43].getY());
        textViews[d].setAlpha(0.5f);
        textViews[d].setText(" " + 4);
        textViews[d].setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        for(int i = 44;i<=47;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setX(blocks[i-1].getX()-blocks[i-1].getLayoutParams().width);
            if(i<=46) {
                textViews[++d].setVisibility(View.VISIBLE);//coincidenta face ca e textViews[i]
                textViews[d].setX(blocks[i].getX());
                textViews[d].setY(blocks[i].getY());
                textViews[d].setAlpha(0.5f);
                textViews[d].setText(" " + (47 - i));
                textViews[d].setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            }
        }
        cloneLayout(blocks[48],blocks[47]);
        blocks[48].setY(blocks[47].getY()+blocks[47].getLayoutParams().height);
        for(int i=49;i<=52;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setX(blocks[i-1].getX()+blocks[i-1].getLayoutParams().width);
        }
        for(int i = 53;i<=56;++i){
            cloneLayout(blocks[i],blocks[i-1]);
            blocks[i].setY(blocks[i-1].getY()+blocks[i-1].getLayoutParams().height);
        }
        pawn_greenprep = findViewById(R.id.pawn_green);
        cloneLayout(pawn_green[0],pawn_greenprep);
        cloneLayout(pawn_green[1],pawn_green[0]);
        pawn_green[0].setVisibility(View.INVISIBLE);
        pawn_greenprep.setVisibility(View.INVISIBLE);//e nebun altfel
        pawn_green[1].setVisibility(View.VISIBLE);
        pawn_green[1].setX(pawn_green[0].getX()+pawn_green[0].getLayoutParams().width);
        pawn_green[1].setY(pawn_green[0].getY()+pawn_green[0].getLayoutParams().height);
        pawn_green[0].requestLayout();
        for(int i=2;i<=4;++i){
            cloneLayout(pawn_green[i],pawn_green[1]);
        }
        pawn_green[2].setX(pawn_green[1].getX()+pawn_green[1].getLayoutParams().width);
        pawn_green[2].requestLayout();
        pawn_green[3].setY(pawn_green[1].getY()+pawn_green[1].getLayoutParams().height);
        pawn_green[1].requestLayout();
        pawn_green[4].setY(pawn_green[3].getY());
        pawn_green[4].setX(pawn_green[3].getX()+pawn_green[3].getLayoutParams().width);
        pawn_green[3].requestLayout();
        //gata cu verde
        pawn_redprep = findViewById(R.id.pawn_red);
        cloneLayout(pawn_red[0],pawn_redprep);
        cloneLayout(pawn_red[1],pawn_red[0]);
        pawn_red[0].setVisibility(View.INVISIBLE);
        pawn_redprep.setVisibility(View.INVISIBLE);//e nebun altfel
        pawn_red[1].setVisibility(View.VISIBLE);
        pawn_red[1].setX(pawn_red[0].getX()+pawn_red[0].getLayoutParams().width);
        pawn_red[1].setY(pawn_red[0].getY()+pawn_red[0].getLayoutParams().height);
        pawn_red[0].requestLayout();
        for(int i=2;i<=4;++i){
            cloneLayout(pawn_red[i],pawn_red[1]);
        }
        pawn_red[2].setX(pawn_red[1].getX()+pawn_red[1].getLayoutParams().width);
        pawn_red[2].requestLayout();
        pawn_red[3].setY(pawn_red[1].getY()+pawn_red[1].getLayoutParams().height);
        pawn_red[1].requestLayout();
        pawn_red[4].setY(pawn_red[3].getY());
        pawn_red[4].setX(pawn_red[3].getX()+pawn_red[3].getLayoutParams().width);
        pawn_red[3].requestLayout();
        //gata cu red
        pawn_blueprep = findViewById(R.id.pawn_blue);
        cloneLayout(pawn_blue[0],pawn_blueprep);
        cloneLayout(pawn_blue[1],pawn_blue[0]);
        pawn_blue[0].setVisibility(View.INVISIBLE);
        pawn_blueprep.setVisibility(View.INVISIBLE);//e nebun altfel
        pawn_blue[1].setVisibility(View.VISIBLE);
        pawn_blue[1].setX(pawn_blue[0].getX()+pawn_blue[0].getLayoutParams().width);
        pawn_blue[1].setY(pawn_blue[0].getY()+pawn_blue[0].getLayoutParams().height);
        pawn_blue[0].requestLayout();
        for(int i=2;i<=4;++i){
            cloneLayout(pawn_blue[i],pawn_blue[1]);
        }
        pawn_blue[2].setX(pawn_blue[1].getX()+pawn_blue[1].getLayoutParams().width);
        pawn_blue[2].requestLayout();
        pawn_blue[3].setY(pawn_blue[1].getY()+pawn_blue[1].getLayoutParams().height);
        pawn_blue[1].requestLayout();
        pawn_blue[4].setY(pawn_blue[3].getY());
        pawn_blue[4].setX(pawn_blue[3].getX()+pawn_blue[3].getLayoutParams().width);
        pawn_blue[3].requestLayout();
        //gata cu blue
        pawn_yellowprep = findViewById(R.id.pawn_yellow);
        cloneLayout(pawn_yellow[0],pawn_yellowprep);
        cloneLayout(pawn_yellow[1],pawn_yellow[0]);
        pawn_yellow[0].setVisibility(View.INVISIBLE);
        pawn_yellowprep.setVisibility(View.INVISIBLE);//e nebun altfel
        pawn_yellow[1].setVisibility(View.VISIBLE);
        pawn_yellow[1].setX(pawn_yellow[0].getX()+pawn_yellow[0].getLayoutParams().width);
        pawn_yellow[1].setY(pawn_yellow[0].getY()+pawn_yellow[0].getLayoutParams().height);
        pawn_yellow[0].requestLayout();
        for(int i=2;i<=4;++i){
            cloneLayout(pawn_yellow[i],pawn_yellow[1]);
        }
        pawn_yellow[2].setX(pawn_yellow[1].getX()+pawn_yellow[1].getLayoutParams().width);
        pawn_yellow[2].requestLayout();
        pawn_yellow[3].setY(pawn_yellow[1].getY()+pawn_yellow[1].getLayoutParams().height);
        pawn_yellow[1].requestLayout();
        pawn_yellow[4].setY(pawn_yellow[3].getY());
        pawn_yellow[4].setX(pawn_yellow[3].getX()+pawn_yellow[3].getLayoutParams().width);
        pawn_yellow[3].requestLayout();
        //gata cu yellow
    }
    public void cloneLayout(RelativeLayout x,RelativeLayout y){//dest,source
        x.setVisibility(y.getVisibility());
        x.setBackground(y.getBackground());
        x.setY(y.getY());
        x.setX(y.getX());
        x.setAlpha(y.getAlpha());
        x.getLayoutParams().height = y.getLayoutParams().height;
        x.getLayoutParams().width = y.getLayoutParams().width;
        x.requestLayout();
    }
    public void cloneText(TextView x,TextView y){//dest,source
        x.setVisibility(y.getVisibility());
        x.setText(y.getText());
        x.setWidth(sigiliu.getLayoutParams().width);
        x.setHeight(sigiliu.getLayoutParams().height);//cand nu merge altfel,nu merge altfel
        x.setX(y.getX());
        x.setY(y.getY());
        x.setAlpha(0.5f);
    }
}
package com.atod.kittyjump;

import static android.content.ContentValues.TAG;
import static com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_G;
import static com.google.android.gms.ads.RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE;
import static java.lang.Double.max;
import static java.lang.Math.abs;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.AdRequest;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.atod.kittyjump.R;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

public class MainActivity extends AppCompatActivity {
    int isHappy=0,confusedplayer=1,isConfused=0,isGoingUp=0;
    int animateperfect=0;
    int nroftimesdead=0,interstitialok=0;
    int perfaux=0,nrofads=0;
    int stopgame=0;
    TextView highscore,instructiontext;
    int maybead_period=0;
    RelativeLayout gobackbutton,continuepause,restartpause,showrewarded,nothx;
    LinearLayout pauselayout,revivelayout;
    float[] originalX = new float[20];
    float[] originalY = new float[20];
    int perfectcnt=1;
    TextView perfect1,perfect2,perfect3;
    RelativeLayout instructionarrow;
    int scoreforlanding=0;
    float TouchX;
    RelativeLayout star1,star2,star3,star4,star5,pausebut;
    int arrowgoingup=0,arrowgoingdown=0,timearrow,instructioncnt=0;
    TextView[] quest = new TextView[10];
    int perfectlanding=0;
    RelativeLayout goback,arrowstart;
    LinearLayout questlayout;
    RelativeLayout tt,fb,insta,patreon,yt,atodsite,back,rateus,share;
    LinearLayout settingslayout;
    MediaPlayer punch,punch2,punch3,crouch1,crouch2,crouch3,backgroundsong,sjump1,sjump2,sjump3,sland1,sland2,sland3,sland4,sfall,sfootsteps,questwon,tilessame,tilessame2,tilessame3,tilessame4,tilessame5;
    RelativeLayout start,push,back2,questcompleted;
    int maybeslide=0;
    int jumpplayer_dr=1,walkplayer=0,birdpic=0,godown=0,happyplayer=1;
    LinearLayout retrylayout,questcompleteline;
    RelativeLayout birdleft,birdright,fundal1,fundal2,fundal3;
    RelativeLayout music;
    TextView scorefinal;
    int notfinished=0;
    ImageView rio;
    int InSetari=0,boxtime=1,slide=0;
    int startvariable=0;
    int nextbird=0;
    static int height_screen = Resources.getSystem().getDisplayMetrics().heightPixels;
    static int width_screen = Resources.getSystem().getDisplayMetrics().widthPixels;
    RelativeLayout[] row=new RelativeLayout[5];
    int pushDelay=0;
    float intermissionY=0,originalrioY,originalrioX;
    TextView score,textstart;
    RelativeLayout settings,quests,title,retry;
    int animate_period=0;
    int delay = 100;
    ImageView fundal;
    float TouchY;
    int jump=0,currow=1,nrofnot=0,controw,gravityconst=100,pushed=0,stopforabit=0;//ss
    ConstraintLayout screen;
    float maxi=-1,prevtime=0,currtime=10,originalrowXpar,originalrowYpar,originalrowXimpar,originalrowYimpar;
    int start_period=1,game_period=0,dead_period=0,accel=65,first=1,ready=0,moduluscof=1;
    int[] stopMoving={0,0,0,0,0,0,0},onTop={0,0,0,0,0,0,0},pushedRow={0,0,0,0,0,0,0};
    int variable=0;
    int y0 = 0, y = 0, velocity = 15,currstreak=0;
    int intermission=0;
    int gravity = 200;
    int nrofup=0;
    String highscorevalue;
    String hmtimes;
    public static final String SHARED_PREFS = "sharedPrefs";
    public static final String[] TEXTQUEST1 = {"a","b","c","d","e","f","g","h","i","j"};
    public static final String[] TEXTQUEST2 = {"iik","kk","kml","0af","123451","435","ad1f","ascc","xzca","hjg"};
    public static final String[] TEXTQUEST3 = {"addd","evaa","avva","acxz","asd","asdas","44","123","11","gh"};
    public static final String[] TEXTQUEST4 = {"aaaaa","eff","efg","efhg","avb","abc","def","xcvxvas","nnmghjk","jgd"};
    public static final String[] TEXTQUEST5 = {"cc","ccc","bbb","aaa","dddad","dad","ddad","ddd","dd","dss"};
    public static final String TEXTHIGHSCORE = "csff";
    public int highscoreshared;
    public int quest1shared,quest2shared,quest3shared;
    int nrquest1,nrquest2,nrquest3;
    int highscoreput;
    public int[][] questdone=new int[10][10];
    int[][] isQuestDone=new int[10][10];
    /*
    SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                                    SharedPreferences.Editor editor = sharedPreferences.edit();
                                    editor.putString(TEXT, String.valueOf(puthighscore));
                                    editor.apply();
     */

    public void loadData()
    {
        SharedPreferences sharedPreferences=getSharedPreferences(SHARED_PREFS,MODE_PRIVATE);

        for(int i=1;i<=5;++i)
        {
            for(int j=1;j<=9;++j)
            {
                if(i==1) {
                    questdone[i][j] = Integer.parseInt(sharedPreferences.getString(TEXTQUEST1[j], "0"));
                }
                else if(i==2)
                {
                    questdone[i][j] = Integer.parseInt(sharedPreferences.getString(TEXTQUEST2[j], "0"));
                }
                else if(i==3)
                {
                    questdone[i][j] = Integer.parseInt(sharedPreferences.getString(TEXTQUEST3[j], "0"));
                }
                else if(i==4)
                {
                    questdone[i][j] = Integer.parseInt(sharedPreferences.getString(TEXTQUEST4[j], "0"));
                }
                else if(i==5)
                {
                    questdone[i][j] = Integer.parseInt(sharedPreferences.getString(TEXTQUEST5[j], "0"));
                }
            }
        }
        highscoreshared=Integer.parseInt(sharedPreferences.getString(TEXTHIGHSCORE,"0"));
    }
    public void getData()
    {
        for(int i=1;i<=5;++i)
        {
            for(int j=1;j<=9;++j) {
                isQuestDone[i][j] = questdone[i][j];
            }
        }
        for(int i=1;i<=3;++i)
        {
            int maxim=-1;
            for(int j=1;j<9;++j)
            {
                if(isQuestDone[i][j]!=0)
                {
                    maxim=j;
                }
            }
            if(i==1) {
                if (maxim == 1) {
                    quest[i].setText("Reach Score 15");
                } else if (maxim == 2) {
                    quest[i].setText("Reach Score 35");
                } else if (maxim == 3) {
                    quest[i].setText("Reach Score 50");
                } else if (maxim == 4) {
                    quest[i].setText("Reach Score 75");
                } else if (maxim == 5) {
                    quest[i].setText("Reach Score 100");
                } else if (maxim == 6) {
                    quest[i].setText("Reach Score 200");
                } else if (maxim == 7) {
                    quest[i].setText("Reach Score 500");
                } else if (maxim == 8) {
                    quest[i].setText("Reach Score 1000");
                }
            }
            else if(i==2){
                if (maxim == 1) {
                    quest[i].setText("Survive 5 wave of birds");
                } else if (maxim == 2) {
                    quest[i].setText("Survive 8 wave of birds");
                } else if (maxim == 3) {
                    quest[i].setText("Survive 10 wave of birds");
                } else if (maxim == 4) {
                    quest[i].setText("Survive 20 wave of birds");
                } else if (maxim == 5) {
                    quest[i].setText("Survive 50 wave of birds");
                } else if (maxim == 6) {
                    quest[i].setText("Survive 100 wave of birds");
                } else if (maxim == 7) {
                    quest[i].setText("Survive 200 wave of birds");
                } else if (maxim == 8) {
                    quest[i].setText("Survive 500 wave of birds");
                }
            }
            else if(i==3)
            {
                if (maxim == 1) {
                    quest[i].setText("Get 10 perfect landings");
                } else if (maxim == 2) {
                    quest[i].setText("Get 25 perfect landings");
                } else if (maxim == 3) {
                    quest[i].setText("Get 50 perfect landings");
                } else if (maxim == 4) {
                    quest[i].setText("Get 100 perfect landings");
                } else if (maxim == 5) {
                    quest[i].setText("Get 150 perfect landings");
                } else if (maxim == 6) {
                    quest[i].setText("Get 250 perfect landings");
                } else if (maxim == 7) {
                    quest[i].setText("Get 500 perfect landings");
                } else if (maxim == 8) {
                    quest[i].setText("Get 1000 perfect landings");
                }
            }

        }
        highscoreput=highscoreshared;
        highscore.setText(String.valueOf(highscoreput));
        nrquest1=quest1shared;
        nrquest2=quest2shared;
        nrquest3=quest3shared;
    }

    public int QuestCompleted()
    {
        int scoreforhappy=Integer.valueOf(score.getText().toString());
        if(scoreforhappy==1)
        {
            return 11;
        }
        if(scoreforhappy==15)
        {
            return 12;
        }
        if(scoreforhappy==35)
        {
            return 13;
        }
        if(scoreforhappy==50)
        {
            return 14;
        }
        if(scoreforhappy==75)
        {
            return 15;
        }
        if(scoreforhappy==100)
        {
            return 16;
        }
        if(scoreforhappy==200)
        {
            return 17;
        }
        if(scoreforhappy==500)
        {
            return 18;
        }
        if(scoreforhappy==1000)
        {
            return 19;
        }
        if(scoreforhappy==6)
        {
            return 21;
        }
        if(scoreforhappy==46)
        {
            return 22;
        }
        if(scoreforhappy==86)
        {
            return 23;
        }
        if(scoreforhappy==106)
        {
            return 24;
        }
        if(scoreforhappy==206)
        {
            return 25;
        }
        if(scoreforhappy==506)
        {
            return 26;
        }
        if(scoreforhappy==1006)
        {
            return 27;
        }
        if(scoreforhappy==2006)
        {
            return 28;
        }
        if(scoreforhappy==5006)
        {
            return 29;
        }
        if(perfectlanding==5)
        {
            return 31;
        }
        if(perfectlanding==10)
        {
            return 32;
        }
        if(perfectlanding==25)
        {
            return 33;
        }
        if(perfectlanding==50)
        {
            return 34;
        }
        if(perfectlanding==100)
        {
            return 35;
        }
        if(perfectlanding==150)
        {
            return 36;
        }
        if(perfectlanding==250)
        {
            return 37;
        }
        if(perfectlanding==500)
        {
            return 38;
        }
        if(perfectlanding==1000)
        {
            return 39;
        }
        return 0;
    }
    boolean movinginApp=true;
    @Override
    public void onPause()
    {
        if(game_period==1)
        {
            pausebut.setAlpha(0.5f);
            rio.setAlpha(0.5f);
            row[1].setAlpha(0.5f);
            row[2].setAlpha(0.5f);
            row[3].setAlpha(0.5f);
            row[4].setAlpha(0.5f);
            birdleft.setAlpha(0.5f);
            birdright.setAlpha(0.5f);
            pauselayout.setX(originalX[7]);
            pauselayout.setAlpha(1f);
            stopgame=1;
        }
        super.onPause();
        movinginApp=false;
        backgroundsong.setVolume(0f,0f);
    }
    @Override
    public void onStop()
    {
        if(game_period==1)
        {
            pausebut.setAlpha(0.5f);
            rio.setAlpha(0.5f);
            row[1].setAlpha(0.5f);
            row[2].setAlpha(0.5f);
            row[3].setAlpha(0.5f);
            row[4].setAlpha(0.5f);
            birdleft.setAlpha(0.5f);
            birdright.setAlpha(0.5f);
            pauselayout.setX(originalX[7]);
            pauselayout.setAlpha(1f);
            stopgame=1;
        }
        super.onStop();
        movinginApp=false;
        backgroundsong.setVolume(0f,0f);
    }
    @Override
    public void onResume()
    {
        super.onResume();
        movinginApp=true;
        if(start_period==1) {
            backgroundsong.setVolume(0.5f, 0.5f);
        }
        else
        {
            backgroundsong.setVolume(0.2f,0.2f);
        }
    }
    public void Reinitializeaza()
    {
        perfectlanding=0;
        int highs=Integer.valueOf(highscore.getText().toString());
        if(highs<4)
        {
            instructionarrow.setY(height_screen/2-instructionarrow.getHeight()/2);
        }
        else
        {
            instructionarrow.setY(-instructionarrow.getHeight());
        }
        if(questcompleted.getAlpha()==0f) {
            questcompleted.setY(questcompleteline.getY() - questcompleted.getHeight());
        }
        questcompleteline.setX(-questcompleteline.getWidth());
        boxtime=1;
        birdleft.setX(-birdleft.getWidth()*2);
        birdright.setX(width_screen + birdright.getWidth()*1);
        fundal.animate().y((float) max(fundal.getY()-(row[1].getHeight()/2)*nrofup,-fundal.getHeight())).setDuration(300);
        fundal1.animate().y(fundal.getY()-fundal1.getHeight()).setDuration(300);
        fundal2.animate().y(fundal1.getY()-fundal2.getHeight()).setDuration(300);
        fundal3.animate().y(fundal2.getY()-fundal3.getHeight()).setDuration(300);
        nrofup=0;
        score.setText("0");
        rio.getLayoutParams().width=(int)DpToPx(102);
        rio.requestLayout();
        walkplayer=0;
        jumpplayer_dr=1;
        notfinished=0;
        intermissionY=0;
        stopforabit=0;
        gravityconst=100;
        pushed=0;
        rio.setRotation(0);
        accel=65;
        jump=0;
        currow=1;
        nrofnot=0;
        dead_period=0;
        game_period=0;
        start_period=0;
        animate_period=1;
        intermission=0;
        gravity=200;
        currstreak=0;
        maxi=-1;
        for(int i=0;i<7;++i)
        {
            stopMoving[i]=0;
            pushedRow[i]=0;
        }
        rio.setX(-rio.getWidth());
        rio.setY(originalrioY);
        for(int i=1;i<=4;i+=2)
        {
            row[i].setX(originalrowXimpar);
            row[i].setY(originalrowYimpar);
        }
        for(int i=2;i<=4;i+=2)
        {
            row[i].setX(originalrowXpar);
            row[i].setY(originalrowYpar);
        }
    }
    public void ReinitializeazaMenu()
    {
        perfectlanding=0;
        int highs=Integer.valueOf(highscore.getText().toString());
        if(highs<4)
        {
            instructionarrow.setY(height_screen/2-instructionarrow.getHeight()/2);
        }
        else
        {
            instructionarrow.setY(-instructionarrow.getHeight());
        }
        if(questcompleted.getAlpha()==0f) {
            questcompleted.setY(questcompleteline.getY() - questcompleted.getHeight());
        }
        questcompleteline.setX(-questcompleteline.getWidth());
        boxtime=1;
        birdleft.setX(-birdleft.getWidth()*2);
        birdright.setX(width_screen +birdright.getWidth()*1);
        fundal.setY((float) max(fundal.getY()-(row[1].getHeight()/2)*nrofup,-fundal.getHeight()));
        fundal1.setY(fundal.getY()-fundal1.getHeight());
        fundal2.setY(fundal1.getY()-fundal2.getHeight());
        fundal3.setY(fundal2.getY()-fundal3.getHeight());
        nrofup=0;
        score.setText("0");
        rio.getLayoutParams().width=(int)DpToPx(102);
        rio.requestLayout();
        walkplayer=0;
        jumpplayer_dr=1;
        notfinished=0;
        intermissionY=0;
        stopforabit=0;
        gravityconst=100;
        pushed=0;
        accel=65;
        jump=0;
        currow=1;
        nrofnot=0;
        dead_period=0;
        game_period=0;
        start_period=1;
        animate_period=0;
        intermission=0;
        gravity=200;
        rio.setRotation(0);
        currstreak=0;
        maxi=-1;
        for(int i=0;i<7;++i)
        {
            stopMoving[i]=0;
            pushedRow[i]=0;
        }
        rio.setX(-rio.getWidth());
        rio.setY(originalrioY);
        for(int i=1;i<=4;i+=2)
        {
            row[i].setX(originalrowXimpar);
            row[i].setY(originalrowYimpar);
        }
        for(int i=2;i<=4;i+=2)
        {
            row[i].setX(originalrowXpar);
            row[i].setY(originalrowYpar);
        }
    }

    public int RowTouchRio()
    {
        if(currow%2==0) {
            if (row[currow].getX()+row[currow].getWidth()>=rio.getX())
            {
                return 1;
            }
        }
        else
        {
            if (row[currow].getX()<=rio.getX()+rio.getWidth())
            {
                return 2;
            }
        }
        return -1;
    }
    public void GoDownAnimation()
    {
        if(godown==0)
        {
            if(!crouch1.isPlaying())
            {
                crouch1.start();
            }
            else if(!crouch2.isPlaying())
            {
                crouch2.start();
            }
            else if(!crouch3.isPlaying())
            {
                crouch3.start();
            }
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catdown2));
            godown=1;
        }
        else if(godown==1)
        {
            godown=2;
        }
        else if(godown==2)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catdown3));
            godown=3;
        }
        else if(godown==3)
        {
            godown=4;
        }
        else if(godown==4)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catdown4));
            godown=5;
        }
        else if(godown==5)
        {
            godown=6;
        }
        else if(godown==6)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catdown3));
            godown=7;
        }
        else if(godown==7)
        {
            godown=8;
        }
        else if(godown==8)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catdown2));
            godown=9;
        }
        else if(godown==9)
        {
            godown=10;
        }
        else if(godown==10)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat1));
            godown=0;
            slide=0;
        }
    }
    public void BirdAnimation(RelativeLayout bird,int score)
    {
        if(score<30) {
            if (birdpic == 0) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.bluebird2));
                birdpic = 1;
            } else if (birdpic == 1) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.bluebird3));
                birdpic = 2;
            } else if (birdpic == 2) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.bluebird4));
                birdpic = 3;
            } else if (birdpic == 3) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.bluebird5));
                birdpic = 4;
            } else if (birdpic == 4) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.bluebird6));
                birdpic = 5;
            } else if (birdpic == 5) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.bluebird1));
                birdpic = 0;
            }
        }
        else
        {
            if (birdpic == 0) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.redbird2));
                birdpic = 1;
            } else if (birdpic == 1) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.redbird3));
                birdpic = 2;
            } else if (birdpic == 2) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.redbird4));
                birdpic = 3;
            } else if (birdpic == 3) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.redbird5));
                birdpic = 4;
            } else if (birdpic == 4) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.redbird6));
                birdpic = 5;
            } else if (birdpic == 5) {
                bird.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.redbird1));
                birdpic = 0;
            }
        }
    }
    public void ConfusedAnimation()
    {
        if(confusedplayer==1)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catconfused2));
            confusedplayer=2;
        }
        else if(confusedplayer==2)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catconfused3));
            confusedplayer=3;
        }
        else if(confusedplayer==3)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catconfused4));
            confusedplayer=4;
        }
        else if(confusedplayer==4)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catconfused5));
            confusedplayer=5;
        }
        else if(confusedplayer==5)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catconfused6));
            confusedplayer=6;
            isConfused=3;
        }
        else if(confusedplayer==6)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catconfused5));
            confusedplayer=7;
        }
        else if(confusedplayer==7)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catconfused4));
            confusedplayer=8;
        }
        else if(confusedplayer==8)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catconfused3));
            confusedplayer=9;
        }
        else if(confusedplayer==9)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.catconfused2));
            confusedplayer=0;
        }
        else if(confusedplayer==0)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat1));
            confusedplayer=1;
            isConfused=2;
        }
    }
    public void HappyAnimation()
    {
        if(happyplayer==1)
        {
            rio.setY(rio.getY()-100);
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cathappy2));
            happyplayer=2;
        }
        else if(happyplayer==2)
        {
            rio.setY(rio.getY()-50);
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cathappy3));
            happyplayer=3;
        }
        else if(happyplayer==3)
        {
            rio.setY(rio.getY()-25);
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cathappy4));
            happyplayer=4;
        }
        else if(happyplayer==4)
        {
            rio.setY(rio.getY()+25);
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cathappy3));
            happyplayer=5;
        }
        else if(happyplayer==5)
        {
            rio.setY(rio.getY()+75);
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cathappy2));
            happyplayer=0;
        }
        else if(happyplayer==0)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat1));
            if(currow==1)
                rio.setY(row[4].getY()-rio.getHeight());
            else
                rio.setY(row[currow-1].getY()-rio.getHeight());
            happyplayer=1;
            isHappy=2;
            stopforabit=0;
            questcompleted.animate().alpha(0);
            int scoreforhappy=Integer.valueOf(score.getText().toString());
            if(scoreforhappy==1)
            {
                isQuestDone[1][1]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST1[1], "1");
                editor.apply();
            }
            else if(scoreforhappy==15)
            {
                isQuestDone[1][2]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST1[2], "1");
                editor.apply();
            }
            else if(scoreforhappy==35)
            {
                isQuestDone[1][3]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST1[3], "1");
                editor.apply();
            }
            else if(scoreforhappy==50)
            {
                isQuestDone[1][4]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST1[4], "1");
                editor.apply();
            }
            else if(scoreforhappy==75)
            {
                isQuestDone[1][5]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST1[5], "1");
                editor.apply();
            }
            else if(scoreforhappy==100)
            {
                isQuestDone[1][6]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST1[6], "1");
                editor.apply();
            }
            else if(scoreforhappy==200)
            {
                isQuestDone[1][7]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST1[7], "1");
                editor.apply();
            }
            else if(scoreforhappy==500)
            {
                isQuestDone[1][8]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST1[8],"1");
                editor.apply();
            }
            else if(scoreforhappy==1000)
            {
                isQuestDone[1][9]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST1[9], "1");
                editor.apply();
            }
            else if(scoreforhappy==6)
            {
                isQuestDone[2][1]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST2[1], "1");
                editor.apply();
            }
            else if(scoreforhappy==46)
            {
                isQuestDone[2][2]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST2[2], "1");
                editor.apply();
            }
            else if(scoreforhappy==86)
            {
                isQuestDone[2][3]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST2[3],"1");
                editor.apply();
            }
            else if(scoreforhappy==106)
            {
                isQuestDone[2][4]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST2[4], "1");
                editor.apply();
            }
            else if(scoreforhappy==206)
            {
                isQuestDone[2][5]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST2[5], "1");
                editor.apply();
            }
            else if(scoreforhappy==506)
            {
                isQuestDone[2][6]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST2[6], "1");
                editor.apply();
            }
            else if(scoreforhappy==1006)
            {
                isQuestDone[2][7]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST2[7], "1");
                editor.apply();
            }
            else if(scoreforhappy==2006)
            {
                isQuestDone[2][8]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST2[8], "1");
                editor.apply();
            }
            else if(scoreforhappy==5006)
            {
                isQuestDone[2][9]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST2[9], "1");
                editor.apply();
            }
            else if(perfectlanding==5)
            {
                isQuestDone[3][1]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST3[1], "1");
                editor.apply();
            }
            else if(perfectlanding==10)
            {
                isQuestDone[3][2]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST3[2], "1");
                editor.apply();
            }
            else if(perfectlanding==25)
            {
                isQuestDone[3][3]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST3[3], "1");
                editor.apply();
            }
            else if(perfectlanding==50)
            {
                isQuestDone[3][4]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST3[4], "1");
                editor.apply();
            }
            else if(perfectlanding==100)
            {
                isQuestDone[3][5]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST3[5], "1");
                editor.apply();
            }
            else if(perfectlanding==150)
            {
                isQuestDone[3][6]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST3[6], "1");
                editor.apply();
            }
            else if(perfectlanding==250)
            {
                isQuestDone[3][7]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST3[7], "1");
                editor.apply();
            }
            else if(perfectlanding==500)
            {
                isQuestDone[3][8]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST3[8], "1");
                editor.apply();
            }
            else if(perfectlanding==1000)
            {
                isQuestDone[3][9]=1;
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(TEXTQUEST3[9], "1");
                editor.apply();
            }
        }
    }
    public void JumpingAnimation()
    {
        if(jumpplayer_dr==1)
        {
           rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat2));
            jumpplayer_dr=2;
        }
        else if(jumpplayer_dr==2)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat3));
            jumpplayer_dr=3;
        }
        else if(jumpplayer_dr==3)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat4));
            jumpplayer_dr=4;
        }
        else if(jumpplayer_dr==4)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat5));
            jumpplayer_dr=5;
        }
        else if(jumpplayer_dr==5)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat6));
            jumpplayer_dr=6;
        }
        else if(jumpplayer_dr==6)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat7));
            jumpplayer_dr=7;
        }
        else if(jumpplayer_dr==7)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat8));
            jumpplayer_dr=8;
        }
        else if(jumpplayer_dr==8)
        {
            rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat1));
            jumpplayer_dr=1;
        }
        //else if(jumpplayer_dr==0)
        //{
        //    rio.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cat1));
        //    jumpplayer_dr=1;
        //}

    }
    public float DpToPx(float dip)
    {
        Resources r = getResources();
        float px = TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                dip,
                r.getDisplayMetrics()
        );
        return px;
    }
    /*
    private RewardedAd rewardedAd;
    protected void loadRewardedAd() { //your method can be private or protected
        if (rewardedAd == null) {
            RewardedAd.load(this, "ca-app-pub-6612238666144931/9820915007", new AdRequest.Builder().build(), new RewardedAdLoadCallback() {
                @Override
                public void onAdLoaded(@NonNull RewardedAd newIntad) {
                    rewardedAd = newIntad; //interstitialAd is static variable
                    rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            rewardedAd = null;
                            loadRewardedAd(); //METHOD CALL WITHIN ITSELF
                        }
                    });
                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    rewardedAd = null;
                }
            });
        }
    }
    private InterstitialAd interstitialAd;
    protected void loadInterstitialAd() { //your method can be private or protected
        if (interstitialAd == null) {
            InterstitialAd.load(this, "ca-app-pub-6612238666144931/5375075983", new AdRequest.Builder().build(), new InterstitialAdLoadCallback() {
                @Override
                public void onAdLoaded(@NonNull InterstitialAd newIntad) {
                    interstitialAd = newIntad; //interstitialAd is static variable
                    interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            interstitialAd = null;
                            loadInterstitialAd(); //METHOD CALL WITHIN ITSELF
                        }
                    });
                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    interstitialAd = null;
                }
            });
        }
    }

    RewardedAdLoadCallback RewardedCallback = new RewardedAdLoadCallback(){
        @Override
        public void onAdLoaded(@NonNull RewardedAd rewardedAdd) {
            rewardedAd = rewardedAdd;
        }

        @Override
        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            rewardedAd = null;
        }
    };
    InterstitialAdLoadCallback InterstitialCallback = new InterstitialAdLoadCallback() {
        @Override
        public void onAdLoaded(@NonNull InterstitialAd interstitialAdd) {
            interstitialAd = interstitialAdd;
        }

        @Override
        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            interstitialAd = null;
        }
    };

     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        final Handler handler = new Handler();
        WindowInsetsControllerCompat windowInsetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        windowInsetsController.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        );
        getWindow().getDecorView().setOnApplyWindowInsetsListener((view, windowInsets) -> {
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars());
            return view.onApplyWindowInsets(windowInsets);
        });
        /*
        RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration()
                .toBuilder()
                .setTagForChildDirectedTreatment(TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
                .setMaxAdContentRating(MAX_AD_CONTENT_RATING_G)
                .build();
        MobileAds.setRequestConfiguration(requestConfiguration);
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });
        loadRewardedAd();
        loadInterstitialAd();
         */
        questlayout = findViewById(R.id.questlayout);
        star1=findViewById(R.id.star1);
        star2=findViewById(R.id.star2);
        star3=findViewById(R.id.star3);
        star4=findViewById(R.id.star4);
        star5=findViewById(R.id.star5);
        quest[1] = findViewById(R.id.quest1);
        quest[2] = findViewById(R.id.quest2);
        quest[3] = findViewById(R.id.quest3);
        quest[4] = findViewById(R.id.quest4);
        quest[5] = findViewById(R.id.quest5);
        goback = findViewById(R.id.goback);
        crouch1 = MediaPlayer.create(this,R.raw.crouch1);
        crouch2 = MediaPlayer.create(this,R.raw.crouch2);
        crouch3 = MediaPlayer.create(this,R.raw.crouch3);
        backgroundsong = MediaPlayer.create(this,R.raw.backgroundsong);
        tilessame2 = MediaPlayer.create(this,R.raw.tilessame2);
        tilessame3 = MediaPlayer.create(this,R.raw.tilessame3);
        tilessame4 = MediaPlayer.create(this,R.raw.tilessame4);
        tilessame5 = MediaPlayer.create(this,R.raw.tilessame5);
        tilessame = MediaPlayer.create(this,R.raw.tilessame);
        tilessame.setVolume(0.5f,0.5f);
        tilessame2.setVolume(0.5f,0.5f);
        tilessame3.setVolume(0.5f,0.5f);
        tilessame4.setVolume(0.5f,0.5f);
        tilessame5.setVolume(0.5f,0.5f);
        questwon = MediaPlayer.create(this, R.raw.questwon);
        sjump1 = MediaPlayer.create(this,R.raw.jumpsound);
        sjump2 = MediaPlayer.create(this,R.raw.jumpsound2);
        sjump3 = MediaPlayer.create(this,R.raw.jumpsound3);
        sland1 = MediaPlayer.create(this,R.raw.land);
        sland2 = MediaPlayer.create(this,R.raw.land2);
        sland3 = MediaPlayer.create(this,R.raw.land3);
        sland4 = MediaPlayer.create(this,R.raw.land4);
        sfall = MediaPlayer.create(this,R.raw.losingsound);
        sfootsteps = MediaPlayer.create(this,R.raw.footsteps);
        questcompleted=findViewById(R.id.questcompleted);
        retrylayout=findViewById(R.id.retrylayout);
        scorefinal=findViewById(R.id.scorefinal);
        back2=findViewById(R.id.background2);
        rio=findViewById(R.id.rio);
        retry=findViewById(R.id.retrybutton);
        screen=findViewById(R.id.screen);
        row[1]=findViewById(R.id.row1);
        row[2]=findViewById(R.id.row2);
        row[3]=findViewById(R.id.row3);
        row[4]=findViewById(R.id.row4);
        back=findViewById(R.id.back);
        push=findViewById(R.id.push);
        birdleft=findViewById(R.id.birdleft);
        birdright=findViewById(R.id.birdright);
        score=findViewById(R.id.score);
        fundal=findViewById(R.id.fundal);
        fundal1=findViewById(R.id.fundalstele1);
        fundal2=findViewById(R.id.fundalstele2);
        fundal3=findViewById(R.id.fundalstele3);
        settings=findViewById(R.id.settings);
        title=findViewById(R.id.title);
        quests=findViewById(R.id.quests);
        textstart=findViewById(R.id.starttext);
        fb=findViewById(R.id.fb);
        insta=findViewById(R.id.insta);
        yt=findViewById(R.id.yt);
        tt=findViewById(R.id.tt);
        patreon=findViewById(R.id.patreon);
        atodsite=findViewById(R.id.atodsite);
        share=findViewById(R.id.sharewithfriends);
        rateus=findViewById(R.id.rateus);
        settingslayout=findViewById(R.id.settingslayout);
        questcompleteline=findViewById(R.id.questcompleteline);
        highscore = findViewById(R.id.highscore);
        arrowstart=findViewById(R.id.arrowstart);
        highscore.setText(String.valueOf(highscoreput));
        instructionarrow=findViewById(R.id.instructionarrow);
        instructiontext=findViewById(R.id.textinstruction);
        gobackbutton=findViewById(R.id.gobackbutton);
        restartpause=findViewById(R.id.restartpause);
        continuepause=findViewById(R.id.continuepause);
        pauselayout=findViewById(R.id.pauselayout);
        pausebut=findViewById(R.id.pausebut);
        perfect1=findViewById(R.id.perfect1);
        nothx=findViewById(R.id.nothx);
        showrewarded=findViewById(R.id.showrewarded);
        revivelayout=findViewById(R.id.revivelayout);
        loadData();
        getData();
        handler.postDelayed(new Runnable() {
            public void run() {
                handler.postDelayed(this, delay);
                if (movinginApp == true) {
                    if (stopgame == 0) {
                        if(animateperfect==1)
                        {
                            perfect1.animate().y(perfect1.getY()- perfect1.getHeight()*2).alpha(0f).setDuration(600);
                            animateperfect=0;
                        }
                        if(game_period==1)
                        {
                            pausebut.setAlpha(1f);
                        }
                        else
                        {
                            perfect1.setAlpha(0f);
                            pausebut.setAlpha(0f);
                        }
                        if(maybead_period==0)
                        {
                            revivelayout.setY(-revivelayout.getHeight());
                        }
                        if (start_period == 1 || dead_period == 1) {
                            if (startvariable == 0) {
                                originalX[1] = settingslayout.getX();
                                originalX[2] = questlayout.getX();
                                originalX[3] = retrylayout.getX();
                                originalX[4] = textstart.getX();
                                originalX[5] = arrowstart.getX();
                                originalX[6] = title.getX();
                                originalX[7] = pauselayout.getX();
                                originalY[1] = settingslayout.getY();
                                originalY[2] = questlayout.getY();
                                originalY[3] = retrylayout.getY();
                                originalY[4] = textstart.getY();
                                originalY[5] = arrowstart.getY();
                                originalY[6] = title.getY();
                                originalY[7] = pauselayout.getY();
                                originalY[8]=revivelayout.getY();
                                startvariable = 1;
                            }
                            settingslayout.setX(originalX[1]);
                            questlayout.setX(originalX[2]);
                            retrylayout.setX(originalX[3]);
                            textstart.setX(originalX[4]);
                            title.setX(originalX[6]);
                            revivelayout.setY(originalY[8]);
                            settingslayout.setY(originalY[1]);
                            questlayout.setY(originalY[2]);
                            retrylayout.setY(originalY[3]);
                            textstart.setY(originalY[4]);
                            arrowstart.setY(originalY[5]);
                            title.setY(originalY[6]);
                        }
                        if (start_period == 1) {
                            arrowstart.setAlpha(1f);
                            textstart.setAlpha(1f);
                            pauselayout.setX(-pauselayout.getWidth());
                        } else {
                            textstart.setAlpha(0f);
                            arrowstart.setAlpha(0f);
                        }
                        if (start_period == 1 && settingslayout.getAlpha() == 0f && questlayout.getAlpha() == 0f && retrylayout.getAlpha() == 0f) {
                            settingslayout.setX(-settingslayout.getWidth());
                            questlayout.setX(-questlayout.getWidth());
                            retrylayout.setX(-retrylayout.getWidth());
                            settingslayout.setY(-settingslayout.getHeight());
                            questlayout.setY(-questlayout.getHeight());
                            retrylayout.setY(-retrylayout.getHeight());
                        }
                        if (game_period == 1) {
                            settingslayout.setX(-settingslayout.getWidth());
                            questlayout.setX(-questlayout.getWidth());
                            retrylayout.setX(-retrylayout.getWidth());
                            textstart.setX(-textstart.getWidth());
                            title.setX(-title.getWidth());
                            settingslayout.setY(-settingslayout.getHeight());
                            questlayout.setY(-questlayout.getHeight());
                            retrylayout.setY(-retrylayout.getHeight());
                            textstart.setY(-textstart.getHeight());
                            arrowstart.setY(-arrowstart.getHeight());
                            title.setY(-title.getHeight());
                            int scoreinst = Integer.valueOf(score.getText().toString());
                            int highscoreinst = Integer.valueOf(highscore.getText().toString());
                            if (highscoreinst == 0 && scoreinst == 0 && instructioncnt == 0) {
                                instructiontext.setAlpha(1f);
                                instructionarrow.setAlpha(0.6f);
                                instructionarrow.animate().y(-instructionarrow.getY() - instructionarrow.getHeight() * 2).setDuration(2000);
                                instructioncnt = 1;
                            }
                            if (scoreinst > 0 && scoreinst < 4) {
                                instructioncnt = 0;
                            }
                            if (highscoreinst < 4 && scoreinst == 4 && instructioncnt == 0) {
                                instructionarrow.setY(height_screen / 2 - instructionarrow.getHeight() / 2);
                                instructiontext.setText("Slide Down to Crouch");
                                instructiontext.setAlpha(1f);
                                instructionarrow.setRotation(90);
                                instructionarrow.setAlpha(0.6f);
                                instructionarrow.animate().y(height_screen + instructionarrow.getHeight()).setDuration(2000);
                                instructioncnt = 1;
                            }
                            if (scoreinst > 5 || highscoreinst > 5) {
                                instructiontext.setX(-instructiontext.getWidth());
                                instructionarrow.setX(-instructionarrow.getWidth());
                            }
                        }
                        if (start_period == 1) {
                            timearrow += 100;
                            if (arrowgoingup == 0) {
                                arrowstart.animate().x(textstart.getX() + textstart.getWidth() - arrowstart.getWidth() * 2).setDuration(1000);
                                arrowgoingup = 1;
                            }
                            if (arrowgoingup == 1 && timearrow == 1100) {
                                arrowstart.animate().x(textstart.getX() + arrowstart.getWidth()).setDuration(1000);
                                timearrow = 0;
                                arrowgoingup = 2;
                            }
                            if (arrowgoingup == 2 && timearrow == 1000) {
                                arrowgoingup = 0;
                                timearrow = 0;
                            }
                            if (!backgroundsong.isPlaying()) {
                                backgroundsong.start();
                            }
                            backgroundsong.setVolume(0.5f, 0.5f);
                        } else {
                            backgroundsong.setVolume(0.2f, 0.2f);
                        }

                        if (currow == 1) {
                            questcompleteline.setY(row[4].getY());
                            if (isGoingUp == 0 && questcompleted.getAlpha() == 0f) {
                                questcompleted.setY(row[4].getY() - questcompleted.getHeight());
                            }
                        } else {
                            questcompleteline.setY(row[currow - 1].getY());
                            if (isGoingUp == 0 && questcompleted.getAlpha() == 0f) {
                                questcompleted.setY(row[currow - 1].getY() - questcompleted.getHeight());
                            }
                        }
                        if (questcompleteline.getX() + questcompleteline.getWidth() > 0 && isConfused != 1 && isConfused != 3) {
                            questcompleteline.setX(questcompleteline.getX() + 50);
                            if (questcompleteline.getX() > width_screen) {
                                questcompleteline.setX(-questcompleteline.getWidth());
                            }
                        }
                        if (stopforabit == 1) {
                            if (birdleft.getX() + birdleft.getWidth() > 0) {
                                birdleft.setX(birdleft.getX() - accel);
                                if (birdleft.getX() > width_screen) {
                                    birdleft.setX(-birdleft.getWidth() * 2);
                                    nextbird = 0;
                                }
                            }
                            if (birdright.getX() < width_screen) {
                                birdright.setX(birdright.getX() - accel);
                                if (birdright.getX() + birdright.getWidth() < 0) {
                                    birdright.setX(width_screen + birdright.getWidth() * 1);
                                    nextbird = 0;
                                }
                            }
                            if (isConfused == 1) {
                                questcompleteline.setX(questcompleteline.getX() + 50);
                                if (isGoingUp == 0 && questcompleteline.getX() + questcompleteline.getWidth() > questcompleted.getX() + questcompleted.getWidth()) {
                                    questcompleted.animate().y(height_screen / 4).alpha(1).setDuration(4000);
                                    isGoingUp = 1;
                                }
                                ConfusedAnimation();
                            } else if (isConfused == 3) {
                                questcompleteline.setX(questcompleteline.getX() + 50);
                                if (isGoingUp == 0 && questcompleteline.getX() + questcompleteline.getWidth() > questcompleted.getX() + questcompleted.getWidth()) {
                                    questcompleted.animate().y(height_screen / 4).alpha(1).setDuration(4000);
                                    isGoingUp = 1;
                                }
                            }
                            if (isGoingUp == 1 && questcompleted.getY() + questcompleted.getHeight() <= height_screen / 3) {
                                isGoingUp = 0;
                                isConfused = 4;
                            }
                            if (isConfused == 4) {
                                ConfusedAnimation();
                            }
                            if (isConfused == 2) {
                                isHappy = 1;
                            }
                            if (isHappy == 1) {
                                questwon.start();
                                HappyAnimation();
                            }
                        }
                        if (game_period == 1 && stopforabit == 0) {
                            int cv = QuestCompleted();
                            if (cv != 0 && isQuestDone[cv / 10][cv % 10] == 0) {
                                if (cv % 10 == 1) {
                                    if (cv / 10 == 1) {
                                        quest[1].setText("Reach Score 15");
                                    } else if (cv / 10 == 2) {
                                        quest[2].setText("Survive 5 wave of birds");
                                    } else if (cv / 10 == 3) {
                                        quest[3].setText("Get 10 perfect landings");
                                    }
                                } else if (cv % 10 == 2) {
                                    if (cv / 10 == 1) {
                                        quest[1].setText("Reach Score 35");
                                    } else if (cv / 10 == 2) {
                                        quest[2].setText("Survive 8 wave of birds");
                                    } else if (cv / 10 == 3) {
                                        quest[3].setText("Get 25 perfect landings");
                                    }
                                } else if (cv % 10 == 3) {
                                    if (cv / 10 == 1) {
                                        quest[1].setText("Reach Score 50");
                                    } else if (cv / 10 == 2) {
                                        quest[2].setText("Survive 10 wave of birds");
                                    } else if (cv / 10 == 3) {
                                        quest[3].setText("Get 50 perfect landings");
                                    }
                                } else if (cv % 10 == 4) {
                                    if (cv / 10 == 1) {
                                        quest[1].setText("Reach Score 75");
                                    } else if (cv / 10 == 2) {
                                        quest[2].setText("Survive 20 wave of birds");
                                    } else if (cv / 10 == 3) {
                                        quest[3].setText("Get 100 perfect landings");
                                    }
                                } else if (cv % 10 == 5) {
                                    if (cv / 10 == 1) {
                                        quest[1].setText("Reach Score 100");
                                    } else if (cv / 10 == 2) {
                                        quest[2].setText("Survive 50 wave of birds");
                                    } else if (cv / 10 == 3) {
                                        quest[3].setText("Get 150 perfect landings");
                                    }
                                } else if (cv % 10 == 6) {
                                    if (cv / 10 == 1) {
                                        quest[1].setText("Reach Score 200");
                                    } else if (cv / 10 == 2) {
                                        quest[2].setText("Survive 100 wave of birds");
                                    } else if (cv / 10 == 3) {
                                        quest[3].setText("Get 250 perfect landings");
                                    }
                                } else if (cv % 10 == 7) {
                                    if (cv / 10 == 1) {
                                        quest[1].setText("Reach Score 500");
                                    } else if (cv / 10 == 2) {
                                        quest[2].setText("Survive 200 wave of birds");
                                    } else if (cv / 10 == 3) {
                                        quest[3].setText("Get 500 perfect landings");
                                    }
                                } else if (cv % 10 == 8) {
                                    if (cv / 10 == 1) {
                                        quest[1].setText("Reach Score 1000");
                                    } else if (cv / 10 == 2) {
                                        quest[2].setText("Survive 500 wave of birds");
                                    } else if (cv / 10 == 3) {
                                        quest[3].setText("Get 1000 perfect landings");
                                    }
                                } else if (cv % 10 == 9) {
                                    if (cv / 10 == 1) {
                                        star1.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.greenstar));
                                    } else if (cv / 10 == 2) {
                                        star2.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.greenstar));
                                    } else if (cv / 10 == 3) {
                                        star3.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.greenstar));
                                    }
                                }
                                isConfused = 0;
                                isHappy = 0;
                            }
                            if (cv != 0 && isQuestDone[cv / 10][cv % 10] == 0 && isConfused == 0) {
                                isConfused = 1;
                                stopforabit = 1;
                            }
                            fundal1.setY(fundal.getY() - fundal1.getHeight());
                            fundal2.setY(fundal1.getY() - fundal2.getHeight());
                            fundal3.setY(fundal2.getY() - fundal3.getHeight());
                            if (fundal1.getY() > height_screen) {
                                fundal1.setY(fundal3.getY() - fundal1.getHeight());
                            }
                            if (fundal2.getY() > height_screen) {
                                fundal2.setY(fundal1.getY() - fundal2.getHeight());
                            }
                            if (fundal3.getY() > height_screen) {
                                fundal3.setY(fundal2.getY() - fundal3.getHeight());
                            }
                            birdleft.setY(rio.getY() - birdleft.getHeight() / 2);
                            birdright.setY(rio.getY() - birdright.getHeight() / 2);
                            int scoreforbox = Integer.valueOf(score.getText().toString());
                            System.out.println(boxtime);
                            if(scoreforbox<20)
                            {
                                if(scoreforbox%10==4)
                                {
                                    boxtime=0;
                                }
                                else if(scoreforbox%10==5)
                                {
                                    boxtime=1;
                                }
                            }
                            else if(scoreforbox<40) {
                                if (scoreforbox % 10 == 5) {
                                    boxtime = 0;
                                } else if (scoreforbox % 10 == 8) {
                                    boxtime = 1;
                                }
                            }
                            else
                            {
                                if (scoreforbox % 10 == 2) {
                                    boxtime = 0;
                                } else if (scoreforbox % 10 == 5) {
                                    boxtime = 1;
                                }
                            }
                            if (boxtime == 1) {
                                if (birdleft.getX() + birdleft.getWidth() > 0) {
                                    birdleft.setX(birdleft.getX() - accel);
                                    if (birdleft.getX() > width_screen) {
                                        birdleft.setX(-birdleft.getWidth() * 2);
                                        nextbird = 0;
                                    }
                                }
                                if (birdright.getX() < width_screen) {
                                    birdright.setX(birdright.getX() - accel);
                                    if (birdright.getX() + birdright.getWidth() < 0) {
                                        birdright.setX(width_screen + birdright.getWidth() * 1);
                                        nextbird = 0;
                                    }
                                }
                            }
                            if (boxtime == 0) {
                                if (accel < 0) {
                                    int scoreforanim = Integer.valueOf(score.getText().toString());
                                    BirdAnimation(birdleft, scoreforanim);
                                    birdleft.setX(birdleft.getX() - accel);
                                    if ((birdleft.getX() + birdleft.getWidth() > rio.getX() && birdleft.getX() + birdleft.getWidth() < rio.getX() + rio.getWidth()
                                    ) || (birdleft.getX() < rio.getX() + rio.getWidth() && birdleft.getX() > rio.getX()
                                    ) || (birdleft.getX() < rio.getX() && birdleft.getX() + birdleft.getWidth() > rio.getX() + rio.getWidth())) {
                                        if (slide == 0) {
                                            game_period = 0;
                                            int scoreforretry = Integer.valueOf(score.getText().toString());
                                            int highscoreforretry = Integer.valueOf(highscore.getText().toString());
                                            if (scoreforretry > highscoreforretry) {
                                                highscoreput = scoreforretry;
                                                highscore.setText(String.valueOf(scoreforretry));
                                                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                                editor.putString(TEXTHIGHSCORE, String.valueOf(highscoreput));
                                                editor.apply();
                                            }
                                            if(scoreforretry>=5 && nrofads==0)
                                            {
                                                maybead_period=1;
                                            }
                                            else
                                            {
                                                dead_period=1;
                                                retrylayout.animate().alpha(1);
                                            }
                                            sfall.start();
                                            rio.animate().x(width_screen + rio.getWidth()).rotation(359).setDuration(600);
                                        }
                                    }
                                    if (birdleft.getX() > rio.getX() + rio.getWidth() && nextbird == 0) {
                                        nextbird = 1;
                                        int scoreint = Integer.valueOf(score.getText().toString());
                                        scoreint++;
                                        score.setText(String.valueOf(scoreint));
                                    }
                                    if (birdleft.getX() >= width_screen) {
                                        birdleft.setX(-birdleft.getWidth() * 2);
                                        accel *= -1;
                                        nextbird = 0;
                                    }
                                } else {
                                    int scoreforanim = Integer.valueOf(score.getText().toString());
                                    BirdAnimation(birdright, scoreforanim);
                                    birdright.setX(birdright.getX() - accel);
                                    if ((birdright.getX() < rio.getX() + rio.getWidth() && birdright.getX() > rio.getX()
                                    ) || (birdright.getX() + birdright.getWidth() < rio.getX() + rio.getWidth() && birdright.getX() + birdright.getWidth() > rio.getX()
                                    ) || (birdright.getX() < rio.getX() && birdright.getX() + birdright.getWidth() > rio.getX() + rio.getWidth())) {
                                        if (slide == 0) {
                                            game_period = 0;
                                            int scoreforretry = Integer.valueOf(score.getText().toString());
                                            int highscoreforretry = Integer.valueOf(highscore.getText().toString());
                                            if (scoreforretry > highscoreforretry) {
                                                highscore.setText(String.valueOf(scoreforretry));
                                                highscoreput = scoreforretry;
                                                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                                editor.putString(TEXTHIGHSCORE, String.valueOf(highscoreput));
                                                editor.apply();
                                            }
                                            if(scoreforretry>=5 && nrofads==0)
                                            {
                                                maybead_period=1;
                                            }
                                            else
                                            {
                                                dead_period=1;
                                                retrylayout.animate().alpha(1);
                                            }
                                            sfall.start();
                                            rio.animate().x(width_screen + rio.getWidth()).rotation(359).setDuration(600);
                                        }
                                    }
                                    if (birdright.getX() + birdright.getWidth() < rio.getX() && nextbird == 0) {
                                        nextbird = 1;
                                        int scoreint = Integer.valueOf(score.getText().toString());
                                        scoreint++;
                                        score.setText(String.valueOf(scoreint));
                                    }
                                    if (birdright.getX() + birdright.getWidth() <= 0) {
                                        birdright.setX(width_screen + birdright.getWidth() * 1);
                                        accel *= -1;
                                        nextbird = 0;
                                    }
                                }
                            }
                            score.animate().alpha(1f);
                            scorefinal.setText(score.getText());
                        } else {
                            score.animate().alpha(0f);
                        }
                        if (start_period == 1) {
                            fb.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settingslayout.getAlpha() == 1f) {
                                        Uri uri = Uri.parse("https://www.facebook.com/profile.php?id=100089786570052");
                                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                                        startActivity(intent);
                                    }
                                    return true;
                                }
                            });
                            insta.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settingslayout.getAlpha() == 1f) {
                                        Uri uri = Uri.parse("https://www.instagram.com/atod.arts/");
                                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                                        startActivity(intent);
                                    }
                                    return true;
                                }
                            });
                            yt.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settingslayout.getAlpha() == 1f) {
                                        Uri uri = Uri.parse("https://www.youtube.com/@AtodArts");
                                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                                        startActivity(intent);
                                    }
                                    return true;
                                }
                            });
                            tt.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settingslayout.getAlpha() == 1f) {
                                        Uri uri = Uri.parse("https://www.tiktok.com/@atod.arts");
                                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                                        startActivity(intent);
                                    }
                                    return true;
                                }
                            });
                            patreon.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settingslayout.getAlpha() == 1f) {
                                        Uri uri = Uri.parse("https://www.patreon.com/AtodArts");
                                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                                        startActivity(intent);
                                    }
                                    return true;
                                }
                            });
                            atodsite.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settingslayout.getAlpha() == 1f) {
                                        Uri uri = Uri.parse("https://www.atoddev.com/");
                                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                                        startActivity(intent);
                                    }
                                    return true;
                                }
                            });
                            rateus.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settingslayout.getAlpha() == 1f) {
                                        Uri uri = Uri.parse("https://play.google.com/store/apps/details?id=com.atod.kittyjump");
                                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                                        startActivity(intent);
                                    }
                                    return true;
                                }
                            });
                            share.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settingslayout.getAlpha() == 1f) {
                                        try {
                                            Intent shareIntent = new Intent(Intent.ACTION_SEND);
                                            shareIntent.setType("text/plain");
                                            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Kitty Jump");
                                            String shareMessage= "\nReady, set, bounce! Kitty Jump is calling – are you up for the challenge?\n\n";
                                            shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=com.atod.kittyjump" +"\n\n";
                                            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
                                            startActivity(Intent.createChooser(shareIntent, "choose one"));
                                        } catch(Exception e) {
                                            //e.toString();
                                        }
                                    }
                                    return true;
                                }
                            });
                            settings.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settings.getAlpha() == 1f) {
                                        settingslayout.setX(originalX[1]);
                                        questlayout.setX(originalX[2]);
                                        retrylayout.setX(originalX[3]);
                                        settingslayout.setY(originalY[1]);
                                        questlayout.setY(originalY[2]);
                                        retrylayout.setY(originalY[3]);
                                        back.setAlpha(1f);
                                        settingslayout.setAlpha(1f);
                                        title.setAlpha(0f);
                                        settings.setAlpha(0f);
                                        textstart.setAlpha(0f);
                                        quests.setAlpha(0f);
                                        back2.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.fundalblur));
                                    }
                                    return true;
                                }
                            });
                            quests.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (quests.getAlpha() == 1f) {
                                        settingslayout.setX(originalX[1]);
                                        questlayout.setX(originalX[2]);
                                        retrylayout.setX(originalX[3]);
                                        settingslayout.setY(originalY[1]);
                                        questlayout.setY(originalY[2]);
                                        retrylayout.setY(originalY[3]);
                                        goback.setAlpha(1f);
                                        questlayout.setAlpha(1f);
                                        title.setAlpha(0f);
                                        settings.setAlpha(0f);
                                        textstart.setAlpha(0f);
                                        quests.setAlpha(0f);
                                        back2.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.fundalblur));
                                    }
                                    return true;
                                }
                            });
                            goback.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (goback.getAlpha() == 1f) {
                                        goback.setAlpha(0f);
                                        questlayout.setAlpha(0f);
                                        title.setAlpha(1f);
                                        settings.setAlpha(1f);
                                        textstart.setAlpha(1f);
                                        quests.setAlpha(1f);
                                        back2.setBackgroundResource(0);
                                    }
                                    return true;
                                }
                            });
                            back.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (settingslayout.getAlpha() == 1f) {
                                        settingslayout.setAlpha(0f);
                                        title.setAlpha(1f);
                                        settings.setAlpha(1f);
                                        textstart.setAlpha(1f);
                                        quests.setAlpha(1f);
                                        back2.setBackgroundResource(0);
                                    }
                                    return true;
                                }
                            });
                            fundal.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View view, MotionEvent motionEvent) {
                                    if(stopgame==0) {
                                        if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                            TouchX = motionEvent.getX();
                                        }
                                        if (motionEvent.getActionMasked() == MotionEvent.ACTION_MOVE) {
                                            if (motionEvent.getX() - TouchX > 5 && start_period == 1 && settingslayout.getAlpha() == 0f && questlayout.getAlpha() == 0f) {
                                                start_period = 0;
                                                animate_period = 1;
                                                textstart.animate().alpha(0f);
                                                title.animate().alpha(0f);
                                                quests.animate().alpha(0f);
                                                settings.animate().alpha(0f);
                                            }
                                        }
                                    }
                                    return true;
                                }
                            });
                            fundal1.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent motionEvent) {
                                    if(stopgame==0) {
                                        if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                            TouchX = motionEvent.getX();
                                        }
                                        if (motionEvent.getActionMasked() == MotionEvent.ACTION_MOVE) {
                                            if (motionEvent.getX() - TouchX > 5 && start_period == 1 && settingslayout.getAlpha() == 0f && questlayout.getAlpha() == 0f) {
                                                start_period = 0;
                                                animate_period = 1;
                                                textstart.animate().alpha(0f);
                                                title.animate().alpha(0f);
                                                quests.animate().alpha(0f);
                                                settings.animate().alpha(0f);
                                            }
                                        }
                                    }
                                    return true;
                                }
                            });
                            fundal2.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent motionEvent) {
                                    if(stopgame==0) {
                                        if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                            TouchX = motionEvent.getX();
                                        }
                                        if (motionEvent.getActionMasked() == MotionEvent.ACTION_MOVE) {
                                            if (motionEvent.getX() - TouchX > 5 && start_period == 1 && settingslayout.getAlpha() == 0f && questlayout.getAlpha() == 0f) {
                                                start_period = 0;
                                                animate_period = 1;
                                                textstart.animate().alpha(0f);
                                                title.animate().alpha(0f);
                                                quests.animate().alpha(0f);
                                                settings.animate().alpha(0f);
                                            }
                                        }
                                    }
                                    return true;
                                }
                            });
                            fundal3.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent motionEvent) {
                                    if(stopgame==0) {
                                        if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                            TouchX = motionEvent.getX();
                                        }
                                        if (motionEvent.getActionMasked() == MotionEvent.ACTION_MOVE) {
                                            if (motionEvent.getX() - TouchX > 5 && start_period == 1 && settingslayout.getAlpha() == 0f && questlayout.getAlpha() == 0f) {
                                                start_period = 0;
                                                animate_period = 1;
                                                textstart.animate().alpha(0f);
                                                title.animate().alpha(0f);
                                                quests.animate().alpha(0f);
                                                settings.animate().alpha(0f);
                                            }
                                        }
                                    }
                                    return true;
                                }
                            });
                        } else if (animate_period == 1) {
                            if (walkplayer == 0) {
                                rio.animate().x(width_screen / 2 - rio.getWidth() / 2).setDuration(2000);
                                if (!sfootsteps.isPlaying()) {
                                    sfootsteps.start();
                                }
                                sfootsteps.setVolume(1f, 1f);
                                walkplayer = 1;
                            } else if (walkplayer == 1) {
                                sfootsteps.setVolume(0f, 0f);
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk2));
                                walkplayer = 2;
                            } else if (walkplayer == 2) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk3));
                                walkplayer = 3;
                            } else if (walkplayer == 3) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk4));
                                walkplayer = 4;
                            } else if (walkplayer == 4) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk5));
                                walkplayer = 5;
                            } else if (walkplayer == 5) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk6));
                                walkplayer = 6;
                            } else if (walkplayer == 6) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk7));
                                walkplayer = 7;
                            } else if (walkplayer == 7) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk8));
                                walkplayer = 8;
                            } else if (walkplayer == 8) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk1));
                                walkplayer = 9;
                            } else if (walkplayer == 9) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk2));
                                walkplayer = 10;
                            } else if (walkplayer == 10) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk3));
                                walkplayer = 11;
                            } else if (walkplayer == 11) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk4));
                                walkplayer = 12;
                            } else if (walkplayer == 12) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk5));
                                walkplayer = 13;
                            } else if (walkplayer == 13) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk6));
                                walkplayer = 14;
                            } else if (walkplayer == 14) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk7));
                                walkplayer = 15;
                            } else if (walkplayer == 15) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.catwalk8));
                                walkplayer = 16;
                            } else if (walkplayer == 16) {
                                rio.getLayoutParams().width = (int) DpToPx(78);
                                rio.requestLayout();
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.cat1));
                                walkplayer = 0;
                                animate_period = 0;
                                game_period = 1;
                            }
                        } else if (game_period == 1 && stopforabit == 0) {
                            if (questcompleteline.getX() > width_screen) {
                                questcompleteline.setX(-questcompleteline.getWidth());
                            }
                            if (jump == 1) {
                                JumpingAnimation();
                            } else if (slide == 0) {
                                rio.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.cat1));
                            }
                            if (variable == 0) {
                                originalrioY = rio.getY();
                                originalrioX = rio.getX();
                                originalrowXimpar = row[1].getX();
                                originalrowYimpar = row[1].getY();
                                originalrowXpar = row[2].getX();
                                originalrowYpar = row[2].getY();
                                variable = 1;
                            } else {
                                fundal.setOnTouchListener(new View.OnTouchListener() {
                                    @Override
                                    public boolean onTouch(View view, MotionEvent motionEvent) {
                                        if (rio.getAlpha() == 1f && game_period == 1 && stopgame==0) {
                                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                                TouchY = motionEvent.getY();
                                                maybeslide = 1;
                                            }
                                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_MOVE) {
                                                if (motionEvent.getY() - TouchY < -10) {
                                                    if (intermission == 0 && jump == 0) {
                                                        if (!sjump1.isPlaying()) {
                                                            sjump1.start();
                                                        } else if (!sjump2.isPlaying()) {
                                                            sjump2.start();
                                                        } else if (!sjump3.isPlaying()) {
                                                            sjump3.start();
                                                        }
                                                        TouchY = motionEvent.getY();
                                                        jump = 1;
                                                        notfinished = 1;
                                                    }
                                                }
                                                if (motionEvent.getY() - TouchY > 10) {
                                                    if (intermission == 0) {
                                                        TouchY = motionEvent.getY();
                                                        slide = 1;
                                                    }
                                                }
                                            }

                                        }
                                        return true;
                                    }
                                });
                                fundal1.setOnTouchListener(new View.OnTouchListener() {
                                    @Override
                                    public boolean onTouch(View view, MotionEvent motionEvent) {
                                        if (rio.getAlpha() == 1f && game_period == 1 && stopgame==0) {
                                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                                TouchY = motionEvent.getY();
                                                maybeslide = 1;
                                            }
                                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_MOVE) {
                                                if (motionEvent.getY() - TouchY < -10) {
                                                    if (intermission == 0 && jump == 0) {
                                                        if (!sjump1.isPlaying()) {
                                                            sjump1.start();
                                                        } else if (!sjump2.isPlaying()) {
                                                            sjump2.start();
                                                        } else if (!sjump3.isPlaying()) {
                                                            sjump3.start();
                                                        }
                                                        TouchY = motionEvent.getY();
                                                        jump = 1;
                                                        notfinished = 1;
                                                    }
                                                }
                                                if (motionEvent.getY() - TouchY > 10) {
                                                    if (intermission == 0) {
                                                        TouchY = motionEvent.getY();
                                                        slide = 1;
                                                    }
                                                }
                                            }

                                        }
                                        return true;
                                    }
                                });
                                fundal2.setOnTouchListener(new View.OnTouchListener() {
                                    @Override
                                    public boolean onTouch(View view, MotionEvent motionEvent) {
                                        if (rio.getAlpha() == 1f && game_period == 1 && stopgame==0) {
                                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                                TouchY = motionEvent.getY();
                                                maybeslide = 1;
                                            }
                                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_MOVE) {
                                                if (motionEvent.getY() - TouchY < -10) {
                                                    if (intermission == 0 && jump == 0) {
                                                        if (!sjump1.isPlaying()) {
                                                            sjump1.start();
                                                        } else if (!sjump2.isPlaying()) {
                                                            sjump2.start();
                                                        } else if (!sjump3.isPlaying()) {
                                                            sjump3.start();
                                                        }
                                                        TouchY = motionEvent.getY();
                                                        jump = 1;
                                                        notfinished = 1;
                                                    }
                                                }
                                                if (motionEvent.getY() - TouchY > 10) {
                                                    if (intermission == 0) {
                                                        TouchY = motionEvent.getY();
                                                        slide = 1;
                                                    }
                                                }
                                            }

                                        }
                                        return true;
                                    }
                                });
                                fundal3.setOnTouchListener(new View.OnTouchListener() {
                                    @Override
                                    public boolean onTouch(View view, MotionEvent motionEvent) {
                                        if (rio.getAlpha() == 1f && game_period == 1 && stopgame==0) {
                                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                                TouchY = motionEvent.getY();
                                                maybeslide = 1;
                                            }
                                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_MOVE) {
                                                if (motionEvent.getY() - TouchY < -10) {
                                                    if (intermission == 0 && jump == 0) {
                                                        if (!sjump1.isPlaying()) {
                                                            sjump1.start();
                                                        } else if (!sjump2.isPlaying()) {
                                                            sjump2.start();
                                                        } else if (!sjump3.isPlaying()) {
                                                            sjump3.start();
                                                        }
                                                        TouchY = motionEvent.getY();
                                                        jump = 1;
                                                        notfinished = 1;
                                                    }
                                                }
                                                if (motionEvent.getY() - TouchY > 10) {
                                                    if (intermission == 0) {
                                                        TouchY = motionEvent.getY();
                                                        slide = 1;
                                                    }
                                                }
                                            }

                                        }
                                        return true;
                                    }
                                });

                                pausebut.setOnTouchListener(new View.OnTouchListener() {
                                    @Override
                                    public boolean onTouch(View v, MotionEvent event) {
                                        if (pausebut.getAlpha() == 1f) {
                                            pausebut.setAlpha(0.5f);
                                            rio.setAlpha(0.5f);
                                            row[1].setAlpha(0.5f);
                                            row[2].setAlpha(0.5f);
                                            row[3].setAlpha(0.5f);
                                            row[4].setAlpha(0.5f);
                                            birdleft.setAlpha(0.5f);
                                            birdright.setAlpha(0.5f);
                                            pauselayout.setX(originalX[7]);
                                            pauselayout.setAlpha(1f);
                                            stopgame=1;
                                        }
                                        return true;
                                    }
                                });
                                restartpause.setOnTouchListener(new View.OnTouchListener() {
                                    @Override
                                    public boolean onTouch(View v, MotionEvent event) {
                                        if (pauselayout.getAlpha() == 1f) {
                                            stopgame=0;
                                            pauselayout.setAlpha(0f);
                                            pauselayout.setX(-pauselayout.getX());
                                            pausebut.setAlpha(1f);
                                            rio.setAlpha(1f);
                                            row[1].setAlpha(1f);
                                            row[2].setAlpha(1f);
                                            row[3].setAlpha(1f);
                                            row[4].setAlpha(1f);
                                            birdleft.setAlpha(1f);
                                            birdright.setAlpha(1f);
                                            Reinitializeaza();
                                        }
                                        return true;
                                    }
                                });
                                continuepause.setOnTouchListener(new View.OnTouchListener() {
                                    @Override
                                    public boolean onTouch(View v, MotionEvent event) {
                                        if (pauselayout.getAlpha() == 1f) {
                                            stopgame=0;
                                            pauselayout.setAlpha(0f);
                                            pauselayout.setX(-pauselayout.getX());
                                            pausebut.setAlpha(1f);
                                            rio.setAlpha(1f);
                                            row[1].setAlpha(1f);
                                            row[2].setAlpha(1f);
                                            row[3].setAlpha(1f);
                                            row[4].setAlpha(1f);
                                            birdleft.setAlpha(1f);
                                            birdright.setAlpha(1f);
                                        }
                                        return true;
                                    }
                                });
                                push.setOnTouchListener(new View.OnTouchListener() {
                                    @Override
                                    public boolean onTouch(View v, MotionEvent event) {
                                        if (event.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                            if (push.getAlpha() == 1f && game_period == 1) {
                                                if (RowTouchRio() == 1) {
                                                    pushedRow[currow] = 1;
                                                    //row[currow].setX(-row[currow].getWidth()*2);
                                                    row[currow].animate().x(-row[currow].getWidth() * 2).setDuration(600);
                                                    pushed = 1;
                                                    accel *= -1;
                                                } else if (RowTouchRio() == 2) {
                                                    pushedRow[currow] = 1;
                                                    // row[currow].setX(width_screen+row[currow].getWidth());
                                                    row[currow].animate().x(width_screen + row[currow].getWidth()).setDuration(600);
                                                    pushed = 1;
                                                    accel *= -1;
                                                }
                                            }
                                        }
                                        return true;
                                    }
                                });
                                for (int i = 1; i <= 4; ++i) {
                                    if (stopMoving[i] == 1 && pushedRow[i] == 0) {
                                        nrofnot++;
                                    }
                                }
                                if (nrofnot == 4) {
                                    for (int i = 1; i <= 4; ++i) {
                                        if (stopMoving[i] == 1 && maxi < row[i].getY()) {
                                            controw = i;
                                            maxi = row[i].getY();
                                        }
                                    }
                                    if (controw % 2 == 0) {
                                        row[controw].setX(originalrowXpar);
                                        row[controw].setY(originalrowYpar);
                                        stopMoving[controw] = 0;
                                    } else {
                                        row[controw].setX(originalrowXimpar);
                                        row[controw].setY(originalrowYimpar);
                                        stopMoving[controw] = 0;
                                    }
                                    nrofnot = 0;
                                    maxi = -1;
                                } else {
                                    maxi = -1;
                                    nrofnot = 0;
                                }
                                if (pushed == 1) {
                                    if (currow % 2 == 0) {
                                        if (row[currow].getX() < -row[currow].getWidth()) {
                                            if (currow == 4) {
                                                currow = 1;
                                            } else {
                                                currow++;
                                            }
                                            pushed = 0;
                                        }
                                    } else {
                                        if (row[currow].getX() > width_screen) {
                                            if (currow == 4) {
                                                currow = 1;
                                            } else {
                                                currow++;
                                            }
                                            pushed = 0;
                                        }
                                    }
                                } else if (intermission == 1) {
                                    intermission = 2;
                                    intermissionY = rio.getY() + row[1].getHeight();
                                    fundal.animate().y(fundal.getY() + row[1].getHeight() / 2).setDuration(300);
                                    fundal1.animate().y(fundal1.getY() + row[1].getHeight() / 2).setDuration(300);
                                    fundal2.animate().y(fundal2.getY() + row[1].getHeight() / 2).setDuration(300);
                                    fundal3.animate().y(fundal3.getY() + row[1].getHeight() / 2).setDuration(300);
                                    rio.animate().y(rio.getY() + row[1].getHeight()).setDuration(300);
                                    for (int i = 1; i <= 4; ++i) {
                                        if (row[i].getX() > 0 && row[i].getX() + row[i].getWidth() < width_screen) {
                                            row[i].animate().y(row[i].getY() + row[i].getHeight()).setDuration(300);
                                        }
                                    }
                                } else if (intermission == 2) {
                                    if (rio.getY() == intermissionY) {
                                        intermission = 0;
                                    }
                                } else if (intermission != 2) {
                                    if (currow % 2 == 1) {
                                        if (row[currow].getX() < rio.getX() + rio.getWidth() / 2 + rio.getWidth() / 5 && rio.getY() + rio.getHeight() > row[currow].getY()) {
                                            game_period = 0;
                                            int scoreforretry = Integer.valueOf(score.getText().toString());
                                            int highscoreforretry = Integer.valueOf(highscore.getText().toString());
                                            if (scoreforretry > highscoreforretry) {
                                                highscore.setText(String.valueOf(scoreforretry));
                                                highscoreput = scoreforretry;
                                                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                                editor.putString(TEXTHIGHSCORE, String.valueOf(highscoreput));
                                                editor.apply();
                                            }
                                            if(scoreforretry>=5 && nrofads==0)
                                            {
                                                maybead_period=1;
                                            }
                                            else
                                            {
                                                dead_period=1;
                                                retrylayout.animate().alpha(1);
                                            }
                                            sfall.start();
                                            rio.animate().x(-rio.getWidth() * 2).rotation(359).setDuration(600);
                                        }
                                    } else {
                                        if (row[currow].getX() + row[currow].getWidth() > rio.getX() + rio.getWidth() / 2 - rio.getWidth() / 5 && rio.getY() + rio.getHeight() > row[currow].getY()) {
                                            game_period = 0;
                                            int scoreforretry = Integer.valueOf(score.getText().toString());
                                            int highscoreforretry = Integer.valueOf(highscore.getText().toString());
                                            if (scoreforretry > highscoreforretry) {
                                                highscore.setText(String.valueOf(scoreforretry));
                                                highscoreput = scoreforretry;
                                                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE);
                                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                                editor.putString(TEXTHIGHSCORE, String.valueOf(highscoreput));
                                                editor.apply();
                                            }
                                            if(scoreforretry>=5 && nrofads==0)
                                            {
                                                maybead_period=1;
                                            }
                                            else
                                            {
                                                dead_period=1;
                                                retrylayout.animate().alpha(1);
                                            }
                                            sfall.start();
                                            rio.animate().x(width_screen + rio.getWidth()).rotation(359).setDuration(600);
                                        }
                                    }
                                    if (stopMoving[currow] == 0) {
                                        if (boxtime == 1) {
                                            pushedRow[currow] = 0;
                                            if (currow % 2 == 1) {
                                                if (row[currow].getX() - accel > rio.getX() - row[currow].getWidth() / 2 + rio.getWidth() / 2) {
                                                    if (abs(rio.getX() - row[currow].getWidth() / 2 + rio.getWidth() / 2 - row[currow].getX()) > abs(rio.getX() - row[currow].getWidth() / 2 + rio.getWidth() / 2 - row[currow].getX() + accel)) {
                                                        row[currow].setX(row[currow].getX() - accel);
                                                    }
                                                } else {
                                                    row[currow].setX(rio.getX() - row[currow].getWidth() / 2 + rio.getWidth() / 2);
                                                    if (!tilessame.isPlaying()) {
                                                        tilessame.start();
                                                    } else if (!tilessame2.isPlaying()) {
                                                        tilessame2.start();
                                                    } else if (!tilessame3.isPlaying()) {
                                                        tilessame3.start();
                                                    } else if (!tilessame4.isPlaying()) {
                                                        tilessame4.start();
                                                    } else if (!tilessame5.isPlaying()) {
                                                        tilessame5.start();
                                                    }
                                                }
                                            } else {
                                                if (row[currow].getX() + row[currow].getWidth() - accel < rio.getX() + rio.getWidth() + row[currow].getWidth() / 2 - rio.getWidth() / 2) {
                                                    if (abs(rio.getX() + rio.getWidth() + row[currow].getWidth() / 2 - rio.getWidth() / 2 - row[currow].getX()) > abs(rio.getX() + rio.getWidth() + row[currow].getWidth() / 2 - rio.getWidth() / 2 - row[currow].getX() + accel)) {
                                                        row[currow].setX(row[currow].getX() - accel);
                                                    }
                                                } else {
                                                    row[currow].setX(rio.getX() - row[currow].getWidth() / 2 + rio.getWidth() / 2);
                                                    if (!tilessame.isPlaying()) {
                                                        tilessame.start();
                                                    } else if (!tilessame2.isPlaying()) {
                                                        tilessame2.start();
                                                    } else if (!tilessame3.isPlaying()) {
                                                        tilessame3.start();
                                                    } else if (!tilessame4.isPlaying()) {
                                                        tilessame4.start();
                                                    } else if (!tilessame5.isPlaying()) {
                                                        tilessame5.start();
                                                    }
                                                }
                                            }

                                            if (rio.getY() == originalrioY && jump == 0) {

                                            }
                                        }
                                    }
                                    if (slide == 1) {
                                        GoDownAnimation();
                                    }
                                    if (jump == 1 && intermission == 0) {
                                        rio.setY(rio.getY() - gravity);
                                        gravity -= gravityconst;
                                        if (gravity == 0) // rio a scazut pana aici cam 200
                                        {
                                            gravityconst = 50;//
                                        }
                                        //-100 -200 -300 -400 -500
                                        if (currow % 2 == 1) {
                                            if (row[currow].getX() < rio.getX() + rio.getWidth() / 2 - rio.getWidth() / 5 && rio.getY() - gravity + rio.getHeight() > row[currow].getY() && row[currow].getX() + row[currow].getWidth() > rio.getX() + rio.getWidth() / 2 + rio.getWidth() / 5) {
                                                rio.setY(row[currow].getY() - rio.getHeight());
                                                instructiontext.setAlpha(0f);
                                                instructionarrow.setAlpha(0f);
                                                if (row[currow].getX() == rio.getX() - row[currow].getWidth() / 2 + rio.getWidth() / 2) {
                                                    perfectlanding++;
                                                    String aux2 = String.valueOf("Perfect X");
                                                    String aux = String.valueOf(perfectlanding);
                                                    String aux3=aux2+aux;
                                                    perfect1.setText(aux3);
                                                    perfect1.setAlpha(1);
                                                    perfect1.setY(rio.getY()-perfect1.getHeight()-perfect1.getHeight()/2);
                                                    perfect1.setX(rio.getX()+rio.getWidth()/2-perfect1.getWidth()/2);
                                                    animateperfect=1;
                                                } else {
                                                    perfectlanding = 0;
                                                }
                                                if (!sland1.isPlaying()) {
                                                    sland1.start();
                                                } else if (!sland2.isPlaying()) {
                                                    sland2.start();
                                                } else if (!sland3.isPlaying()) {
                                                    sland3.start();
                                                } else if (!sland4.isPlaying()) {
                                                    sland4.start();
                                                }
                                                jump = 0;
                                        /*
                                        if(row[currow].getX()>rio.getX())
                                        {
                                            row[currow].setX(rio.getX());
                                        }

                                         */
                                                stopMoving[currow] = 1;
                                                if (accel < 115 && accel > 0) {
                                                    accel++;
                                                } else if (accel > -115 && accel < 0) {
                                                    accel--;
                                                }
                                                int scoreint = Integer.valueOf(score.getText().toString());
                                                scoreint++;
                                                score.setText(String.valueOf(scoreint));
                                                nrofup++;
                                                if (currow == 1) {
                                                    if (row[currow].getX() == row[4].getX()) {
                                                        currstreak++;
                                                    } else {
                                                        currstreak = 0;
                                                    }
                                                } else {
                                                    if (row[currow].getX() == row[currow - 1].getX()) {
                                                        currstreak++;
                                                    } else {
                                                        currstreak = 0;
                                                    }
                                                }
                                                if (currow == 4) {
                                                    currow = 1;
                                                } else {
                                                    currow++;
                                                }
                                                accel *= -1;
                                                gravity = 200;
                                                gravityconst = 100;
                                                intermission = 1;
                                            } else {
                                                if (gravity == -200) {
                                                    gravity = 200;
                                                    gravityconst = 100;
                                                    jump = 0;
                                                }
                                            }
                                        } else {
                                            if (row[currow].getX() + row[currow].getWidth() > rio.getX() + rio.getWidth() / 2 + rio.getWidth() / 5 && rio.getY() - gravity + rio.getHeight() > row[currow].getY() && row[currow].getX() < rio.getX() + rio.getWidth() / 2 - rio.getWidth() / 5) {
                                                if (accel < 100 && accel > 0) {
                                                    accel++;
                                                } else if (accel > -100 && accel < 0) {
                                                    accel--;
                                                }
                                                int scoreint = Integer.valueOf(score.getText().toString());
                                                scoreint++;
                                                score.setText(String.valueOf(scoreint));
                                                nrofup++;
                                                rio.setY(row[currow].getY() - rio.getHeight());
                                                instructiontext.setAlpha(0f);
                                                instructionarrow.setAlpha(0f);
                                                if (row[currow].getX() == rio.getX() - row[currow].getWidth() / 2 + rio.getWidth() / 2) {
                                                    perfectlanding++;
                                                    String aux2 = String.valueOf("Perfect X");
                                                    String aux = String.valueOf(perfectlanding);
                                                    String aux3=aux2+aux;
                                                    perfect1.setText(aux3);
                                                    perfect1.setAlpha(1);
                                                    animateperfect=1;
                                                    perfect1.setY(rio.getY()-perfect1.getHeight()-perfect1.getHeight()/2);
                                                    perfect1.setX(rio.getX()+rio.getWidth()/2-perfect1.getWidth()/2);
                                                } else {
                                                    perfectlanding = 0;
                                                }
                                                if (!sland1.isPlaying()) {
                                                    sland1.start();
                                                } else if (!sland2.isPlaying()) {
                                                    sland2.start();
                                                } else if (!sland3.isPlaying()) {
                                                    sland3.start();
                                                } else if (!sland4.isPlaying()) {
                                                    sland4.start();
                                                }
                                                jump = 0;
                                        /*
                                        if(row[currow].getX()+row[currow].getWidth()<rio.getX()+rio.getWidth())
                                        {
                                            row[currow].setX(rio.getX()+rio.getWidth()-row[currow].getWidth());
                                        }

                                         */
                                                stopMoving[currow] = 1;
                                                if (currow == 1) {
                                                    if (row[currow].getX() == row[4].getX()) {
                                                        currstreak++;
                                                    } else {
                                                        currstreak = 0;
                                                    }
                                                } else {
                                                    if (row[currow].getX() == row[currow - 1].getX()) {
                                                        currstreak++;
                                                    } else {
                                                        currstreak = 0;
                                                    }
                                                }
                                                if (currow == 4) {
                                                    currow = 1;
                                                } else {
                                                    currow++;
                                                }
                                                accel *= -1;
                                                gravity = 200;
                                                gravityconst = 100;
                                                intermission = 1;
                                            } else {
                                                if (gravity == -200) {
                                                    gravity = 200;
                                                    gravityconst = 100;
                                                    jump = 0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        else if(maybead_period==1)
                        {
                            if (birdleft.getX() + birdleft.getWidth() > 0) {
                                birdleft.setX(birdleft.getX() - accel);
                                if (birdleft.getX() > width_screen) {
                                    birdleft.setX(-birdleft.getWidth() * 2);
                                    nextbird = 0;
                                }
                            }
                            if (birdright.getX() < width_screen) {
                                birdright.setX(birdright.getX() - accel);
                                if (birdright.getX() + birdright.getWidth() < 0) {
                                    birdright.setX(width_screen + birdright.getWidth() * 1);
                                    nextbird = 0;
                                }
                            }
                            revivelayout.setAlpha(1f);
                            revivelayout.setY(height_screen/2-revivelayout.getHeight()/2);
                            showrewarded.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if(revivelayout.getAlpha()==1f)
                                    {
                                        /*
                                        RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration()
                                                .toBuilder()
                                                .setTagForChildDirectedTreatment(TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
                                                .setMaxAdContentRating(MAX_AD_CONTENT_RATING_G)
                                                .build();
                                        MobileAds.setRequestConfiguration(requestConfiguration);
                                        if(rewardedAd!=null) {
                                            rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                                @Override
                                                public void onAdClicked() {
                                                    // Called when a click is recorded for an ad.
                                                    Log.d(TAG, "Ad was clicked.");
                                                }

                                                @Override
                                                public void onAdDismissedFullScreenContent() {
                                                    // Called when ad is dismissed.
                                                    // Set the ad reference to null so you don't show the ad a second time.
                                                    Log.d(TAG, "Ad dismissed fullscreen content.");
                                                    rewardedAd = null;
                                                }

                                                @Override
                                                public void onAdFailedToShowFullScreenContent(AdError adError) {
                                                    // Called when ad fails to show.
                                                    Log.e(TAG, "Ad failed to show fullscreen content.");
                                                    rewardedAd = null;
                                                }

                                                @Override
                                                public void onAdImpression() {
                                                    // Called when an impression is recorded for an ad.
                                                    Log.d(TAG, "Ad recorded an impression.");
                                                }

                                                @Override
                                                public void onAdShowedFullScreenContent() {
                                                    // Called when ad is shown.
                                                    Log.d(TAG, "Ad showed fullscreen content.");
                                                }
                                            });

                                         */
                                        }
                                    /*
                                        loadRewardedAd();
                                        if (rewardedAd != null) {
                                            Activity activityContext = MainActivity.this;
                                            rewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
                                                @Override
                                                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
                                                    // Handle the reward.
                                                    Log.d(TAG, "The user earned the reward.");
                                                    int rewardAmount = rewardItem.getAmount();
                                                    String rewardType = rewardItem.getType();
                                                    maybead_period=0;
                                                    game_period=1;
                                                    revivelayout.setAlpha(0f);
                                                    nrofads=1;
                                                    rio.setX(width_screen/2-rio.getWidth()/2);
                                                    if(boxtime==1)
                                                    {
                                                        if(currow%2==1)
                                                        {
                                                            row[currow].setX(width_screen);
                                                        }
                                                        else
                                                        {
                                                            row[currow].setX(-row[currow].getWidth());
                                                        }
                                                    }
                                                    else
                                                    {
                                                        if(accel<0)
                                                        {
                                                            birdleft.setX(-birdleft.getWidth());
                                                        }
                                                        else
                                                        {
                                                            birdright.setX(width_screen);
                                                        }
                                                    }
                                                    pausebut.setAlpha(0.5f);
                                                    rio.setAlpha(0.5f);
                                                    row[1].setAlpha(0.5f);
                                                    row[2].setAlpha(0.5f);
                                                    row[3].setAlpha(0.5f);
                                                    row[4].setAlpha(0.5f);
                                                    birdleft.setAlpha(0.5f);
                                                    birdright.setAlpha(0.5f);
                                                    pauselayout.setX(originalX[7]);
                                                    pauselayout.setAlpha(1f);
                                                    stopgame=1;
                                                }
                                            });
                                        } else {
                                            Log.d(TAG, "The rewarded ad wasn't ready yet.");

                                        }


                                    }

                                     */
                                    return true;
                                }
                            });
                            nothx.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if(revivelayout.getAlpha()==1f)
                                    {
                                        maybead_period=0;
                                        dead_period=1;
                                        retrylayout.animate().alpha(1);
                                        revivelayout.setAlpha(0f);
                                    }
                                    return true;
                                }
                            });
                        }
                        else if (dead_period == 1) {
                            nroftimesdead++;
                            if(nroftimesdead%6==0 && interstitialok==0)
                            {
                                /*
                                interstitialok=1;
                                RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration()
                                        .toBuilder()
                                        .setTagForChildDirectedTreatment(TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
                                        .setMaxAdContentRating(MAX_AD_CONTENT_RATING_G)
                                        .build();
                                MobileAds.setRequestConfiguration(requestConfiguration);
                                if(interstitialAd!=null) {
                                    interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                        @Override
                                        public void onAdClicked() {
                                            // Called when a click is recorded for an ad.
                                            Log.d(TAG, "Ad was clicked.");
                                        }

                                        @Override
                                        public void onAdDismissedFullScreenContent() {
                                            // Called when ad is dismissed.
                                            // Set the ad reference to null so you don't show the ad a second time.
                                            Log.d(TAG, "Ad dismissed fullscreen content.");
                                            interstitialAd = null;
                                        }

                                        @Override
                                        public void onAdFailedToShowFullScreenContent(AdError adError) {
                                            // Called when ad fails to show.
                                            Log.e(TAG, "Ad failed to show fullscreen content.");
                                            interstitialAd = null;
                                        }

                                        @Override
                                        public void onAdImpression() {
                                            // Called when an impression is recorded for an ad.
                                            Log.d(TAG, "Ad recorded an impression.");
                                        }

                                        @Override
                                        public void onAdShowedFullScreenContent() {
                                            // Called when ad is shown.
                                            Log.d(TAG, "Ad showed fullscreen content.");
                                        }
                                    });
                                }
                                loadInterstitialAd();
                                if (interstitialAd != null) {
                                    Activity activityContext = MainActivity.this;
                                    interstitialAd.show(activityContext);
                                } else {
                                    Log.d("TAG", "The interstitial ad wasn't ready yet.");
                                }

                                 */
                            }
                            nrofads=0;
                            if (birdleft.getX() + birdleft.getWidth() > 0) {
                                birdleft.setX(birdleft.getX() - accel);
                                if (birdleft.getX() > width_screen) {
                                    birdleft.setX(-birdleft.getWidth() * 2);
                                    nextbird = 0;
                                }
                            }
                            if (birdright.getX() < width_screen) {
                                birdright.setX(birdright.getX() - accel);
                                if (birdright.getX() + birdright.getWidth() < 0) {
                                    birdright.setX(width_screen + birdright.getWidth() * 1);
                                    nextbird = 0;
                                }
                            }
                            instructionarrow.setAlpha(0f);
                            instructioncnt = 0;
                            instructiontext.setAlpha(0f);
                            gobackbutton.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (gobackbutton.getAlpha() > 0.5f) {
                                        interstitialok=0;
                                        dead_period = 0;
                                        game_period = 0;
                                        animate_period = 0;
                                        title.setAlpha(1f);
                                        textstart.setAlpha(1f);
                                        settings.setAlpha(1f);
                                        quests.setAlpha(1f);
                                        arrowstart.setAlpha(1f);
                                        retrylayout.setAlpha(0f);
                                        ReinitializeazaMenu();
                                    }
                                    return true;
                                }
                            });
                            retry.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (retrylayout.getAlpha() > 0.5f) {
                                        interstitialok=0;
                                        retrylayout.setAlpha(0f);
                                        dead_period = 0;
                                        perfect1.setAlpha(0f);
                                        Reinitializeaza();
                                    }
                                    return true;
                                }
                            });
                        }
                    }
                }
            }
        }, delay);
    }
}
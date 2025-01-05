package main;

import java.awt.event.*;
import java.security.Key;

public class InputsHandler implements KeyListener, MouseListener, MouseWheelListener {

    public boolean UpPressed, RightPressed, DownPressed, LeftPressed, canMove = false;
    public boolean leftClicked,rightClicked,firstLeftClick,firstRightClick;
    public boolean setGroup1, setGroup2, setGroup3, setGroup4 = false;
    public boolean wheelUp,wheelDown = false;
    public boolean showRecapitulatif = false;
    public boolean showHelp = false;
    public boolean deleteGroup = false;

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

        int code= e.getKeyCode();

        if(code==KeyEvent.VK_I){
            showRecapitulatif=true;
        }
        
        if (code == KeyEvent.VK_SHIFT) {
            deleteGroup = true;
        }

        if (code == KeyEvent.VK_CONTROL) {
            showHelp = true;
        }

        if(code==KeyEvent.VK_Z){ // Z
            UpPressed=true;
            canMove=true;
        }
        else if(code==KeyEvent.VK_D){ // D
            RightPressed=true;
            canMove=true;
        }
        else if(code==KeyEvent.VK_S){ // S
            DownPressed=true;
            canMove=true;
        }
        else if(code==KeyEvent.VK_Q){ // Q
            LeftPressed=true;
            canMove=true;
        }
        else if(code==KeyEvent.VK_1){ //
            System.out.println("1 pressed");
            setGroup1=true;
            setGroup2=false;
            setGroup3=false;
            setGroup4=false;
        }
        else if(code==KeyEvent.VK_2){ //
            setGroup1=false;
            setGroup2=true;
            setGroup3=false;
            setGroup4=false;
        }
        else if(code==KeyEvent.VK_3){ //
            setGroup1=false;
            setGroup2=false;
            setGroup3=true;
            setGroup4=false;
        }
        else if(code==KeyEvent.VK_4){ //
            setGroup1=false;
            setGroup2=false;
            setGroup3=false;
            setGroup4=true;
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {

        int code= e.getKeyCode();

        if(code==KeyEvent.VK_I){
            showRecapitulatif=false;
        }
        if (code == KeyEvent.VK_CONTROL) {
            showHelp = false;
        }
        if (code == KeyEvent.VK_SHIFT) {
            deleteGroup = false;
        }

        if(code==KeyEvent.VK_Z){
            UpPressed=false;
        }
        else if(code==KeyEvent.VK_D){
            RightPressed=false;
        }
        else if(code==KeyEvent.VK_S){
            DownPressed=false;
        }
        else if(code==KeyEvent.VK_Q){
            LeftPressed=false;
        }
        else if(code== KeyEvent.VK_1 ||code== KeyEvent.VK_2 ||code== KeyEvent.VK_3 ||code== KeyEvent.VK_4 ){
            setGroup1=false;
            setGroup2=false;
            setGroup3=false;
            setGroup4=false;
        }

    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

        if(!showRecapitulatif){

            int button = e.getButton();
            if(button==1){
                leftClicked=true;
                firstLeftClick=true;
            }
            else if(button==3){
                rightClicked=true;
                firstRightClick=true;
            }

        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        int button = e.getButton();
        if(button==1)leftClicked=false;
        else if(button==3)rightClicked=false;
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        System.out.println("a");
        if (e.getWheelRotation() < 0) {
            wheelDown=false;
            wheelUp=true;
        } else {
            wheelDown=true;
            wheelUp=false;
        }
    }
}

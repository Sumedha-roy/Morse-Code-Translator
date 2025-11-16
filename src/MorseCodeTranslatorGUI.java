import javax.sound.sampled.LineUnavailableException;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

//key listener is used here s o that I can listen to key presses (typing)
public class MorseCodeTranslatorGUI extends JFrame implements KeyListener {
    private MorseCodeController morseCodeController;
    //textInputArea- text to be translated
    //morseCodeArea-translated text
    private JTextArea textInputArea,morseCodeArea;
    public  MorseCodeTranslatorGUI(){
        //adds title to the tile bar
        super("Morse code translator");
        //sets the size of the frame to be 540*760
        setSize(new Dimension(540,760));
        //prevents GUI from being able to be resized
        setResizable(false);
        //setting the layout to be null allows us to manually position and ste the size of the components in our GUI
        setLayout(null);
        //exists program when closing the GUI
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //changes the color of the background
        getContentPane().setBackground(Color.decode("#264653"));
        //places the GUI at center of the window
        setLocationRelativeTo(null);
        morseCodeController=new MorseCodeController();

        addGUIComponent();
    }
    private void addGUIComponent(){
        //title
        JLabel titleLabel=new JLabel("Morse Code Translator");
        titleLabel.setFont(new Font("Dialog",Font.BOLD,32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(0,0,540,100);
        //text label
        JLabel textInputLabel = new JLabel("Text:");
        textInputLabel.setFont(new Font("Italic",Font.BOLD,16));
        textInputLabel.setForeground(Color.WHITE);
        textInputLabel.setBounds(26,100,200,30);

        textInputArea = new JTextArea();
        textInputArea.setFont(new Font("Dialog",Font.PLAIN,18));
        textInputArea.addKeyListener(this);
        //simulates padding of 10px in the text area
        textInputArea.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        //makes it so that words wrap to the next line after reaching the end of the text area.
        textInputArea.setLineWrap(true);
        //makes it so that when the words do get wrap, the word doesn't split off
        textInputArea.setWrapStyleWord(true);
        //adds scrolling ability to input text area
        JScrollPane textInputScroll=new JScrollPane(textInputArea);
        textInputScroll.setBounds(20,132,484,236);
        //morse code input
        JLabel morseCodeInputLabel= new JLabel("Morse Code: ");
        morseCodeInputLabel.setFont(new Font("Italic",Font.BOLD,16));
        morseCodeInputLabel.setForeground(Color.white);
        morseCodeInputLabel.setBounds(20,390,200,30);

        morseCodeArea = new JTextArea();
        morseCodeArea.setFont(new Font("Dialog",Font.PLAIN,18));
        morseCodeArea.setEditable(false);
        morseCodeArea.setLineWrap(true);
        morseCodeArea.setWrapStyleWord(true);
        morseCodeArea.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        //add scroll to mode score area
        JScrollPane morseCodeScroll=new JScrollPane(morseCodeArea);
        morseCodeScroll.setBounds(20,430,484,236);
        //play sound button
        JButton playSoundButton =new JButton("Play Sound");
        playSoundButton.setBounds(210,680,100,30);
        playSoundButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                playSoundButton.setEnabled(false);
                Thread playMorseCodeThread=new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try{
                            String[] moreCodeMessage=morseCodeArea.getText().split(" ");
                            morseCodeController.playSound(moreCodeMessage);

                        }catch(LineUnavailableException lineUnavailableException){
                            lineUnavailableException.printStackTrace();
                        }catch (InterruptedException interruptedException){
                            interruptedException.printStackTrace();
                        }finally {
                            playSoundButton.setEnabled(true);
                        }
                    }
                });
                playMorseCodeThread.start();
            }
        });
        add(titleLabel);
        add(textInputLabel);
        add(morseCodeInputLabel);
        add(textInputScroll);
        add(morseCodeScroll);
        add(playSoundButton);
    }
    public void keyTyped(KeyEvent e){

    }
    public void keyPressed(KeyEvent e){

    }
    public void keyReleased(KeyEvent e){
        //ignore shift key press
        if(e.getKeyCode()!=KeyEvent.VK_SHIFT){
            //retrieve text input
            String inputText= textInputArea.getText();
            //update the GUi the translated text
            morseCodeArea.setText(morseCodeController.translateToMorse(inputText));

        }
    }
}

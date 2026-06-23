import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import javax.swing.table.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.border.EmptyBorder;
import java.nio.file.*;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;
import java.util.Collections;
import java.awt.*;
import java.io.*;
import javax.swing.*;
import java.awt.event.*;

public class Form extends JFrame{
	
	///Form
	private JFrame BaseJframe;  //Frame base
	private JPanel basePanel;	//Pannello base usato per tutte le schermate principali
	private JLayeredPane layeredPane;   //pannello a livelli 
	private Color bgColor = new Color(198, 233, 249);  //colore sfondo di base
	private Dimension screenSize; //dimensione schermo
	
	///First View
	private JPanel firstPanel;  //pannello principale della schermata 1
	private JPanel buttonsPanel; //pannello centrale in cui vengono aggiunti i bottoni e le regole
	private JButton playButton;   //bottone per iniziare a giocare (passare alla seconda schermata
	private JButton settingsButton;  //bottone per aprire il pannello delle impostazioni
	private JButton closeButton;  //bottone per terminare il programma
	private JLabel rulesLabel;   //label per le regole 
	private Color firstButtonColor = new Color(255, 64, 64);   //colore rosso chiaro per i bottoni 
	private String playButtonStr = "Inizia";  //testo di playButton
	private String settingsButtonStr = "Impostazioni";  //testo di settingsButton
	private String titleString = "Trascina le parole nella giusta categoria...";  //regole
	
	///Settings View
	private String labelWordSizeText = "Inserisci la dimensione delle parole: ";
	private String labelWordColorText = "Scegli il colore delle parole: ";
	private String labelWordBgColorText = "Scegli il colore dello sfondo: ";
	private String labelChangeLanguageText = "Scegli la lingua che preferisci: ";
	private String maxWordForCategoryString = "Inserisci parole massime per categorie: ";
	private String saveEditStr = "Applica modifiche";
	private String TitleColorChooser="Scegli colore parole";
	private String baseSettingsButtonStr = "Impostazioni base";
    private String fileSettingsButtonStr = "File";
    private String RulesForModifyingFileStr = "Non mettere spazi, Vai a capo ogni parola, Dopo ogni categoria metti i ':'";
    private JPanel firstSettingsPanel;   //pannello principale delle impostazioni
    private JPanel centerPanelSettings;  //pannello del centro-destra delle impostazioni
	private JPanel settingsPanel;        //pannello delle impostazioni base aggiunto a centerPanelSettings
	private JPanel leftPanel; 		     //pannello di sinistra con le categorie delle impostazioni
    private JPanel settingsCenterPanel;  //pannello aggiunto a settingsPanel, in cui vengono messi tutti i bottoni e label pe rle impostazioni base a griglia 
    private JPanel panelToModifyFile;    //pannello delle impostazioni file (dove si modifica)
	private JButton closeSettingsButton; //bottone per chiudere le impostazioni
	private JButton buttonColor;         //bottone per cmabiare colore delle labeld elle parole
	private JButton buttonBgColor;         //bottone per cmabiare colore delle labeld elle parole
	private JButton baseSettingsButton;  //bottone(categoria delle impostazioni) per andare nella sezione delle impostazioni: "impostazioni base"
    private JButton fileSettingsButton;  //bottone(categoria delle impostazioni) per andare nella sezione delle impostazioni: "file"
	private JComboBox selectLanguageCombo;
	private JComboBox selectMaxWordForCategoryCombo;
	private JLabel labelWordSize;     //label per le impostazioni base
	private JLabel labelWordBgColor;	  //label per le impostazioni base
	private JLabel labelWordColor;	  //label per le impostazioni base
	private JLabel labelChangeLanguage; //label per le impostazioni base
	private JLabel labelMaxWordForCategory;  //label per le impostazioni base
	private JLabel RulesForModifyingFile; //label per le impostazioni file
	private int maximumWordForCategory = 4;  //variabile impostabile con il numero massimo di parole possibili per categoria
	private JTextArea textArea;  //per rendere modificabile il file (per poter scrivere)
	private TitledBorder titledBorderSettings;
	private Object selectedLanguage = "Italiano";
	private Object selectedMaxWord = "4";
	private Object selectedFontSize = "16";
	
	///Second View 
	private JPanel tablePanel;     //pannello tabella
	private JPanel buttonsPanelSecond;  //pannello sud per i bottoni 
	private JScrollPane scrollPane;     //srollpane tabella
	private JPanel wordsPanel;   //pannello a sinistra per le parole
	private String language = "Italiano";
	private String wordTitle = "Parole da categorizzare";
	private String tableTitle = "Tabella";
	private String correctTableTitle = "Tabella Corretta";
	private String checkButtonStr = "Controlla";
	private String undoButtonStr = "Annulla";
	private String finishButtonStr = "Termina";
	private String closeButtonStr = "Chiudi";
	private String hintString = "Trascina le parole nella giusta categoria...";
	private String outputFileName; //nome del file con solo alcune parole randomizzate
	private String inputFileName; //nome del file iniziale
	private String lastCategory;  //categoria altro
	private String lastText;  //testo ultima label spostata
	private ArrayList<String> allWords;  //tutte le parole da mettere nelle label (viene randomizzato)
	private ArrayList<String> categories;  //arraylist in cui vengono inserite tutte le categorie da aggiungere nel model della tabella
	private String[][] visualizedTable;  //matrice impostata nella tabella che contiene la tabella visualizzata all'inizio (vuota, ma con numeor righe e colonne giuste)
	private String[][] correctTable;  //tabella corretta per ocntrollare gli errori
	private JLabel[] visualizedWords;  //tutte le label delle parole visualizzate
	private int seconds; //per il timer che conta il tempo impiegato
	private int maxRow;  //numero massimo di righe (categoria con più parole)
	private int nWords; //numero parole dlela tabell
	private int nCategories;  //numero categorie della tabella
	private int fontSize = 16;  //font base delle parole (modificabile nei settings)
	private JButton checkButton;  //bottone per controllare eventuali errori/ poi da ricliccare per  continuare a giocare
	private JButton undoButton; //bottone per annullare solo l'ultima mossa fatta
	private Color wordColor = new Color(161, 213, 237); //il colore delle parole (modificabile nei settings)
	private DefaultTableModel model;  //model della tabella principale
	private Timer timer;  //timer per segnare il tempo impiegato
	private CustomTable table;  //tabella principale
	private CustomTableCellRenderer renderer;   //render continuo della tabella
	
	///Final View 
	private JPanel correctTablePanel; //pannello di detsra per la tabella corretta
	private JPanel centerPanel;  //pannello principale
	private JPanel southPanel;  //pannello sud
	private JScrollPane correctScrollPane;  //scroll pane per la tabella corretta
	private CustomTable correctJTable;  //tabella corretta finale
	private DefaultTableModel correctModel;  //modello della tabella corretta
	private String finalViewString = "Congratulazioni hai completato il gioco! Ora controlla i tuoi possibili errori.";
	private String timerString = "                Tempo impiegato: ";
	private String southPanelTitle = "Parola non categorizzate";
	
	//Base
	public Form() {
		
		layeredPane = new JLayeredPane();
		resetFileModificato();
        screenSize = Toolkit.getDefaultToolkit().getScreenSize();

		layeredPane.setBounds(0,0,screenSize.width, screenSize.height);
		renderer=new CustomTableCellRenderer(this);
        firstView();
        
        BaseJframe = new JFrame();
        BaseJframe.setUndecorated(true);
		BaseJframe.add(layeredPane);
		BaseJframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		BaseJframe.setSize(Toolkit.getDefaultToolkit().getScreenSize());
		BaseJframe.setVisible(true);	
    }
    
	//First View
	private void firstView() {	
		closeButton = new JButton(closeButtonStr);
        closeButton.addActionListener(new ButtonListener(this));
        
        playButton = new JButton(playButtonStr);
        settingsButton = new JButton(settingsButtonStr);
        playButton.setPreferredSize(new Dimension(screenSize.width/5, screenSize.height/10));
        settingsButton.setPreferredSize(new Dimension(screenSize.width/5, screenSize.height/10));
        
        rulesLabel = new JLabel(titleString, SwingConstants.CENTER);
        basePanel = new JPanel(new GridBagLayout());
        buttonsPanel = new JPanel();

		GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 20, 0);

		basePanel.add(rulesLabel, gbc);
        buttonsPanel.add(playButton, BorderLayout.SOUTH);
        buttonsPanel.add(settingsButton, BorderLayout.SOUTH);
		
		gbc.gridy = 1;
		basePanel.add(buttonsPanel, gbc);
		Font boldFont = new Font("Arial", Font.BOLD, 20);
        
        gbc.gridx = 8;
        gbc.gridy = -8;
        gbc.insets = new Insets(0, 0, 20, 0);
        basePanel.add(closeButton, gbc);
        
        rulesLabel.setFont(boldFont);
        playButton.setFont(boldFont);
        settingsButton.setFont(boldFont);
        
        basePanel.setBackground(bgColor);
        buttonsPanel.setBackground(bgColor);
        playButton.setBackground(firstButtonColor);
        settingsButton.setBackground(firstButtonColor);

        playButton.addActionListener(new ButtonListener(this));
        settingsButton.addActionListener(new ButtonListener(this));


        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        Rectangle bounds = gd.getDefaultConfiguration().getBounds();

        // Ottieni le dimensioni delle barre delle applicazioni
        Insets insets = Toolkit.getDefaultToolkit().getScreenInsets(gd.getDefaultConfiguration());

        // Calcola le dimensioni dello schermo escludendo le barre delle applicazioni
        int x = bounds.x + insets.left;
        int y = bounds.y + insets.top;
        int width = bounds.width - (insets.left + insets.right);
        int height = bounds.height - (insets.top + insets.bottom);
        
		basePanel.setBounds(0,0,width, height);

		layeredPane.add(basePanel, JLayeredPane.DEFAULT_LAYER);
    }
    
    //Second View
    public void secondView() {	
		basePanel.removeAll();
		
		startTimer();
		
		closeButton = new JButton(closeButtonStr);
        closeButton.addActionListener(new ButtonListener(this));
					
		TitledBorder titledBorderTable = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), tableTitle, TitledBorder.CENTER, TitledBorder.TOP);
        titledBorderTable.setTitleColor(Color.BLACK);
        
		TitledBorder titledBorderWords = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), wordTitle, TitledBorder.CENTER, TitledBorder.TOP);
        titledBorderWords.setTitleColor(Color.BLACK);
        
        Border borderTitle = BorderFactory.createLineBorder(Color.BLACK);
		
		allWords = new ArrayList<>();
        categories = new ArrayList<>();

        initializeAndReadFile();
        Collections.shuffle(allWords);
        categories.remove(lastCategory);

		basePanel.setLayout(new BorderLayout(20,20));
		
		JPanel hintPanel = new JPanel(new BorderLayout());
		hintPanel.setBorder(borderTitle);
		JLabel hintLabel = new JLabel(hintString, SwingConstants.CENTER);
		hintPanel.add(hintLabel, BorderLayout.CENTER);
		hintPanel.add(closeButton, BorderLayout.EAST);
		JLabel emptyLabel = new JLabel();
		
        visualizedTable = new String[maxRow - 1][nCategories - 1];

        model = new DefaultTableModel(visualizedTable, categories.toArray());
        table = new CustomTable(model);
        scrollPane = new JScrollPane(table);

        visualizedWords = new JLabel[nWords - nCategories];
        
        wordsPanel = new JPanel();
        wordsPanel.setBorder(titledBorderWords);
        wordsPanel.setLayout(new GridLayout(0, 3, 3, 3));
		
		wordsPanel.setPreferredSize(new Dimension(screenSize.width/5, screenSize.height/3));
		addWordsToLabels();

        buttonsPanelSecond = new JPanel();
        buttonsPanelSecond.setBorder(borderTitle);
        undoButton = new JButton(undoButtonStr);
        checkButton = new JButton(checkButtonStr);
        checkButton.setPreferredSize(new Dimension(screenSize.width/7, screenSize.height/13));
        undoButton.setPreferredSize(new Dimension(screenSize.width/7, screenSize.height/13));
        
        checkButton.addActionListener(new ButtonListener(this));
        undoButton.addActionListener(new ButtonListener(this));
        
        buttonsPanelSecond.add(undoButton);
        buttonsPanelSecond.add(checkButton);
		
		
		table.setDefaultRenderer(Object.class, renderer);
		table.setCellSelectionEnabled(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFocusable(false);
        table.getTableHeader().setReorderingAllowed(false);
        tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        tablePanel.setBorder(titledBorderTable);

		basePanel.add(wordsPanel, BorderLayout.WEST);
		basePanel.add(tablePanel, BorderLayout.CENTER);
		basePanel.add(hintPanel, BorderLayout.NORTH);
		basePanel.add(buttonsPanelSecond, BorderLayout.SOUTH);
		
		wordsPanel.setBackground(bgColor);
		tablePanel.setBackground(bgColor);
		buttonsPanelSecond.setBackground(bgColor);
		hintPanel.setBackground(bgColor);
		
		table.setRowHeight((screenSize.height/16)+maxRow*12); 
		table.setPreferredSize(new Dimension(screenSize.width, screenSize.height));
		JTableHeader header = table.getTableHeader();
		header.setPreferredSize(new Dimension(header.getWidth(), screenSize.height/16));
		table.setDropMode(DropMode.ON);
		table.setTransferHandler(new TableTransferHandler());
		
		basePanel.updateUI();
	}
	
    //Final view
	public void finalView() {	
		basePanel.removeAll();
		
		stopTimer();

		closeButton = new JButton(closeButtonStr);
        closeButton.addActionListener(new ButtonListener(this));
					
		TitledBorder titledBorderTable = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), tableTitle, TitledBorder.CENTER, TitledBorder.TOP);
        titledBorderTable.setTitleColor(Color.BLACK);
        
		TitledBorder titledBorderCorrectTable = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), correctTableTitle, TitledBorder.CENTER, TitledBorder.TOP);
        titledBorderCorrectTable.setTitleColor(Color.BLACK);
        
		TitledBorder southBorder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), southPanelTitle, TitledBorder.CENTER, TitledBorder.TOP);
        titledBorderCorrectTable.setTitleColor(Color.BLACK);
        
		Border finalTableBorder = BorderFactory.createCompoundBorder(new EmptyBorder(10, screenSize.width/27, screenSize.height/15, 20), titledBorderTable);
		
		Border finalCorrectTableBorder = BorderFactory.createCompoundBorder(new EmptyBorder(10, 20, screenSize.height/15, screenSize.width/27), titledBorderCorrectTable);
		
		Border southPanelBorder = BorderFactory.createCompoundBorder(new EmptyBorder(10, 20, screenSize.height/15, screenSize.width/27), southBorder);
        
        Border borderTitle = BorderFactory.createLineBorder(Color.BLACK);

		basePanel.setLayout(new BorderLayout(20,20));
		
		JPanel hintPanel = new JPanel(new BorderLayout());
		hintPanel.setBorder(borderTitle);
		JLabel hintLabel = new JLabel(finalViewString + timerString, SwingConstants.CENTER);
		
		hintPanel.add(hintLabel, BorderLayout.CENTER);
		hintPanel.add(closeButton, BorderLayout.EAST);
		
		Dimension preferredSize = hintPanel.getPreferredSize();
        preferredSize.height += 20;
        hintPanel.setPreferredSize(preferredSize);
		
		correctModel = new DefaultTableModel(Arrays.copyOfRange(correctTable, 1, correctTable.length), categories.toArray());
		correctJTable = new CustomTable(correctModel);
        correctScrollPane = new JScrollPane(correctJTable);
        correctJTable.setDefaultRenderer(Object.class, renderer);
        
        correctTablePanel = new JPanel();
        correctTablePanel.setLayout(new BorderLayout());
        correctTablePanel.add(correctScrollPane, BorderLayout.CENTER);
        
        centerPanel = new JPanel();
        southPanel = new JPanel(new GridLayout(1,maximumWordForCategory,5,5));
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(tablePanel, BorderLayout.WEST);
        correctTablePanel.setPreferredSize(new Dimension((int)((double)(screenSize.width)/2.10), screenSize.height/3));
        centerPanel.add(correctTablePanel, BorderLayout.EAST);
        tablePanel.setPreferredSize(new Dimension((int)((double)(screenSize.width)/2.10), screenSize.height/3));
        southPanel.setPreferredSize(new Dimension(screenSize.width/2, screenSize.height/6));
        centerPanel.setBackground(bgColor);
        southPanel.setBackground(bgColor);
        
        addUncategorizedWords(southPanel);
        
        tablePanel.setBorder(finalTableBorder);
        correctTablePanel.setBorder(finalCorrectTableBorder);
        southPanel.setBorder(southPanelBorder);

		basePanel.add(centerPanel, BorderLayout.CENTER);
		basePanel.add(southPanel, BorderLayout.SOUTH);
		basePanel.add(hintPanel, BorderLayout.NORTH);
	
		basePanel.setBackground(bgColor);
		tablePanel.setBackground(bgColor);
		correctTablePanel.setBackground(bgColor);
		hintPanel.setBackground(bgColor);
		
		table.setRowHeight((screenSize.height/16)+maxRow*12); 
		table.setPreferredSize(new Dimension(screenSize.width, screenSize.height));
		JTableHeader header = table.getTableHeader();
		header.setPreferredSize(new Dimension(header.getWidth(), screenSize.height/16));
		table.setTransferHandler(null);
		
		correctJTable.setRowHeight((screenSize.height/16)+maxRow*12); 
		correctJTable.setPreferredSize(new Dimension(screenSize.width, screenSize.height));
		JTableHeader correctHeader = correctJTable.getTableHeader();
		correctHeader.setPreferredSize(new Dimension(correctHeader.getWidth(), screenSize.height/16));
		correctJTable.setTransferHandler(null);
		
		basePanel.updateUI();
	}
    
    //Settings
    public void settingsView() {
		playButton.setEnabled(false);
		settingsButton.setEnabled(false);
		closeButton.setEnabled(false);
		firstSettingsPanel=new JPanel(new BorderLayout());
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

		titledBorderSettings = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), settingsButtonStr, TitledBorder.CENTER, TitledBorder.TOP);
        titledBorderSettings.setTitleColor(Color.BLACK);
		
		Border emptyBorder = BorderFactory.createEmptyBorder();
		emptyBorder = BorderFactory.createCompoundBorder(new EmptyBorder(screenSize.height/100, screenSize.height/40, screenSize.height/100, screenSize.width/40), emptyBorder);
		
		firstSettingsPanel.setBounds(0, 0, (screenSize.width - screenSize.width/3), (screenSize.height/3));
		firstSettingsPanel.setBorder(titledBorderSettings);
		
		int x = (screenSize.width - firstSettingsPanel.getWidth()) / 2;
		int y = (screenSize.height - firstSettingsPanel.getHeight()) / 2;
		firstSettingsPanel.setLocation(x, y);

        leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5,0,5,5));
		
		baseSettingsButton = new JButton(baseSettingsButtonStr);
		fileSettingsButton = new JButton(fileSettingsButtonStr);
		baseSettingsButton.addActionListener(new ButtonListener(this));
		fileSettingsButton.addActionListener(new ButtonListener(this));
		
		closeButton();
		
		JPanel upPanel = new JPanel();
		JPanel downPanel = new JPanel();
		upPanel.setPreferredSize(new Dimension(0, 400));
		downPanel.setPreferredSize(new Dimension(0, 400));
        leftPanel.add(upPanel); // Spazio sopra
        leftPanel.add(baseSettingsButton);
        leftPanel.add(fileSettingsButton);
        leftPanel.add(closeSettingsButton);
        leftPanel.add(downPanel);   //spazio sotto

        centerPanelSettings = new JPanel();
        centerPanelSettings.setLayout(new BorderLayout());
		centerPanelSettings.setBorder(emptyBorder);
		
		RulesForModifyingFile = new JLabel(RulesForModifyingFileStr);
		
		
        firstSettingsPanel.add(leftPanel, BorderLayout.WEST);
        firstSettingsPanel.add(centerPanelSettings, BorderLayout.CENTER);
        layeredPane.add(firstSettingsPanel, JLayeredPane.POPUP_LAYER);
       
        
        updateRectangle(baseSettingsButton);
    }  
    public void updateRectangle(JButton clickedButton){		
		if (clickedButton == baseSettingsButton) {
			baseSettingsView();
			baseSettingsButton.setBackground(new Color(0, 135, 255));
			fileSettingsButton.setBackground(new Color(0, 191, 255));
			closeSettingsButton.setBackground(new Color(0, 191, 255));
			centerPanelSettings.removeAll();
			centerPanelSettings.add(settingsPanel, BorderLayout.CENTER);
		} else if (clickedButton == fileSettingsButton) {
			baseSettingsButton.setBackground(new Color(0, 191, 255));
			fileSettingsButton.setBackground(new Color(0, 135, 255));
			closeSettingsButton.setBackground(new Color(0, 191, 255));
			centerPanelSettings.removeAll();
			centerPanelSettings.setLayout(new BorderLayout());
			inputFileName = language.equals("Italiano") ? "ItalianoModificato.txt" : "IngleseModificato.txt";
			Path filePath = Paths.get(inputFileName);
			File wordFile = filePath.toFile();
			EditFile(wordFile);
		}
		centerPanelSettings.revalidate();
		centerPanelSettings.repaint();
		leftPanel.revalidate();
		leftPanel.repaint();
	}	
    public void baseSettingsView() {
		openSettings();
		settingsModel();
	}	
	private void settingsModel() {
		settingsCenterPanel = new JPanel(new GridLayout(0, 2, 5, 5));
		settingsPanel.add(settingsCenterPanel, BorderLayout.CENTER);

		changeWordSize();
		changeWordColor();
		changeBgColor();
		changeLanguage();
		changeMaxWordForCategory();
	}
	private void changeWordSize() {
		labelWordSize = new JLabel(labelWordSizeText);
		String fontSize[] = {"12", "13", "14", "15", "16", "17"};
		JComboBox selectFontSize = new JComboBox(fontSize);
		selectFontSize.setSelectedItem(selectedFontSize);
		
		settingsCenterPanel.add(labelWordSize);
		settingsCenterPanel.add(selectFontSize);
		selectFontSize.addItemListener(new SettingsListener(this));
	}
	private void changeWordColor() {
		labelWordColor = new JLabel(labelWordColorText);
		buttonColor = new JButton();
		buttonColor.setBackground(wordColor);

		settingsCenterPanel.add(labelWordColor);
		settingsCenterPanel.add(buttonColor);
		buttonColor.addActionListener(new SettingsListener(this));
	}
	
	private void changeBgColor() {
		labelWordBgColor = new JLabel(labelWordBgColorText);
		buttonBgColor = new JButton();
		buttonBgColor.setBackground(bgColor);

		settingsCenterPanel.add(labelWordBgColor);
		settingsCenterPanel.add(buttonBgColor);
		buttonBgColor.addActionListener(new SettingsListener(this));
	}
	private void changeLanguage() {
		labelChangeLanguage = new JLabel(labelChangeLanguageText);
		String lingue[] = {"Italiano", "Inglese"};
		selectLanguageCombo = new JComboBox(lingue);
		selectLanguageCombo.setSelectedItem(selectedLanguage);

		settingsCenterPanel.add(labelChangeLanguage);
		settingsCenterPanel.add(selectLanguageCombo);
		selectLanguageCombo.addItemListener(new SettingsListener(this));
	}
	private void changeMaxWordForCategory() {
		labelMaxWordForCategory = new JLabel(maxWordForCategoryString);
		String catNumber[] = {"3", "4", "5", "6", "7"};
		selectMaxWordForCategoryCombo = new JComboBox(catNumber);
		selectMaxWordForCategoryCombo.setSelectedItem(selectedMaxWord);

		settingsCenterPanel.add(labelMaxWordForCategory);
		settingsCenterPanel.add(selectMaxWordForCategoryCombo);
		selectMaxWordForCategoryCombo.addItemListener(new SettingsListener(this));
	}

	private void addUncategorizedWords(JPanel southPanel)
	{	
		for(int i = 0; i < visualizedWords.length; i++)
		{
			if(isInCorrectCategory(visualizedWords[i].getText(), nCategories-1))
			{
				JLabel label = new JLabel(visualizedWords[i].getText(), SwingConstants.CENTER);
				label.setBackground(wordColor);
				southPanel.add(label);
				southPanel.updateUI();
			}
		}
	}
	private void closeButton() {
		closeSettingsButton = new JButton();
		Icon closeIcon = UIManager.getIcon("InternalFrame.closeIcon");
        closeSettingsButton.setIcon(closeIcon);
		closeSettingsButton.setBackground(new Color(0, 191, 255));
		closeSettingsButton.addActionListener(new SettingsListener(this));
	}
	public void closeSettings() {
		layeredPane.remove(firstSettingsPanel);
		playButton.setEnabled(true);
		settingsButton.setEnabled(true);
		closeButton.setEnabled(true);
		layeredPane.repaint();
	}
	public void openSettings() {
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		settingsPanel = new JPanel(new BorderLayout(50,50));

		settingsPanel.setBounds(0, 0, (screenSize.width - 500), (screenSize.height - 500));

		int x = (screenSize.width - settingsPanel.getWidth()) / 2;
		int y = (screenSize.height - settingsPanel.getHeight()) / 2;
		settingsPanel.setLocation(x, y);
	}
	public void updateSettingsLanguage() {
		settingsButton.setText(settingsButtonStr);
		playButton.setText(playButtonStr);
		labelWordSize.setText(labelWordSizeText);
		labelWordColor.setText(labelWordColorText);
		labelChangeLanguage.setText(labelChangeLanguageText);
		labelMaxWordForCategory.setText(maxWordForCategoryString);
		rulesLabel.setText(titleString);
		closeButton.setText(closeButtonStr);
		baseSettingsButton.setText(baseSettingsButtonStr);
		fileSettingsButton.setText(fileSettingsButtonStr);
		RulesForModifyingFile.setText(RulesForModifyingFileStr);
		titledBorderSettings.setTitle(settingsButtonStr);
        
	}
	public void redrawSettingsPanelAndFirstView(){
		BaseJframe.revalidate();
		BaseJframe.repaint(); 
	}
	
	//Misc
	public void setDefaultColorBackgroundWord(){
		for(int i=0;i<visualizedWords.length;i++){
			if(visualizedWords[i].getText() != null && !visualizedWords[i].getText().isEmpty()){
				if(visualizedWords[i].getBackground() != basePanel.getBackground()){
					visualizedWords[i].setOpaque(true);
					visualizedWords[i].setBackground(wordColor);
					repaint();
				}
			}
		}
	}
	public void setColorBackgroundWord(String WordToHighlight){
		for(int i=0;i<visualizedWords.length;i++){
			if(visualizedWords[i].getText().equals(WordToHighlight)){
				if(visualizedWords[i].getBackground() != basePanel.getBackground()){
					visualizedWords[i].setOpaque(true);
					visualizedWords[i].setBackground(new Color(255, 180, 120));
					repaint();
				}
			}
		}
	}	
	public boolean isInCorrectCategory(String cellText, int column){
		for (int i = 0; i < correctTable.length; i++) {
			if (correctTable[i][column] != null && correctTable[i][column].equalsIgnoreCase(cellText)) {
				return true;
			}
		}
		return false;
	}	
	public void disableCheck(Component component) {
        if (component instanceof JButton) {
            JButton button = (JButton) component;
			renderer.setControlButtonClicked(true);
			undoButton.setEnabled(false);
            Timer timer = new Timer(100, new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					button.setEnabled(true); 
					button.setText(finishButtonStr);
					table.setDragEnabled(false);
					table.setTransferHandler(null);
					for (int i = 0; i < visualizedWords.length; i++) {
						visualizedWords[i].setTransferHandler(null);
						visualizedWords[i].removeMouseListener(visualizedWords[i].getMouseListeners()[0]);
					}
				}
			});
			timer.setRepeats(false); 
			timer.start();
            
        }
    }
    public void enableCheck(Component component) {
        if (component instanceof JButton) {
            JButton button = (JButton) component;
            renderer.setContinueButtonClicked(true);
            undoButton.setEnabled(true);
            Timer timer = new Timer(100, new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					button.setEnabled(true);
					button.setText(checkButtonStr);
					table.setDragEnabled(true);
					table.setTransferHandler(new TableTransferHandler());
					for (int i = 0; i < visualizedWords.length; i++) {
						visualizedWords[i].setTransferHandler(new LabelTransferHandler(Form.this));
						visualizedWords[i].addMouseListener(new LabelDragMouseAdapter(visualizedWords[i]));
					}
				}
			});
            timer.setRepeats(false); 
            timer.start();
        }
    }	
	private void addWordsToLabels() {
		UIManager.put("ToolTip.background", basePanel.getBackground());
        UIManager.put("ToolTip.foreground", Color.BLACK);

        ToolTipManager.sharedInstance().setInitialDelay(200);
        ToolTipManager.sharedInstance().setReshowDelay(0);

        for (int i = 0; i < visualizedWords.length; i++) {
            visualizedWords[i] = new JLabel("", SwingConstants.CENTER);
            visualizedWords[i].setFont(new Font("Arial", Font.PLAIN, fontSize));
            visualizedWords[i].setOpaque(true);
            visualizedWords[i].setBackground(wordColor);
            visualizedWords[i].setTransferHandler(new LabelTransferHandler(this));
            visualizedWords[i].addMouseListener(new LabelDragMouseAdapter(visualizedWords[i]));
			
            if (i < allWords.size()) {
                visualizedWords[i].setText(allWords.get(i));
                visualizedWords[i].setPreferredSize(new Dimension(screenSize.width/25, screenSize.height/35));
                wordsPanel.add(visualizedWords[i]);
            }
            
            visualizedWords[i].setToolTipText(visualizedWords[i].getText());
        } 
    }
    
    //File
	private void initializeAndReadFile() {
		inputFileName = language.equals("Italiano") ? "ItalianoModificato.txt" : "IngleseModificato.txt";
		outputFileName = "categorie_con_parole.txt";
		createCategoryFile(inputFileName, outputFileName);
        wordsCategoriesInitialization();
        correctTable = new String[nWords][nCategories];
        initializeCorrectTable();
    }	
	public static ArrayList<String> readFile(String fileName) {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lines;
    }
    public static void WriteFile(String fileName, ArrayList<String> lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static ArrayList<String> extractRandomWords(ArrayList<String> word, int n) {
        if (word.size() <= n) {
            return word;
        } else {
            ArrayList<String> RandomWord = new ArrayList<>(word);
            Collections.shuffle(RandomWord);
            return new ArrayList<>(RandomWord.subList(0, Math.min(RandomWord.size(), n)));
        }
    }
    public void createCategoryFile(String inputFileName, String outputFileName) {
        ArrayList<String> categoriesFile = new ArrayList<>();
        Map<String, ArrayList<String>> wordsByCategory = new HashMap<>();

        ArrayList<String> lines = readFile(inputFileName);
        String category = null;
        for (String line : lines) {
            if (line.endsWith(":")) {
                category = line.substring(0, line.length() - 1);
                categoriesFile.add(category);
                wordsByCategory.put(category, new ArrayList<>());
            } else {
                if (category != null) {
                    wordsByCategory.get(category).add(line);
                }
            }
        }

        ArrayList<String> newContent = new ArrayList<>();
        for (String cat : categoriesFile) {
            ArrayList<String> RandomWords = extractRandomWords(wordsByCategory.get(cat), maximumWordForCategory);
            newContent.add(cat + ":");
            newContent.addAll(RandomWords);
        }

        WriteFile(outputFileName, newContent);
    }
	private void wordsCategoriesInitialization() {
        try {
            String fileName = outputFileName;
            Path filePath = Paths.get(fileName);
            File wordFile = filePath.toFile();
            Scanner myReader = new Scanner(wordFile);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                if (data.charAt(data.length() - 1) == ':') {
                    categories.add(data.substring(0, data.length() - 1));
                    nCategories++;
                    lastCategory = (data.substring(0, data.length() - 1));
                } else
                    allWords.add(data);
                nWords++;
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }   
	private void initializeCorrectTable() {
        try {
            int rows = 0;
            int columns = -1;
            String fileName = outputFileName;
            Path filePath = Paths.get(fileName);
            File wordFile = filePath.toFile();
            Scanner myReader = new Scanner(wordFile);
            
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                if (data.charAt(data.length() - 1) == ':') {
                    rows = 0;
                    columns++;
                    correctTable[rows][columns] = (data.substring(0, data.length() - 1));
                } else
                    rows++;

                correctTable[rows][columns] = data;
            }

			rows = 0;

            for (int i = 0; i < correctTable[i].length; i++) {
                for (int j = 0; j < correctTable.length; j++) {
                    if (correctTable[j][i] != null) {
                        rows++;
                    }
                }
                if (rows > maxRow) {
                    maxRow = rows;
                }
                rows = 0;
            }

            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
    
    //ModifyFile
    public void resetFileModificato(){
		try {
            File fileOriginal = new File("Italiano.txt");
            File fileCopy = new File("ItalianoModificato.txt");
            FileInputStream inputStream = new FileInputStream(fileOriginal);
            FileOutputStream outputStream = new FileOutputStream(fileCopy);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            inputStream.close();
            outputStream.close();
    
        } catch (IOException e) {
            System.out.println("Si è verificato un errore durante la creazione della copia del file: " + e.getMessage());
        }
        try {
            File fileOriginal = new File("Inglese.txt");
            File fileCopy = new File("IngleseModificato.txt");
            FileInputStream inputStream = new FileInputStream(fileOriginal);
            FileOutputStream outputStream = new FileOutputStream(fileCopy);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            inputStream.close();
            outputStream.close();

        } catch (IOException e) {
            System.out.println("Si è verificato un errore durante la creazione della copia del file: " + e.getMessage());
        }
    }   
    public void EditFile(File file) {
		
        textArea = new JTextArea();
        textArea.setEditable(true);

        ReadContentsFile(file);

        JButton saveButton = new JButton(saveEditStr);
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveChanges(file);
            }
        });
		RulesForModifyingFile.setText(RulesForModifyingFileStr);
        JScrollPane scrollPane = new JScrollPane(textArea);
        centerPanelSettings.add(RulesForModifyingFile, BorderLayout.NORTH);
        centerPanelSettings.add(scrollPane, BorderLayout.CENTER);
        centerPanelSettings.add(saveButton, BorderLayout.SOUTH);
        
    }
    private void ReadContentsFile(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            textArea.setText(content.toString());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Errore durante la lettura del file: " + ex.getMessage(), "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void saveChanges(File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this, "Modifiche salvate con successo!", "Salvataggio Completato", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Errore durante il salvataggio delle modifiche: " + ex.getMessage(), "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }  
    
    //TIMER
	private void startTimer() {
        if (timer == null || !timer.isRunning()) {
            timer = new Timer(1000, new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    seconds++;
                }
            });
            timer.start();
        }
    }
    private void stopTimer() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
            
			int minutes = seconds / 60;
			int remainingSeconds = seconds % 60;
			int milliseconds = (int) (System.currentTimeMillis() % 1000);
			timerString = timerString + (String.format("%d:%02d:%03d", minutes, remainingSeconds, milliseconds));
        }
    }
    private void resetTimer() {
        stopTimer();
        seconds = 0;
    }
    
    //SET
	public void setRenderCancel(){
		renderer.setCancelButtonClicked(true);
		renderer.setLastText(lastText);
		for(int i=0; i< visualizedWords.length; i++){
			if(visualizedWords[i].getText().equals(lastText)){
				visualizedWords[i].setForeground(Color.BLACK);
				visualizedWords[i].setBackground(wordColor);
				basePanel.updateUI();
			}		
		}
	}
	public void setLastText(String text){
		this.lastText = text;
	}
	public void setLanguage(Object language){
		this.selectedLanguage = language;
		this.language = language.toString();
		if(language.equals("Inglese")){
			RulesForModifyingFileStr = "Don't include spaces, Go to the next line for each word, After each category, put ':'";
			baseSettingsButtonStr = "Base Settings";
			fileSettingsButtonStr = "File";
			saveEditStr = "Apply changes";
			titleString = "Drag the words into the correct category...";
			hintString = "Drag the words into the correct category...";
			finalViewString = "Congratulations, you have completed the game! Now, check for any possible errors.";
			timerString = "                Time taken: ";
			playButtonStr = "Start";
			settingsButtonStr = "Settings";
			labelWordSizeText = "Enter the word size (default 16): ";
			labelWordColorText = "Choose the word color: ";
			labelWordBgColorText = "Choose the background color: ";
			labelChangeLanguageText = "Choose your preferred language: ";
			maxWordForCategoryString = "Enter maximum words per category: ";
			language = "English";
			wordTitle = "Words to categorize";
			tableTitle = "Table";
			correctTableTitle = "Correct Table";
			southPanelTitle = "Uncategorized Word";
			checkButtonStr = "Check";
			undoButtonStr = "Undo";
			finishButtonStr = "Finish";
			closeButtonStr = "Close";
			TitleColorChooser = "Choose word color";
		}else{
			RulesForModifyingFileStr = "Non mettere spazi, Vai a capo ogni parola, Dopo ogni categoria metti i ':'";
			baseSettingsButtonStr = "Impostazioni base";
			fileSettingsButtonStr = "File";
			saveEditStr = "Applica modifiche";
			titleString = "Trascina le parole nella giusta categoria...";
			hintString = "Trascina le parole nella giusta categoria...";
			finalViewString = "Congratulazioni, hai completato il gioco! Ora controlla i tuoi possibili errori.";
			timerString = "                Tempo impiegato: ";
			playButtonStr = "Inizia";
			settingsButtonStr = "Impostazioni";
			labelWordSizeText = "Inserisci la dimensione delle parole: ";
			labelWordColorText = "Scegli il colore delle parole: ";
			labelWordBgColorText = "Scegli il colore dello sfondo: ";
			labelChangeLanguageText = "Scegli la lingua che preferisci: ";
			maxWordForCategoryString = "Inserisci parole massime per categorie: ";
			language = "Italiano";
			wordTitle = "Parole da categorizzare";
			tableTitle = "Tabella";
			southPanelTitle = "Parola non categorizzate";
			correctTableTitle = "Tabella Corretta";
			checkButtonStr = "Controlla";
			undoButtonStr = "Annulla";
			finishButtonStr = "Termina";
			closeButtonStr = "Chiudi";
			TitleColorChooser = "Scegli colore parole";
		}
	}
	public void setWordsColor(Color wordColor){
		this.wordColor = wordColor;
		buttonColor.setBackground(wordColor);
	}
	public void setBgColor(Color bgColor){
		this.bgColor = bgColor;
		buttonBgColor.setBackground(bgColor);
		basePanel.setBackground(bgColor);
		buttonsPanel.setBackground(bgColor);
	}
	public void setMaxWordForCategory(int maximumWordForCategory, Object selectedMaxWord){
		this.selectedMaxWord = selectedMaxWord;
		this.maximumWordForCategory = maximumWordForCategory;
	}
	public void setFontSize(int fontSize, Object selectedFontSize){
		this.selectedFontSize = selectedFontSize;
		this.fontSize = fontSize;
	}  
	
	//GET
    public JPanel getWordsPanel(){
		return this.wordsPanel;
	}
	public JPanel getSettingsPanel(){
		return this.settingsPanel;
	}
	public Color getWordsColor(){
		return this.wordColor;
	}
	public Color getBgColor(){
		return this.bgColor;
	}
	public JButton getPlayButton(){
		return this.playButton;
	}
	public JButton getCloseButton(){
		return this.closeButton;
	}
	public JButton getBaseSettingsButton(){
		return this.baseSettingsButton;
	}
	public JButton getFileSettingsButton(){
		return this.fileSettingsButton;
	}
	public JButton getCheckButton(){
		return this.checkButton;
	}
	public String getCheckButtonStr(){
		return this.checkButtonStr;
	}
	public JButton getUndoButton(){
		return this.undoButton;
	}
	public JButton getButtonBgColor(){
		return this.buttonBgColor;
	}
	public JButton getCloseSettingsButton(){
		return this.closeSettingsButton;
	}
	public JComboBox getLanguageBox(){
		return this.selectLanguageCombo;
	}
	public JComboBox getMaxWordForCategoryCombo(){
		return this.selectMaxWordForCategoryCombo;
	}
	public JScrollPane getTableScrollPane() {
        return this.scrollPane;
    }
	public CustomTable getTable() {
        return this.table;
    }
    public String[][] getCorrectTable() {
		return this.correctTable;
	}
	public CustomTableCellRenderer getRender(){
		return renderer;
	}
	public String getTitleColorChooser(){
		return TitleColorChooser;
	}

}





import javax.swing.table.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.datatransfer.*;

class LabelDragMouseAdapter extends MouseAdapter {
	private JLabel label;

	public LabelDragMouseAdapter(JLabel label) {
		this.label = label;
	}

	public void mousePressed(MouseEvent e) {
		JLabel comp = (JLabel) e.getSource();
		if (!comp.getText().equals("")){
			TransferHandler th = comp.getTransferHandler();
			th.exportAsDrag(comp, e, TransferHandler.COPY);  
		} 
	}
}

class SettingsListener implements ActionListener, ItemListener {
	private Form f;

	public SettingsListener(Form f) {
		this.f = f;
	}

	public void actionPerformed(ActionEvent e) {
		JButton button = null;
		if(e.getSource().equals(f.getCloseSettingsButton())){
			f.closeSettings();
		}else if (e.getSource().equals(f.getButtonBgColor())){
			f.setBgColor(JColorChooser.showDialog(f.getSettingsPanel(), f.getTitleColorChooser(), f.getBgColor()));
		}else{
			f.setWordsColor(JColorChooser.showDialog(f.getSettingsPanel(), f.getTitleColorChooser(), f.getWordsColor()));
		}
	}

	public void itemStateChanged(ItemEvent e){
		JComboBox box = (JComboBox) e.getSource();
		if(box.equals(f.getLanguageBox())){	
			f.setLanguage(box.getSelectedItem());
			f.updateSettingsLanguage();
			f.redrawSettingsPanelAndFirstView();
		}else if(box.equals(f.getMaxWordForCategoryCombo())){
			f.setMaxWordForCategory(Integer.parseInt(box.getSelectedItem().toString()), box.getSelectedItem());
		}else{
			f.setFontSize(Integer.parseInt(box.getSelectedItem().toString()), box.getSelectedItem());
		}
	}
}

class ButtonListener implements ActionListener {
	private Form f;
	private JButton button;

	public ButtonListener(Form f) {
		this.f = f;
	}

	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();	
        if (source instanceof JButton) {
            button = (JButton) source;
		}
		
		if(button.equals(f.getPlayButton())){
			f.secondView();
		} else if(button.equals(f.getCheckButton())){
			if(button.getText().equals(f.getCheckButtonStr())){
				JTable table = f.getTable();
				table.repaint();
				
				String[][] correctTable=f.getCorrectTable();
				for (int row = 0; row < table.getRowCount(); row++) {
					for (int column = 0; column < table.getColumnCount(); column++) {
						Object cellValue = table.getValueAt(row, column);

						if (cellValue != null) {
							String cellString = cellValue.toString();
							if(cellString!= null && !cellString.isEmpty()){
								for (int i = 0; i < correctTable.length; i++) {
									for (int j = 0; j < correctTable[i].length; j++) {
										if(correctTable[i][j]!= null && !correctTable[i][j].isEmpty()){
											if (!correctTable[i][j].equals(cellString) && j != correctTable[i].length-1) {
												String WordToHighlight=correctTable[i][j];
												f.setColorBackgroundWord(WordToHighlight);
											}
										}
									}
								}
							}
						}	
					}
				}
				f.getWordsPanel().updateUI();	
				f.disableCheck((Component)e.getSource());
			}else{
				f.finalView();
			}
			
		} else if(button.equals(f.getBaseSettingsButton()) || button.equals(f.getFileSettingsButton())){
			f.updateRectangle(button);
		} else if(button.equals(f.getCloseButton())){
				int ret = JOptionPane.showConfirmDialog(f.getContentPane(), "Sicuro di voler uscire?", "Esci", JOptionPane.YES_NO_OPTION);
					if (ret == JOptionPane.YES_OPTION){
						f.dispose();
						System.exit(0);
					}

		} else if(button.equals(f.getUndoButton())){
				f.setRenderCancel();
				JTable table = f.getTable();
				table.repaint();
		}else { 
			f.settingsView();
		}
	}
}

class CustomTable extends JTable {

    public CustomTable(DefaultTableModel model) {
        super(model);
    }

    public boolean isCellEditable(int row, int column) {
        return false;
    }

    public Class<?> getColumnClass(int column) {
        return String.class;
    }
}

class CustomTableCellRenderer extends DefaultTableCellRenderer {
    private String[][] correctTable;
    private boolean controlButtonClicked;
    private boolean continueButtonClicked;
    private boolean cancelButtonClicked;
    private Form f;
	private int cellChecked;
	private String lastText;

    public CustomTableCellRenderer(Form f) {
        super();
        this.f = f;
        this.controlButtonClicked = false;
        this.continueButtonClicked = false;
        this.cancelButtonClicked=false;
        this.lastText = null;
    }
    
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
		JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
		label.setOpaque(true);
		label.setHorizontalAlignment(SwingConstants.CENTER);
		correctTable = f.getCorrectTable();
		
		if(controlButtonClicked){
			String word = label.getText();
			
			if (word == null || word.isEmpty()) {
				label.setBackground(Color.WHITE);
			} 
			else {
				boolean correct = f.isInCorrectCategory(word, column);
				
				if (correct) {
					label.setBackground(new Color(100, 200, 100));
				} else {
					label.setBackground(new Color(255, 160, 170));
				}
			}
		}else if(continueButtonClicked){
			label.setBackground(Color.WHITE);
		}
		else if(cancelButtonClicked){
			if(label.getText().equals(lastText)){
				table.setValueAt(null, row, column);
				lastText = null;
			}
		}
		return label;
	}
	public void setLastText(String Text){
		this.lastText = Text;
	}
	
	public void setControlButtonClicked(boolean status){
		this.controlButtonClicked = status;
		this.continueButtonClicked = !status;
		this.cancelButtonClicked = !status;
	}
	public void setContinueButtonClicked(boolean status){
		this.continueButtonClicked = status;
		this.controlButtonClicked = !status;
		this.cancelButtonClicked = !status;
	}
	public void setCancelButtonClicked(boolean status){
		this.cancelButtonClicked = status;
		this.continueButtonClicked = !status;
		this.controlButtonClicked = !status;
	}
}

class LabelTransferHandler extends TransferHandler {

	Form f;

	public LabelTransferHandler(Form f){
		this.f = f;
	}

	public int getSourceActions(JComponent c) {
		return TransferHandler.COPY;
	}

	protected Transferable createTransferable(JComponent c) {
		JLabel label = (JLabel) c;
		return new StringSelection(label.getText());
	}

	protected void exportDone(JComponent source, Transferable data, int action) {
		if (action == TransferHandler.COPY) {
			JLabel label = (JLabel) source;
			f.setLastText(label.getText());
			label.setForeground(f.getWordsPanel().getBackground());
			label.setBackground(f.getWordsPanel().getBackground());
			f.getWordsPanel().updateUI();
			label.setToolTipText(null);
		}
	}
}

class TableTransferHandler extends TransferHandler {
    
	public boolean canImport(TransferHandler.TransferSupport support) {
		return support.isDataFlavorSupported(DataFlavor.stringFlavor);
	}

	public boolean importData(TransferHandler.TransferSupport support) {
		if (!canImport(support)) {
			return false;
		}

		JTable.DropLocation dl = (JTable.DropLocation) support.getDropLocation();
		int row = dl.getRow();
		int column = dl.getColumn();

		try {
			String data = (String) support.getTransferable().getTransferData(DataFlavor.stringFlavor);
			JTable table = (JTable) support.getComponent();
			if(table.getValueAt(row, column) == null){
				table.setValueAt(data, row, column);
				return true;
			}	
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}

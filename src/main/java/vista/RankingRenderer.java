package vista;

import java.awt.Component;

import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class RankingRenderer extends DefaultTableCellRenderer {

	private static final long serialVersionUID = 1L;

	private String nombreUsuario;

	public RankingRenderer() {
		setHorizontalAlignment(SwingConstants.CENTER);
	}

	@Override
	public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
			int row, int column) {
		super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

		Object nombreFila = table.getValueAt(row, 0);

		if (nombreUsuario != null && nombreUsuario.equals(nombreFila)) {
			setBackground(EstilosVista.AMARILLO);
			setForeground(EstilosVista.NEGRO);
			setFont(EstilosVista.FUENTE_TEXTO_NEGRITA);
		} else if (isSelected) {
			setBackground(table.getSelectionBackground());
			setForeground(table.getSelectionForeground());
			setFont(table.getFont());
		} else {
			setBackground(table.getBackground());
			setForeground(table.getForeground());
			setFont(table.getFont());
		}

		return this;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

}

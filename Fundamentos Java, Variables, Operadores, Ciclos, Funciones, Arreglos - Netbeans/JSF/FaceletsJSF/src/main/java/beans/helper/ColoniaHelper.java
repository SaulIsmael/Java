package beans.helper;

import beans.model.Colonia;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.model.SelectItem;
import jakarta.inject.Named;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SaulMansilla
 */
@RequestScoped
@Named
public class ColoniaHelper {

    public List<Colonia> getColonias() {
        List<Colonia> colonias = new ArrayList<>();

        int coloniaId = 1;
        Colonia colonia = new Colonia(coloniaId++, "Napoles", 3810);
        colonias.add(colonia);

        colonia = new Colonia(coloniaId++, "Polaco", 11530);
        colonias.add(colonia);

        colonia = new Colonia(coloniaId++, "Del Valle Centro", 3100);
        colonias.add(colonia);

        return colonias;

    }

    public int getColoniaIdPorNombre(String nombreColonia) {
        int coloniaId = 0;
        List<Colonia> colonias = this.getColonias();

        for (Colonia colonia : colonias) {
            if (colonia.getNombreColonia().equals(nombreColonia)) {
                coloniaId = colonia.getColoniaId();
                break;
            }
        }
        return coloniaId;

    }
    
    public int getColoniaIdPorCP(int codigoPostal){
        int coloniaId = 0;
        List<Colonia> colonias = this.getColonias();
        for(Colonia colonia: colonias){
            if(colonia.getCodigoPostal() == codigoPostal){
                coloniaId = colonia.getColoniaId();
                break;
            }
        
        }
        return coloniaId;
    }
    
    public List<SelectItem> getSelectItem(){
        List<SelectItem> selectItems = new ArrayList<>();
        List<Colonia> colonias = this.getColonias();
        for(Colonia colonia : colonias){
            SelectItem item = new SelectItem(colonia.getColoniaId(), colonia.getNombreColonia());
            selectItems.add(item);
        }

        return selectItems;
    }

    
    
    

}

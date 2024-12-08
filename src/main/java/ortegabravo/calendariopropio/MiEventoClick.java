
package ortegabravo.calendariopropio;

import java.awt.Component;
import java.awt.event.MouseEvent;



    public class MiEventoClick extends MouseEvent{

    public MiEventoClick(Component source, int id, long when, int modifiers, int x, int y, int xAbs, int yAbs, int clickCount, boolean popupTrigger, int button) {
        super(source, id, when, modifiers, x, y, xAbs, yAbs, clickCount, popupTrigger, button);
    }

    
    
    
    

}

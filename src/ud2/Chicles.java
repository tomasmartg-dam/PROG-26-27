package ud2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

/**
 * 
 * 
 * @author Tomás Martínez Gallo
 * 
 * 
 * 
 * 
 *         Chicles
 */
public class Chicles {
    public static int totalChicles(int chiclesComprados, int envoltorioOferta, int chiclesRegalo) {
        int totalChicles = 0;
        if (chiclesComprados < 0 || envoltorioOferta < 0 || chiclesRegalo < 0 || envoltorioOferta < chiclesRegalo) {
            return -1;
        } else if (envoltorioOferta == 0) {
            return chiclesComprados;
        } else {
            totalChicles = chiclesComprados;
            int envoltorios = chiclesComprados;
            while (envoltorios >= envoltorioOferta) {
                int oferta = envoltorios / envoltorioOferta;
                int regalo = oferta * chiclesRegalo;

                totalChicles += regalo;

                envoltorios = (envoltorios % envoltorioOferta) + regalo;
            }
        }

        return totalChicles;
    }

    public static void main(String[] args) {
        System.out.println(totalChicles(25, 5, 1));
        System.out.println(totalChicles(5, 5, 1));
        System.out.println(totalChicles(100, 10, 1));
        System.out.println(totalChicles(100, 0, 0));
        System.out.println(totalChicles(20, 2, 5));
        System.out.println(totalChicles(10, -1, 0));
        System.out.println(totalChicles(100, 10, 2));
    }

    @Test
    public void testChicles() {
        assertEquals(31, totalChicles(25, 5, 1));
    }

    @Test
    public void testChicles1() {
        assertEquals(31, totalChicles(25, 5, 1));
    }

    @Test
    public void testChicles2() {
    }

    @Test
    public void testChicles3() {
        assertEquals(31, totalChicles(25, 5, 1));
    }
}

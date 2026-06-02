package lab6.ex3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class AplicatieCuBursaTest {

    AplicatieCuBursa appCuBursa = new AplicatieCuBursa();

    @Test
    void sortTest1() {
        List<StudentBursier> lista = appCuBursa.genereaza();
        List<StudentBursier> sortata = appCuBursa.sorteaza(lista);

        assertNotNull(sortata);
        assertEquals(lista.size(), sortata.size());

        for (int i = 0; i < sortata.size() - 1; i++) {
            StudentBursier s1 = sortata.get(i);
            StudentBursier s2 = sortata.get(i + 1);

            int compFormatie = s1.getFormatieDeStudiu().compareTo(s2.getFormatieDeStudiu());
            if (compFormatie < 0) {
                continue;
            }
            if (compFormatie > 0) {
                fail("Formația de studiu nu este sortată corect la indexul " + i);
            }

            int compNume = s1.getNume().compareTo(s2.getNume());
            if (compNume < 0) continue;
            if (compNume > 0) fail("Numele nu este sortat corect la indexul " + i);

            int compPrenume = s1.getPrenume().compareTo(s2.getPrenume());
            if (compPrenume < 0) continue;
            if (compPrenume > 0) fail("Prenumele nu este sortat corect la indexul " + i);

            int compNota = Double.compare(s1.getNota(), s2.getNota());
            if (compNota < 0) continue;
            if (compNota > 0) fail("Nota nu este sortată corect la indexul " + i);

            int compBursa = Double.compare(s1.getCuantumBursa(), s2.getCuantumBursa());
            assertTrue(compBursa <= 0, "Cuantumul bursei nu este sortat corect la indexul " + i);
        }
    }
}
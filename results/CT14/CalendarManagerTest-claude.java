import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CalendarManagerTest {

    @Test
    public void testSaveTimeSlot_horario_valido_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(8, 16, "2024-06-15");
        assertTrue(result);
    }

    @Test
    public void testSaveTimeSlot_horario_valido_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(0, 21, "2024-03-20");
        assertTrue(result);
    }

    @Test
    public void testSaveTimeSlot_horario_valido_case3() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(10, 21, "2024-11-05");
        assertTrue(result);
    }

    @Test
    public void testSaveTimeSlot_hora_inicio_invalida_negativa_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(-10, 8, "2024-05-10");
        assertFalse(result);
    }

    @Test
    public void testSaveTimeSlot_hora_inicio_invalida_negativa_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(-1, 12, "2024-07-22");
        assertFalse(result);
    }

    @Test
    public void testSaveTimeSlot_hora_fim_invalida_maior_que_24_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(5, 25, "2024-04-18");
        assertFalse(result);
    }

    @Test
    public void testSaveTimeSlot_hora_fim_invalida_maior_que_24_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(10, 48, "2024-09-30");
        assertFalse(result);
    }

    @Test
    public void testSaveTimeSlot_hora_fim_menor_que_inicio_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(15, 5, "2024-02-14");
        assertFalse(result);
    }

    @Test
    public void testSaveTimeSlot_hora_fim_menor_que_inicio_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(23, 9, "2024-08-01");
        assertFalse(result);
    }

    @Test
    public void testSaveTimeSlot_data_invalida_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(8, 16, "data_invalida");
        assertFalse(result);
    }

    @Test
    public void testSaveTimeSlot_data_invalida_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(10, 13, "nao-e-uma-data");
        assertFalse(result);
    }

    @Test
    public void testSaveTimeSlot_limite_hora_inicio_zero_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(0, 21, "2024-06-01");
        assertTrue(result);
    }

    @Test
    public void testSaveTimeSlot_limite_hora_fim_24_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.saveTimeSlot(10, 24, "2024-10-10");
        assertTrue(result);
    }

    @Test
    public void testSetAvailability_slot_existente_disponivel_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.setAvailability(1, true);
        assertTrue(result);
    }

    @Test
    public void testSetAvailability_slot_existente_disponivel_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.setAvailability(500, true);
        assertTrue(result);
    }

    @Test
    public void testSetAvailability_slot_existente_indisponivel_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.setAvailability(200, false);
        assertTrue(result);
    }

    @Test
    public void testSetAvailability_slot_existente_indisponivel_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.setAvailability(750, false);
        assertTrue(result);
    }

    @Test
    public void testSetAvailability_slot_inexistente_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.setAvailability(-50, true);
        assertFalse(result);
    }

    @Test
    public void testSetAvailability_slot_inexistente_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.setAvailability(0, true);
        assertFalse(result);
    }

    @Test
    public void testSetAvailability_limite_slot_id_minimo_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.setAvailability(1, true);
        assertTrue(result);
    }

    @Test
    public void testSetAvailability_limite_slot_id_maximo_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.setAvailability(1000, false);
        assertTrue(result);
    }

    @Test
    public void testIsAvailable_slot_disponivel_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.isAvailable(1);
        assertTrue(result);
    }

    @Test
    public void testIsAvailable_slot_disponivel_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.isAvailable(500);
        assertTrue(result);
    }

    @Test
    public void testIsAvailable_slot_indisponivel_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.isAvailable(1001);
        assertFalse(result);
    }

    @Test
    public void testIsAvailable_slot_indisponivel_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.isAvailable(2000);
        assertFalse(result);
    }

    @Test
    public void testIsAvailable_slot_inexistente_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.isAvailable(-50);
        assertFalse(result);
    }

    @Test
    public void testIsAvailable_slot_inexistente_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.isAvailable(0);
        assertFalse(result);
    }

    @Test
    public void testIsAvailable_limite_slot_id_minimo_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.isAvailable(1);
        assertTrue(result);
    }

    @Test
    public void testUpdateTimeSlot_atualizacao_valida_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(1, 8, 16);
        assertTrue(result);
    }

    @Test
    public void testUpdateTimeSlot_atualizacao_valida_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(500, 0, 10);
        assertTrue(result);
    }

    @Test
    public void testUpdateTimeSlot_atualizacao_valida_case3() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(1000, 12, 23);
        assertTrue(result);
    }

    @Test
    public void testUpdateTimeSlot_slot_inexistente_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(-50, 8, 16);
        assertFalse(result);
    }

    @Test
    public void testUpdateTimeSlot_slot_inexistente_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(0, 10, 20);
        assertFalse(result);
    }

    @Test
    public void testUpdateTimeSlot_nova_hora_inicio_invalida_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(100, -5, 10);
        assertFalse(result);
    }

    @Test
    public void testUpdateTimeSlot_nova_hora_inicio_invalida_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(300, -1, 15);
        assertFalse(result);
    }

    @Test
    public void testUpdateTimeSlot_nova_hora_fim_invalida_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(200, 8, 25);
        assertFalse(result);
    }

    @Test
    public void testUpdateTimeSlot_nova_hora_fim_invalida_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(400, 10, 48);
        assertFalse(result);
    }

    @Test
    public void testUpdateTimeSlot_limite_hora_inicio_zero_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(50, 0, 12);
        assertTrue(result);
    }

    @Test
    public void testUpdateTimeSlot_limite_hora_fim_24_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.updateTimeSlot(75, 10, 24);
        assertTrue(result);
    }

    @Test
    public void testDeleteTimeSlot_slot_existente_removido_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.deleteTimeSlot(1);
        assertTrue(result);
    }

    @Test
    public void testDeleteTimeSlot_slot_existente_removido_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.deleteTimeSlot(500);
        assertTrue(result);
    }

    @Test
    public void testDeleteTimeSlot_slot_existente_removido_case3() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.deleteTimeSlot(999);
        assertTrue(result);
    }

    @Test
    public void testDeleteTimeSlot_slot_inexistente_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.deleteTimeSlot(-50);
        assertFalse(result);
    }

    @Test
    public void testDeleteTimeSlot_slot_inexistente_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.deleteTimeSlot(0);
        assertFalse(result);
    }

    @Test
    public void testDeleteTimeSlot_slot_id_muito_alto_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.deleteTimeSlot(1001);
        assertFalse(result);
    }

    @Test
    public void testDeleteTimeSlot_slot_id_muito_alto_case2() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.deleteTimeSlot(9999);
        assertFalse(result);
    }

    @Test
    public void testDeleteTimeSlot_limite_slot_id_minimo_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.deleteTimeSlot(1);
        assertTrue(result);
    }

    @Test
    public void testDeleteTimeSlot_limite_slot_id_maximo_case1() {
        CalendarManager manager = new CalendarManager();
        boolean result = manager.deleteTimeSlot(1000);
        assertTrue(result);
    }
}
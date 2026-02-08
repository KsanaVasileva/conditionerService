package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConditionerTest {

    @Test
    public void getCurrentTemperature() {
        Conditioner conditioner = new Conditioner(10, 30);

        assertEquals(10, conditioner.getCurrentTemperature());
        System.out.println("Текущая температура: " + conditioner.getCurrentTemperature());
    }

    @Test
    public void getMaxTemperature() {
        Conditioner conditioner = new Conditioner(10, 30);

        assertEquals(30, conditioner.getMaxTemperature());
        System.out.println("Максимальная температура: " + conditioner.getMaxTemperature());
    }


    @Test
    public void getMinTemperature() {
        Conditioner conditioner = new Conditioner(10, 30);

        assertEquals(10, conditioner.getMinTemperature());
        System.out.println("Минимальная температура: " + conditioner.getMinTemperature());
    }

    @Test
    public void setCurrentTemperatureBelowMaximum() {
        Conditioner conditioner = new Conditioner(10, 30);
        conditioner.setCurrentTemperature(15);

        assertEquals(15, conditioner.getCurrentTemperature());
        System.out.println("Заданная текущая температура: " + conditioner.getCurrentTemperature());
    }

    @Test
    public void setCurrentTemperatureBelowMinimum() {
        Conditioner conditioner = new Conditioner(10, 30);
        conditioner.setCurrentTemperature(9);

        assertEquals(10, conditioner.getCurrentTemperature());
        System.out.println("Заданная текущая температура: " + conditioner.getCurrentTemperature());
    }

    @Test
    public void setCurrentTemperature_AtMaximum() {
        Conditioner conditioner = new Conditioner(10, 30);
        conditioner.setCurrentTemperature(30); // граничное значение

        assertEquals(30, conditioner.getCurrentTemperature());
        System.out.println("Установка температуры на максимум (30): " + conditioner.getCurrentTemperature());
    }

    @Test
    public void setCurrentTemperature_AboveMaximum() {
        Conditioner conditioner = new Conditioner(10, 30);
        conditioner.setCurrentTemperature(35); // выше максимума

        assertEquals(10, conditioner.getCurrentTemperature()); // должна остаться начальная
        System.out.println("Попытка установить 35 (выше максимума 30): " + conditioner.getCurrentTemperature());
    }

    @Test
    public void increaseTemp50p() {
        Conditioner conditioner = new Conditioner(10, 30);

        // Начальная температура = 10
        conditioner.increaseTemp50p();

        assertEquals(15, conditioner.getCurrentTemperature()); // 10 * 3 / 2 = 15
        System.out.println("После увеличения на 50%: " + conditioner.getCurrentTemperature());
    }

    @Test
    public void increaseTemp50p_OddNumberRounding() {
        Conditioner conditioner = new Conditioner(10, 30);
        conditioner.setCurrentTemperature(11);
        conditioner.increaseTemp50p(); // 11 * 1.5 = 16.5 → 16

        assertEquals(16, conditioner.getCurrentTemperature());
        System.out.println("Увеличение 11 на 50% (округление вниз): " + conditioner.getCurrentTemperature());
    }

    @Test
    public void increaseTemp50p_WhenResultExceedsMaximum() {
        Conditioner conditioner = new Conditioner(10, 30);
        conditioner.setCurrentTemperature(25);
        conditioner.increaseTemp50p(); // 25 * 1.5 = 37.5, но максимум 30

        assertEquals(30, conditioner.getCurrentTemperature());
        System.out.println("Увеличение 25 на 50% (превышает максимум): " + conditioner.getCurrentTemperature());
    }

    @Test
    public void setToMaxTemp__AfterTemperatureWasChanged() {
        Conditioner conditioner = new Conditioner(10, 30);

        conditioner.setCurrentTemperature(15);
        conditioner.setToMaxTemp();

        assertEquals(30, conditioner.getCurrentTemperature());
        System.out.println("После установки на максимум из середины диапазона:  " + conditioner.getCurrentTemperature());
    }

    @Test
    public void setToMaxTemp_WhenAlreadyAtMax() {
        Conditioner conditioner = new Conditioner(10, 30);
        conditioner.setCurrentTemperature(30);
        conditioner.setToMaxTemp(); // повторная установка на максимум

        assertEquals(30, conditioner.getCurrentTemperature());
        System.out.println("После повторной установки на максимум (уже на максимуме): " + conditioner.getCurrentTemperature());
    }

    @Test
    public void multipleOperations_InSequence() {
        Conditioner conditioner = new Conditioner(10, 30);

        // 1. Начальное состояние
        assertEquals(10, conditioner.getCurrentTemperature());

        // 2. Установка нормальной температуры
        conditioner.setCurrentTemperature(20);
        assertEquals(20, conditioner.getCurrentTemperature());

        // 3. Увеличение на 50%
        conditioner.increaseTemp50p(); // 20 → 30
        assertEquals(30, conditioner.getCurrentTemperature());

        // 4. Попытка установить выше максимума
        conditioner.setCurrentTemperature(35); // должно игнорироваться
        assertEquals(30, conditioner.getCurrentTemperature());

        // 5. Установка на максимум (уже на максимуме)
        conditioner.setToMaxTemp();
        assertEquals(30, conditioner.getCurrentTemperature());

        System.out.println("Все операции выполнены, температура: " + conditioner.getCurrentTemperature());
    }
}
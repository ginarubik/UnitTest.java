package com.oop.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DrawerTest {

    @Test
    void drawerIsClosedByDefault() {
        Drawer drawer = new Drawer();
        assertFalse(drawer.isOpen());
    }

    @Test
    void drawerStartsEmpty() {
        Drawer drawer = new Drawer();
        assertEquals(0, drawer.getPapers());
    }

    @Test
    void openDrawer() {
        Drawer drawer = new Drawer();
        drawer.open();
        assertTrue(drawer.isOpen());
    }

    @Test
    void closeDrawer() {
        Drawer drawer = new Drawer();
        drawer.open();
        drawer.close();
        assertFalse(drawer.isOpen());
    }

    @Test
    void fillDrawerWhenOpen() {
        Drawer drawer = new Drawer();
        drawer.open();
        drawer.fill(10);
        assertEquals(10, drawer.getPapers());
    }

    @Test
    void emptyDrawerWhenOpen() {
        Drawer drawer = new Drawer();
        drawer.open();
        drawer.fill(5);
        drawer.empty();
        assertEquals(0, drawer.getPapers());
    }

    @Test
    void fillingClosedDrawerThrowsException() {
        Drawer drawer = new Drawer();
        assertThrows(IllegalStateException.class, () -> drawer.fill(5));
    }

    @Test
    void emptyingClosedDrawerThrowsException() {
        Drawer drawer = new Drawer();
        assertThrows(IllegalStateException.class, drawer::empty);
    }

    @Test
    void fillingWithNegativeAmountThrowsException() {
        Drawer drawer = new Drawer();
        drawer.open();
        assertThrows(IllegalArgumentException.class, () -> drawer.fill(-3));
    }

    @Test
    void fillingWithZeroThrowsException() {
        Drawer drawer = new Drawer();
        drawer.open();
        assertThrows(IllegalArgumentException.class, () -> drawer.fill(0));
    }
}

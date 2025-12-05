package com.kanthi;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class KanthiControllerTest {

    @Test
    public void testIndex() {
        KanthiController controller = new KanthiController();
        Model model = new ConcurrentModel();
        String view = controller.index(model);

        assertEquals("index", view);
        assertEquals("Welcome to Kanthi App", model.getAttribute("msg"));
    }
}

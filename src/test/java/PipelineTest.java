/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import static com.mycompany.jenkinspipeline.JenkinsPipeline.dia_laboral;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author tarde
 */
public class PipelineTest {
    
    public PipelineTest() {
    }

@Test
    public void test_ficticio() {
        assertEquals(dia_laboral("ficticio"), false);
    }
}

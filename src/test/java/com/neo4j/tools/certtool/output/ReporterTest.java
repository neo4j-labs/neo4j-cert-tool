package com.neo4j.tools.certtool.output;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Checks what {@code --verbose} lets through that is silent otherwise. */
class ReporterTest {

    @Test
    void debugIsSilentWithoutVerbose() {
        var captured = new ByteArrayOutputStream();
        var reporter = new Reporter(
                new PrintStream(new ByteArrayOutputStream()), new PrintStream(captured), false);

        reporter.debug("why the notice did not run");

        assertFalse(captured.toString().contains("notice"), captured.toString());
    }

    @Test
    void debugReachesStandardErrorWithVerbose() {
        var captured = new ByteArrayOutputStream();
        var reporter = new Reporter(
                new PrintStream(new ByteArrayOutputStream()), new PrintStream(captured), false, true);

        reporter.debug("why the notice did not run");

        assertTrue(captured.toString().contains("Note: why the notice did not run"));
    }

    @Test
    void warnIsAlwaysPrintedWhateverTheVerbosity() {
        var captured = new ByteArrayOutputStream();
        var reporter = new Reporter(
                new PrintStream(new ByteArrayOutputStream()), new PrintStream(captured), false);

        reporter.warn("a problem");

        assertEquals("Warning: a problem" + System.lineSeparator(), captured.toString());
    }
}

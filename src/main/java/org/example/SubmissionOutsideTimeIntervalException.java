package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SubmissionOutsideTimeIntervalException extends RuntimeException {
    private LocalDateTime timestamp;

    // constructorul primeste timestampul la care s a produs eroarea
    public SubmissionOutsideTimeIntervalException(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    // metoda toString returneaza timestampul erorii formatat
    // va fi folosit in Platform pt formularea mesajului de eroare care va fi scris in console.out
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");
        return timestamp.format(formatter);
    }
}

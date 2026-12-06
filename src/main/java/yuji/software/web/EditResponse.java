package yuji.software.web;

import yuji.software.model.ISBN;

import java.time.LocalDate;

record EditResponse(
        String message,
        ISBN isbn,
        String title,
        String author,
        String series,
        Integer volume,
        String category,
        LocalDate buyTime
) {
}

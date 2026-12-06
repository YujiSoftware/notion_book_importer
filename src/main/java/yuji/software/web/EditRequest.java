package yuji.software.web;

import yuji.software.model.ISBN;

import java.time.LocalDate;

record EditRequest(
        ISBN isbn,
        String title,
        String author,
        String series,
        Integer volume,
        String category,
        LocalDate buyTime
) {
    EditRequest {
        author = (author != null && !author.isEmpty()) ? author : null;
        series = (series != null && !series.isEmpty()) ? series : null;
        category = (category != null && !category.isEmpty()) ? category : null;
    }
}

private static final Logger logger = LoggerFactory.getLogger(DocumentValidator.class);

public ValidationResult validate(Document doc) {
    try {
        if (doc == null) {
            // FIX: expected validation failure
            logger.warn("Validation failed: Document is null");
            return ValidationResult.failure("Document is null");
        }

        String content = doc.extractContent();

        if (content == null || content.isEmpty()) {
            // FIX: expected validation failure
            logger.warn("Validation failed: Empty content");
            return ValidationResult.failure("Empty content");
        }

        return runValidationRules(content);

    } catch (Exception e) {
        // FIX: log properly instead of printStackTrace
        logger.error("Unexpected error during validation", e);
        throw e; // FIX: do not swallow unexpected errors
    }
}

public void validateBatch(List<Document> docs) {
    for (Document doc : docs) {
        try {
            ValidationResult r = validate(doc);

            // FIX: null check before calling isValid to avoid NullPointerException
            if (r != null && r.isValid()) {
                saveResult(r);
            }

        } catch (Exception e) {
            // FIX: log instead of silently swallowing exception
            logger.error("Error processing document in batch", e);
        }
    }
}
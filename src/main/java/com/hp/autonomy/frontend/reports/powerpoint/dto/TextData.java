/*
 * Copyright 2017-2018 Open Text.
 *
 * Licensed under the MIT License (the "License"); you may not use this file
 * except in compliance with the License.
 *
 * The only warranties for products and services of Open Text and its affiliates
 * and licensors ("Open Text") are as may be set forth in the express warranty
 * statements accompanying such products and services. Nothing herein should be
 * construed as constituting an additional warranty. Open Text shall not be
 * liable for technical or editorial errors or omissions contained herein. The
 * information contained herein is subject to change without notice.
 */

package com.hp.autonomy.frontend.reports.powerpoint.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.jackson.Jacksonized;

/**
 * DTO to represent text data to use in reports.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TextData implements ComposableElement {

    /**
     * Array of individual text elements. There isn't an implicit newline after each block of text, to allow you to
     * put differently-formatted text elements adjacent to each other.
     */
    private Paragraph[] text;

    /**
     * DTO representing a single block of text with specific formatting.
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Jacksonized
    public static class Paragraph {

        /** Whether to render the text in bold. */
        private boolean bold;

        /** Whether to render the text in italic. */
        private boolean italic;

        /** The text to write. You can insert '\n' newlines for newlines. There isn't an implicit newline at the end. */
        @Builder.Default
        private String text = "\n";

        /** The font colour. */
        @Builder.Default
        private String color = "#000000";

        /** The font size. */
        @Builder.Default
        private double fontSize = 12;
    }

}

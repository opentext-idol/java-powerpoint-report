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

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

/**
 * A DTO representing a composite report consisting of one or more children.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportData {

    /** An array of child visualizations to render. */
    private Child[] children;

    /**
     * A DTO representing an individual visualization to render in a report, with bounds and an optional title.
     */
    @Data
    @EqualsAndHashCode(callSuper = true)
    @NoArgsConstructor
    @SuperBuilder
    @Jacksonized
    public static class Child extends Anchor {
        /** Optional title. */
        private String title;

        /** Optional margin, can be set to zero if you don't want space around the visualizations. */
        @Builder.Default
        private double margin = 3;

        /** Optional text margin, will be used to vertically separate the title from the visualization if the title is specified. */
        @Builder.Default
        private double textMargin = 5;

        /** Font size for the optional title. */
        @Builder.Default
        private double fontSize = 12;

        /** Font family for the optional title.  */
        private String fontFamily;

        public Child(final double x, final double y, final double width, final double height, final String title, final double margin, final double textMargin, final double fontSize, final String fontFamily, final ComposableElement data) {
            super(x, y, width, height);
            this.title = title;
            this.margin = margin;
            this.textMargin = textMargin;
            this.fontSize = fontSize;
            this.fontFamily = fontFamily;
            this.data = data;
        }

        /** Data to use describing the child visualization. */
        @JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXTERNAL_PROPERTY, property = "type")
        @JsonSubTypes({
                @JsonSubTypes.Type(name = "dategraph", value = DategraphData.class),
                @JsonSubTypes.Type(name = "list", value = ListData.class),
                @JsonSubTypes.Type(name = "map", value = MapData.class),
                @JsonSubTypes.Type(name = "sunburst", value = SunburstData.class),
                @JsonSubTypes.Type(name = "table", value = TableData.class),
                @JsonSubTypes.Type(name = "text", value = TextData.class),
                @JsonSubTypes.Type(name = "topicmap", value = TopicMapData.class)
        })
        private ComposableElement data;
    }

}

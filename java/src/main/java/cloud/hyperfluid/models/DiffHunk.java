// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A run of changed lines with their context.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DiffHunk {
    @JsonProperty("lines")
    private List<DiffLine> lines;

    @JsonProperty("new_lines")
    private Integer newLines;

    @JsonProperty("new_start")
    private Integer newStart;

    @JsonProperty("old_lines")
    private Integer oldLines;

    @JsonProperty("old_start")
    private Integer oldStart;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DiffHunk() {}

    private DiffHunk(Builder builder) {
        this.lines = Utils.copyList(builder.lines);
        this.newLines = builder.newLines;
        this.newStart = builder.newStart;
        this.oldLines = builder.oldLines;
        this.oldStart = builder.oldStart;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DiffHunk}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.lines = Utils.mutableList(lines);
        builder.newLines = newLines;
        builder.newStart = newStart;
        builder.oldLines = oldLines;
        builder.oldStart = oldStart;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code lines} property.
     *
     * @return the value, never null
     */
    public List<DiffLine> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * The {@code new_lines} property.
     *
     * @return the value, never null
     */
    public Integer newLines() {
        return Utils.required(newLines, "new_lines");
    }

    /**
     * The {@code new_start} property.
     *
     * @return the value, never null
     */
    public Integer newStart() {
        return Utils.required(newStart, "new_start");
    }

    /**
     * The {@code old_lines} property.
     *
     * @return the value, never null
     */
    public Integer oldLines() {
        return Utils.required(oldLines, "old_lines");
    }

    /**
     * The first line of the hunk on each side, from 1 (0 when that side is empty).
     *
     * @return the value, never null
     */
    public Integer oldStart() {
        return Utils.required(oldStart, "old_start");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DiffHunk that = (DiffHunk) o;
        return Objects.equals(lines, that.lines)
                && Objects.equals(newLines, that.newLines)
                && Objects.equals(newStart, that.newStart)
                && Objects.equals(oldLines, that.oldLines)
                && Objects.equals(oldStart, that.oldStart)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lines, newLines, newStart, oldLines, oldStart, additionalProperties);
    }

    @Override
    public String toString() {
        return "DiffHunk{"
                + "lines="
                + lines
                + ", newLines="
                + newLines
                + ", newStart="
                + newStart
                + ", oldLines="
                + oldLines
                + ", oldStart="
                + oldStart
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DiffHunk}. */
    public static final class Builder {
        private List<DiffLine> lines;
        private Integer newLines;
        private Integer newStart;
        private Integer oldLines;
        private Integer oldStart;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code lines} property.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<DiffLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(DiffLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * The {@code new_lines} property.
         *
         * @param newLines the value
         * @return this builder
         */
        public Builder newLines(Integer newLines) {
            this.newLines = newLines;
            return this;
        }

        /**
         * The {@code new_start} property.
         *
         * @param newStart the value
         * @return this builder
         */
        public Builder newStart(Integer newStart) {
            this.newStart = newStart;
            return this;
        }

        /**
         * The {@code old_lines} property.
         *
         * @param oldLines the value
         * @return this builder
         */
        public Builder oldLines(Integer oldLines) {
            this.oldLines = oldLines;
            return this;
        }

        /**
         * The first line of the hunk on each side, from 1 (0 when that side is empty).
         *
         * @param oldStart the value
         * @return this builder
         */
        public Builder oldStart(Integer oldStart) {
            this.oldStart = oldStart;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code DiffHunk}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DiffHunk build() {
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(newLines, "new_lines");
            Utils.checkRequired(newStart, "new_start");
            Utils.checkRequired(oldLines, "old_lines");
            Utils.checkRequired(oldStart, "old_start");
            return new DiffHunk(this);
        }
    }

    /**
     * Parse {@code json} as {@code DiffHunk}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DiffHunk fromJson(String json) {
        return Utils.parse(json, DiffHunk.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}

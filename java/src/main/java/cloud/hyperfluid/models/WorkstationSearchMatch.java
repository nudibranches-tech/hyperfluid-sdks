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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * One line that matched.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkstationSearchMatch {
    @JsonProperty("column")
    private Integer column;

    @JsonProperty("line")
    private Integer line;

    @JsonProperty("path")
    private String path;

    @JsonProperty("preview")
    private String preview;

    @JsonProperty("preview_truncated")
    private Boolean previewTruncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationSearchMatch() {}

    private WorkstationSearchMatch(Builder builder) {
        this.column = builder.column;
        this.line = builder.line;
        this.path = builder.path;
        this.preview = builder.preview;
        this.previewTruncated = builder.previewTruncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationSearchMatch}.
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
        builder.column = column;
        builder.line = line;
        builder.path = path;
        builder.preview = preview;
        builder.previewTruncated = previewTruncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 1-based BYTE offset of the first match in the line (git's <code>--column</code>); the client
     * converts it for display.
     *
     * @return the value, never null
     */
    public Integer column() {
        return Utils.required(column, "column");
    }

    /**
     * 1-based line number.
     *
     * @return the value, never null
     */
    public Integer line() {
        return Utils.required(line, "line");
    }

    /**
     * Repo-relative path of the file.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The line, cut to 300 characters, without its line break.
     *
     * @return the value, never null
     */
    public String preview() {
        return Utils.required(preview, "preview");
    }

    /**
     * The line was longer than the preview.
     *
     * @return the value, never null
     */
    public Boolean previewTruncated() {
        return Utils.required(previewTruncated, "preview_truncated");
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
        WorkstationSearchMatch that = (WorkstationSearchMatch) o;
        return Objects.equals(column, that.column)
                && Objects.equals(line, that.line)
                && Objects.equals(path, that.path)
                && Objects.equals(preview, that.preview)
                && Objects.equals(previewTruncated, that.previewTruncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(column, line, path, preview, previewTruncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationSearchMatch{"
                + "column="
                + column
                + ", line="
                + line
                + ", path="
                + path
                + ", preview="
                + preview
                + ", previewTruncated="
                + previewTruncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationSearchMatch}. */
    public static final class Builder {
        private Integer column;
        private Integer line;
        private String path;
        private String preview;
        private Boolean previewTruncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 1-based BYTE offset of the first match in the line (git's <code>--column</code>); the
         * client converts it for display.
         *
         * @param column the value
         * @return this builder
         */
        public Builder column(Integer column) {
            this.column = column;
            return this;
        }

        /**
         * 1-based line number.
         *
         * @param line the value
         * @return this builder
         */
        public Builder line(Integer line) {
            this.line = line;
            return this;
        }

        /**
         * Repo-relative path of the file.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The line, cut to 300 characters, without its line break.
         *
         * @param preview the value
         * @return this builder
         */
        public Builder preview(String preview) {
            this.preview = preview;
            return this;
        }

        /**
         * The line was longer than the preview.
         *
         * @param previewTruncated the value
         * @return this builder
         */
        public Builder previewTruncated(Boolean previewTruncated) {
            this.previewTruncated = previewTruncated;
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
         * The {@code WorkstationSearchMatch}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationSearchMatch build() {
            Utils.checkRequired(column, "column");
            Utils.checkRequired(line, "line");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(preview, "preview");
            Utils.checkRequired(previewTruncated, "preview_truncated");
            return new WorkstationSearchMatch(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationSearchMatch}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationSearchMatch fromJson(String json) {
        return Utils.parse(json, WorkstationSearchMatch.class);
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

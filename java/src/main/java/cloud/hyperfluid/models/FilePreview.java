// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FilePreview {
    @JsonProperty("format")
    private ImportFileFormat format;

    @JsonProperty("separator")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> separator = JsonField.missing();

    @JsonProperty("sheets")
    private List<SheetPreview> sheets;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FilePreview() {}

    private FilePreview(Builder builder) {
        this.format = builder.format;
        this.separator = builder.separator;
        this.sheets = Utils.copyList(builder.sheets);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FilePreview}.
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
        builder.format = format;
        builder.separator = separator;
        builder.sheets = Utils.mutableList(sheets);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code format} property.
     *
     * @return the value, never null
     */
    public ImportFileFormat format() {
        return Utils.required(format, "format");
    }

    /**
     * CSV only: the delimiter used — the one sent, or the one guessed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> separator() {
        return separator.asOptional();
    }

    /**
     * One entry per worksheet, in workbook order; a single entry, with no name, for a CSV.
     *
     * @return the value, never null
     */
    public List<SheetPreview> sheets() {
        return Utils.required(sheets, "sheets");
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
        FilePreview that = (FilePreview) o;
        return Objects.equals(format, that.format)
                && Objects.equals(separator, that.separator)
                && Objects.equals(sheets, that.sheets)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(format, separator, sheets, additionalProperties);
    }

    @Override
    public String toString() {
        return "FilePreview{"
                + "format="
                + format
                + ", separator="
                + separator
                + ", sheets="
                + sheets
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FilePreview}. */
    public static final class Builder {
        private ImportFileFormat format;
        private JsonField<String> separator = JsonField.missing();
        private List<SheetPreview> sheets;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code format} property.
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(ImportFileFormat format) {
            this.format = format;
            return this;
        }

        /**
         * CSV only: the delimiter used — the one sent, or the one guessed.
         *
         * @param separator the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder separator(String separator) {
            this.separator = JsonField.ofNullable(separator);
            return this;
        }

        /**
         * One entry per worksheet, in workbook order; a single entry, with no name, for a CSV.
         *
         * @param sheets the value
         * @return this builder
         */
        public Builder sheets(List<SheetPreview> sheets) {
            this.sheets = Utils.mutableList(sheets);
            return this;
        }

        /**
         * Adds an item to {@code sheets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSheetsItem(SheetPreview item) {
            if (this.sheets == null) {
                this.sheets = new ArrayList<>();
            }
            this.sheets.add(item);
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
         * The {@code FilePreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FilePreview build() {
            Utils.checkRequired(format, "format");
            Utils.checkRequired(sheets, "sheets");
            return new FilePreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code FilePreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FilePreview fromJson(String json) {
        return Utils.parse(json, FilePreview.class);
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

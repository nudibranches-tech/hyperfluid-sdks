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

/**
 * What the Assistant is told about a file: never the file itself.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FileSummary {
    @JsonProperty("columns")
    private List<FileColumn> columns;

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("format")
    private IntakeFormat format;

    @JsonProperty("more_columns")
    private Integer moreColumns;

    @JsonProperty("row_count")
    private Long rowCount;

    @JsonProperty("samples")
    private List<List<String>> samples;

    @JsonProperty("sheet")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sheet = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FileSummary() {}

    private FileSummary(Builder builder) {
        this.columns = Utils.copyList(builder.columns);
        this.fileName = builder.fileName;
        this.format = builder.format;
        this.moreColumns = builder.moreColumns;
        this.rowCount = builder.rowCount;
        this.samples = Utils.copyList(builder.samples);
        this.sheet = builder.sheet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FileSummary}.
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
        builder.columns = Utils.mutableList(columns);
        builder.fileName = fileName;
        builder.format = format;
        builder.moreColumns = moreColumns;
        builder.rowCount = rowCount;
        builder.samples = Utils.mutableList(samples);
        builder.sheet = sheet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code columns} property.
     *
     * @return the value, never null
     */
    public List<FileColumn> columns() {
        return Utils.required(columns, "columns");
    }

    /**
     * The {@code file_name} property.
     *
     * @return the value, never null
     */
    public String fileName() {
        return Utils.required(fileName, "file_name");
    }

    /**
     * The {@code format} property.
     *
     * @return the value, never null
     */
    public IntakeFormat format() {
        return Utils.required(format, "format");
    }

    /**
     * Columns left out of <code>columns</code> (a sheet wider than [<code>COLUMNS_MAX</code>]).
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> moreColumns() {
        return Optional.ofNullable(moreColumns);
    }

    /**
     * Data rows, header excluded.
     *
     * @return the value, never null
     */
    public Long rowCount() {
        return Utils.required(rowCount, "row_count");
    }

    /**
     * The first rows, one value per column of <code>columns</code> (<code>null</code> for an empty
     * cell).
     *
     * @return the value, never null
     */
    public List<List<String>> samples() {
        return Utils.required(samples, "samples");
    }

    /**
     * The worksheet read, for a workbook (its first one).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sheet() {
        return sheet.asOptional();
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
        FileSummary that = (FileSummary) o;
        return Objects.equals(columns, that.columns)
                && Objects.equals(fileName, that.fileName)
                && Objects.equals(format, that.format)
                && Objects.equals(moreColumns, that.moreColumns)
                && Objects.equals(rowCount, that.rowCount)
                && Objects.equals(samples, that.samples)
                && Objects.equals(sheet, that.sheet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                columns,
                fileName,
                format,
                moreColumns,
                rowCount,
                samples,
                sheet,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FileSummary{"
                + "columns="
                + columns
                + ", fileName="
                + fileName
                + ", format="
                + format
                + ", moreColumns="
                + moreColumns
                + ", rowCount="
                + rowCount
                + ", samples="
                + samples
                + ", sheet="
                + sheet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FileSummary}. */
    public static final class Builder {
        private List<FileColumn> columns;
        private String fileName;
        private IntakeFormat format;
        private Integer moreColumns;
        private Long rowCount;
        private List<List<String>> samples;
        private JsonField<String> sheet = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code columns} property.
         *
         * @param columns the value
         * @return this builder
         */
        public Builder columns(List<FileColumn> columns) {
            this.columns = Utils.mutableList(columns);
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(FileColumn item) {
            if (this.columns == null) {
                this.columns = new ArrayList<>();
            }
            this.columns.add(item);
            return this;
        }

        /**
         * The {@code file_name} property.
         *
         * @param fileName the value
         * @return this builder
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * The {@code format} property.
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(IntakeFormat format) {
            this.format = format;
            return this;
        }

        /**
         * Columns left out of <code>columns</code> (a sheet wider than [<code>COLUMNS_MAX</code>]).
         *
         * @param moreColumns the value
         * @return this builder
         */
        public Builder moreColumns(Integer moreColumns) {
            this.moreColumns = moreColumns;
            return this;
        }

        /**
         * Data rows, header excluded.
         *
         * @param rowCount the value
         * @return this builder
         */
        public Builder rowCount(Long rowCount) {
            this.rowCount = rowCount;
            return this;
        }

        /**
         * The first rows, one value per column of <code>columns</code> (<code>null</code> for an
         * empty cell).
         *
         * @param samples the value
         * @return this builder
         */
        public Builder samples(List<List<String>> samples) {
            this.samples = Utils.mutableList(samples);
            return this;
        }

        /**
         * Adds an item to {@code samples}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSamplesItem(List<String> item) {
            if (this.samples == null) {
                this.samples = new ArrayList<>();
            }
            this.samples.add(item);
            return this;
        }

        /**
         * The worksheet read, for a workbook (its first one).
         *
         * @param sheet the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sheet(String sheet) {
            this.sheet = JsonField.ofNullable(sheet);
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
         * The {@code FileSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FileSummary build() {
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(fileName, "file_name");
            Utils.checkRequired(format, "format");
            Utils.checkRequired(rowCount, "row_count");
            Utils.checkRequired(samples, "samples");
            return new FileSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code FileSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FileSummary fromJson(String json) {
        return Utils.parse(json, FileSummary.class);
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

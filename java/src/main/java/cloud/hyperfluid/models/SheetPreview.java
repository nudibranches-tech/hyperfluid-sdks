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
public final class SheetPreview {
    @JsonProperty("columns")
    private List<ImportedColumn> columns;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("first_row")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> firstRow = JsonField.missing();

    @JsonProperty("header_row")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> headerRow = JsonField.missing();

    @JsonProperty("last_row")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> lastRow = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("rows")
    private List<List<String>> rows;

    @JsonProperty("total_rows")
    private Long totalRows;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SheetPreview() {}

    private SheetPreview(Builder builder) {
        this.columns = Utils.copyList(builder.columns);
        this.error = builder.error;
        this.firstRow = builder.firstRow;
        this.headerRow = builder.headerRow;
        this.lastRow = builder.lastRow;
        this.name = builder.name;
        this.rows = Utils.copyList(builder.rows);
        this.totalRows = builder.totalRows;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SheetPreview}.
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
        builder.error = error;
        builder.firstRow = firstRow;
        builder.headerRow = headerRow;
        builder.lastRow = lastRow;
        builder.name = name;
        builder.rows = Utils.mutableList(rows);
        builder.totalRows = totalRows;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The columns the table would get.
     *
     * @return the value, never null
     */
    public List<ImportedColumn> columns() {
        return Utils.required(columns, "columns");
    }

    /**
     * Why this sheet cannot be imported (empty, header row out of range…). The other fields are
     * empty when set.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * 1-based rows spanned by the sheet: the valid values of <code>header_row</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> firstRow() {
        return firstRow.asOptional();
    }

    /**
     * 1-based row number of the header, detected or as sent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> headerRow() {
        return headerRow.asOptional();
    }

    /**
     * The {@code last_row} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> lastRow() {
        return lastRow.asOptional();
    }

    /**
     * The sheet name; <code>null</code> for a CSV.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The first data rows, one value per column, as displayed text.
     *
     * @return the value, never null
     */
    public List<List<String>> rows() {
        return Utils.required(rows, "rows");
    }

    /**
     * Data rows in total.
     *
     * @return the value, never null
     */
    public Long totalRows() {
        return Utils.required(totalRows, "total_rows");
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
        SheetPreview that = (SheetPreview) o;
        return Objects.equals(columns, that.columns)
                && Objects.equals(error, that.error)
                && Objects.equals(firstRow, that.firstRow)
                && Objects.equals(headerRow, that.headerRow)
                && Objects.equals(lastRow, that.lastRow)
                && Objects.equals(name, that.name)
                && Objects.equals(rows, that.rows)
                && Objects.equals(totalRows, that.totalRows)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                columns,
                error,
                firstRow,
                headerRow,
                lastRow,
                name,
                rows,
                totalRows,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SheetPreview{"
                + "columns="
                + columns
                + ", error="
                + error
                + ", firstRow="
                + firstRow
                + ", headerRow="
                + headerRow
                + ", lastRow="
                + lastRow
                + ", name="
                + name
                + ", rows="
                + rows
                + ", totalRows="
                + totalRows
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SheetPreview}. */
    public static final class Builder {
        private List<ImportedColumn> columns;
        private JsonField<String> error = JsonField.missing();
        private JsonField<Integer> firstRow = JsonField.missing();
        private JsonField<Integer> headerRow = JsonField.missing();
        private JsonField<Integer> lastRow = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private List<List<String>> rows;
        private Long totalRows;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The columns the table would get.
         *
         * @param columns the value
         * @return this builder
         */
        public Builder columns(List<ImportedColumn> columns) {
            this.columns = Utils.mutableList(columns);
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(ImportedColumn item) {
            if (this.columns == null) {
                this.columns = new ArrayList<>();
            }
            this.columns.add(item);
            return this;
        }

        /**
         * Why this sheet cannot be imported (empty, header row out of range…). The other fields are
         * empty when set.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * 1-based rows spanned by the sheet: the valid values of <code>header_row</code>.
         *
         * @param firstRow the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder firstRow(Integer firstRow) {
            this.firstRow = JsonField.ofNullable(firstRow);
            return this;
        }

        /**
         * 1-based row number of the header, detected or as sent.
         *
         * @param headerRow the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder headerRow(Integer headerRow) {
            this.headerRow = JsonField.ofNullable(headerRow);
            return this;
        }

        /**
         * The {@code last_row} property.
         *
         * @param lastRow the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRow(Integer lastRow) {
            this.lastRow = JsonField.ofNullable(lastRow);
            return this;
        }

        /**
         * The sheet name; <code>null</code> for a CSV.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The first data rows, one value per column, as displayed text.
         *
         * @param rows the value
         * @return this builder
         */
        public Builder rows(List<List<String>> rows) {
            this.rows = Utils.mutableList(rows);
            return this;
        }

        /**
         * Adds an item to {@code rows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRowsItem(List<String> item) {
            if (this.rows == null) {
                this.rows = new ArrayList<>();
            }
            this.rows.add(item);
            return this;
        }

        /**
         * Data rows in total.
         *
         * @param totalRows the value
         * @return this builder
         */
        public Builder totalRows(Long totalRows) {
            this.totalRows = totalRows;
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
         * The {@code SheetPreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SheetPreview build() {
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(rows, "rows");
            Utils.checkRequired(totalRows, "total_rows");
            return new SheetPreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code SheetPreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SheetPreview fromJson(String json) {
        return Utils.parse(json, SheetPreview.class);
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

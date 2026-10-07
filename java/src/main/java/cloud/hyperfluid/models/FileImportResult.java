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
public final class FileImportResult {
    @JsonProperty("appended")
    private Boolean appended;

    @JsonProperty("columns")
    private List<ImportedColumn> columns;

    @JsonProperty("format")
    private ImportFileFormat format;

    @JsonProperty("rows_imported")
    private Long rowsImported;

    @JsonProperty("schema_full_name")
    private String schemaFullName;

    @JsonProperty("sheet")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sheet = JsonField.missing();

    @JsonProperty("table_name")
    private String tableName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FileImportResult() {}

    private FileImportResult(Builder builder) {
        this.appended = builder.appended;
        this.columns = Utils.copyList(builder.columns);
        this.format = builder.format;
        this.rowsImported = builder.rowsImported;
        this.schemaFullName = builder.schemaFullName;
        this.sheet = builder.sheet;
        this.tableName = builder.tableName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FileImportResult}.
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
        builder.appended = appended;
        builder.columns = Utils.mutableList(columns);
        builder.format = format;
        builder.rowsImported = rowsImported;
        builder.schemaFullName = schemaFullName;
        builder.sheet = sheet;
        builder.tableName = tableName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>true</code> if the rows were appended to a table that already existed.
     *
     * @return the value, never null
     */
    public Boolean appended() {
        return Utils.required(appended, "appended");
    }

    /**
     * The {@code columns} property.
     *
     * @return the value, never null
     */
    public List<ImportedColumn> columns() {
        return Utils.required(columns, "columns");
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
     * The {@code rows_imported} property.
     *
     * @return the value, never null
     */
    public Long rowsImported() {
        return Utils.required(rowsImported, "rows_imported");
    }

    /**
     * <code>catalog.schema</code> the table lives in.
     *
     * @return the value, never null
     */
    public String schemaFullName() {
        return Utils.required(schemaFullName, "schema_full_name");
    }

    /**
     * The sheet imported, for a workbook.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sheet() {
        return sheet.asOptional();
    }

    /**
     * The {@code table_name} property.
     *
     * @return the value, never null
     */
    public String tableName() {
        return Utils.required(tableName, "table_name");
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
        FileImportResult that = (FileImportResult) o;
        return Objects.equals(appended, that.appended)
                && Objects.equals(columns, that.columns)
                && Objects.equals(format, that.format)
                && Objects.equals(rowsImported, that.rowsImported)
                && Objects.equals(schemaFullName, that.schemaFullName)
                && Objects.equals(sheet, that.sheet)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appended,
                columns,
                format,
                rowsImported,
                schemaFullName,
                sheet,
                tableName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FileImportResult{"
                + "appended="
                + appended
                + ", columns="
                + columns
                + ", format="
                + format
                + ", rowsImported="
                + rowsImported
                + ", schemaFullName="
                + schemaFullName
                + ", sheet="
                + sheet
                + ", tableName="
                + tableName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FileImportResult}. */
    public static final class Builder {
        private Boolean appended;
        private List<ImportedColumn> columns;
        private ImportFileFormat format;
        private Long rowsImported;
        private String schemaFullName;
        private JsonField<String> sheet = JsonField.missing();
        private String tableName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>true</code> if the rows were appended to a table that already existed.
         *
         * @param appended the value
         * @return this builder
         */
        public Builder appended(Boolean appended) {
            this.appended = appended;
            return this;
        }

        /**
         * The {@code columns} property.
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
         * The {@code rows_imported} property.
         *
         * @param rowsImported the value
         * @return this builder
         */
        public Builder rowsImported(Long rowsImported) {
            this.rowsImported = rowsImported;
            return this;
        }

        /**
         * <code>catalog.schema</code> the table lives in.
         *
         * @param schemaFullName the value
         * @return this builder
         */
        public Builder schemaFullName(String schemaFullName) {
            this.schemaFullName = schemaFullName;
            return this;
        }

        /**
         * The sheet imported, for a workbook.
         *
         * @param sheet the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sheet(String sheet) {
            this.sheet = JsonField.ofNullable(sheet);
            return this;
        }

        /**
         * The {@code table_name} property.
         *
         * @param tableName the value
         * @return this builder
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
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
         * The {@code FileImportResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FileImportResult build() {
            Utils.checkRequired(appended, "appended");
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(format, "format");
            Utils.checkRequired(rowsImported, "rows_imported");
            Utils.checkRequired(schemaFullName, "schema_full_name");
            Utils.checkRequired(tableName, "table_name");
            return new FileImportResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code FileImportResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FileImportResult fromJson(String json) {
        return Utils.parse(json, FileImportResult.class);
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

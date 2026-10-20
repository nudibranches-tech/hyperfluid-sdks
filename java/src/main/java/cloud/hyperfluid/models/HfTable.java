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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HfTable {
    @JsonProperty("catalog_name")
    private String catalogName;

    @JsonProperty("columns")
    private List<HfCollumn> columns;

    @JsonProperty("is_view")
    private Boolean isView;

    @JsonProperty("schema_name")
    private String schemaName;

    @JsonProperty("table_name")
    private String tableName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HfTable() {}

    private HfTable(Builder builder) {
        this.catalogName = builder.catalogName;
        this.columns = Utils.copyList(builder.columns);
        this.isView = builder.isView;
        this.schemaName = builder.schemaName;
        this.tableName = builder.tableName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HfTable}.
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
        builder.catalogName = catalogName;
        builder.columns = Utils.mutableList(columns);
        builder.isView = isView;
        builder.schemaName = schemaName;
        builder.tableName = tableName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalog_name} property.
     *
     * @return the value, never null
     */
    public String catalogName() {
        return Utils.required(catalogName, "catalog_name");
    }

    /**
     * The {@code columns} property.
     *
     * @return the value, never null
     */
    public List<HfCollumn> columns() {
        return Utils.required(columns, "columns");
    }

    /**
     * The relation is a view, not a base table.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> isView() {
        return Optional.ofNullable(isView);
    }

    /**
     * The {@code schema_name} property.
     *
     * @return the value, never null
     */
    public String schemaName() {
        return Utils.required(schemaName, "schema_name");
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
        HfTable that = (HfTable) o;
        return Objects.equals(catalogName, that.catalogName)
                && Objects.equals(columns, that.columns)
                && Objects.equals(isView, that.isView)
                && Objects.equals(schemaName, that.schemaName)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                catalogName, columns, isView, schemaName, tableName, additionalProperties);
    }

    @Override
    public String toString() {
        return "HfTable{"
                + "catalogName="
                + catalogName
                + ", columns="
                + columns
                + ", isView="
                + isView
                + ", schemaName="
                + schemaName
                + ", tableName="
                + tableName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HfTable}. */
    public static final class Builder {
        private String catalogName;
        private List<HfCollumn> columns;
        private Boolean isView;
        private String schemaName;
        private String tableName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalog_name} property.
         *
         * @param catalogName the value
         * @return this builder
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }

        /**
         * The {@code columns} property.
         *
         * @param columns the value
         * @return this builder
         */
        public Builder columns(List<HfCollumn> columns) {
            this.columns = Utils.mutableList(columns);
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(HfCollumn item) {
            if (this.columns == null) {
                this.columns = new ArrayList<>();
            }
            this.columns.add(item);
            return this;
        }

        /**
         * The relation is a view, not a base table.
         *
         * @param isView the value
         * @return this builder
         */
        public Builder isView(Boolean isView) {
            this.isView = isView;
            return this;
        }

        /**
         * The {@code schema_name} property.
         *
         * @param schemaName the value
         * @return this builder
         */
        public Builder schemaName(String schemaName) {
            this.schemaName = schemaName;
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
         * The {@code HfTable}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HfTable build() {
            Utils.checkRequired(catalogName, "catalog_name");
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(schemaName, "schema_name");
            Utils.checkRequired(tableName, "table_name");
            return new HfTable(this);
        }
    }

    /**
     * Parse {@code json} as {@code HfTable}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HfTable fromJson(String json) {
        return Utils.parse(json, HfTable.class);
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

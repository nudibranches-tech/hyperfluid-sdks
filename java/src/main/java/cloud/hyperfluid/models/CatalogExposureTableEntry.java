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
 * One table of the catalog as seen by the curation page: present in the introspected Trino
 * metadata, flagged with its current Bifrost visibility.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CatalogExposureTableEntry {
    @JsonProperty("column_count")
    private Integer columnCount;

    @JsonProperty("exposed")
    private Boolean exposed;

    @JsonProperty("schema_name")
    private String schemaName;

    @JsonProperty("table_name")
    private String tableName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CatalogExposureTableEntry() {}

    private CatalogExposureTableEntry(Builder builder) {
        this.columnCount = builder.columnCount;
        this.exposed = builder.exposed;
        this.schemaName = builder.schemaName;
        this.tableName = builder.tableName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CatalogExposureTableEntry}.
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
        builder.columnCount = columnCount;
        builder.exposed = exposed;
        builder.schemaName = schemaName;
        builder.tableName = tableName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code column_count} property.
     *
     * @return the value, never null
     */
    public Integer columnCount() {
        return Utils.required(columnCount, "column_count");
    }

    /**
     * The {@code exposed} property.
     *
     * @return the value, never null
     */
    public Boolean exposed() {
        return Utils.required(exposed, "exposed");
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
        CatalogExposureTableEntry that = (CatalogExposureTableEntry) o;
        return Objects.equals(columnCount, that.columnCount)
                && Objects.equals(exposed, that.exposed)
                && Objects.equals(schemaName, that.schemaName)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(columnCount, exposed, schemaName, tableName, additionalProperties);
    }

    @Override
    public String toString() {
        return "CatalogExposureTableEntry{"
                + "columnCount="
                + columnCount
                + ", exposed="
                + exposed
                + ", schemaName="
                + schemaName
                + ", tableName="
                + tableName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CatalogExposureTableEntry}. */
    public static final class Builder {
        private Integer columnCount;
        private Boolean exposed;
        private String schemaName;
        private String tableName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code column_count} property.
         *
         * @param columnCount the value
         * @return this builder
         */
        public Builder columnCount(Integer columnCount) {
            this.columnCount = columnCount;
            return this;
        }

        /**
         * The {@code exposed} property.
         *
         * @param exposed the value
         * @return this builder
         */
        public Builder exposed(Boolean exposed) {
            this.exposed = exposed;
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
         * The {@code CatalogExposureTableEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CatalogExposureTableEntry build() {
            Utils.checkRequired(columnCount, "column_count");
            Utils.checkRequired(exposed, "exposed");
            Utils.checkRequired(schemaName, "schema_name");
            Utils.checkRequired(tableName, "table_name");
            return new CatalogExposureTableEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code CatalogExposureTableEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CatalogExposureTableEntry fromJson(String json) {
        return Utils.parse(json, CatalogExposureTableEntry.class);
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

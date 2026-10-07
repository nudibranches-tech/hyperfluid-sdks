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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CatalogExposureResponse {
    @JsonProperty("exposed_tables")
    private Integer exposedTables;

    @JsonProperty("exposure_mode")
    private ExposureMode exposureMode;

    @JsonProperty("tables")
    private List<CatalogExposureTableEntry> tables;

    @JsonProperty("total_tables")
    private Integer totalTables;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CatalogExposureResponse() {}

    private CatalogExposureResponse(Builder builder) {
        this.exposedTables = builder.exposedTables;
        this.exposureMode = builder.exposureMode;
        this.tables = Utils.copyList(builder.tables);
        this.totalTables = builder.totalTables;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CatalogExposureResponse}.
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
        builder.exposedTables = exposedTables;
        builder.exposureMode = exposureMode;
        builder.tables = Utils.mutableList(tables);
        builder.totalTables = totalTables;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code exposed_tables} property.
     *
     * @return the value, never null
     */
    public Integer exposedTables() {
        return Utils.required(exposedTables, "exposed_tables");
    }

    /**
     * The {@code exposure_mode} property.
     *
     * @return the value, never null
     */
    public ExposureMode exposureMode() {
        return Utils.required(exposureMode, "exposure_mode");
    }

    /**
     * Tables known from the last Trino introspection (unfiltered).
     *
     * @return the value, never null
     */
    public List<CatalogExposureTableEntry> tables() {
        return Utils.required(tables, "tables");
    }

    /**
     * The {@code total_tables} property.
     *
     * @return the value, never null
     */
    public Integer totalTables() {
        return Utils.required(totalTables, "total_tables");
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
        CatalogExposureResponse that = (CatalogExposureResponse) o;
        return Objects.equals(exposedTables, that.exposedTables)
                && Objects.equals(exposureMode, that.exposureMode)
                && Objects.equals(tables, that.tables)
                && Objects.equals(totalTables, that.totalTables)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(exposedTables, exposureMode, tables, totalTables, additionalProperties);
    }

    @Override
    public String toString() {
        return "CatalogExposureResponse{"
                + "exposedTables="
                + exposedTables
                + ", exposureMode="
                + exposureMode
                + ", tables="
                + tables
                + ", totalTables="
                + totalTables
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CatalogExposureResponse}. */
    public static final class Builder {
        private Integer exposedTables;
        private ExposureMode exposureMode;
        private List<CatalogExposureTableEntry> tables;
        private Integer totalTables;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code exposed_tables} property.
         *
         * @param exposedTables the value
         * @return this builder
         */
        public Builder exposedTables(Integer exposedTables) {
            this.exposedTables = exposedTables;
            return this;
        }

        /**
         * The {@code exposure_mode} property.
         *
         * @param exposureMode the value
         * @return this builder
         */
        public Builder exposureMode(ExposureMode exposureMode) {
            this.exposureMode = exposureMode;
            return this;
        }

        /**
         * Tables known from the last Trino introspection (unfiltered).
         *
         * @param tables the value
         * @return this builder
         */
        public Builder tables(List<CatalogExposureTableEntry> tables) {
            this.tables = Utils.mutableList(tables);
            return this;
        }

        /**
         * Adds an item to {@code tables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTablesItem(CatalogExposureTableEntry item) {
            if (this.tables == null) {
                this.tables = new ArrayList<>();
            }
            this.tables.add(item);
            return this;
        }

        /**
         * The {@code total_tables} property.
         *
         * @param totalTables the value
         * @return this builder
         */
        public Builder totalTables(Integer totalTables) {
            this.totalTables = totalTables;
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
         * The {@code CatalogExposureResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CatalogExposureResponse build() {
            Utils.checkRequired(exposedTables, "exposed_tables");
            Utils.checkRequired(exposureMode, "exposure_mode");
            Utils.checkRequired(tables, "tables");
            Utils.checkRequired(totalTables, "total_tables");
            return new CatalogExposureResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CatalogExposureResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CatalogExposureResponse fromJson(String json) {
        return Utils.parse(json, CatalogExposureResponse.class);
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

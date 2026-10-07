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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ImportedColumn {
    @JsonProperty("data_type")
    private ImportColumnType dataType;

    @JsonProperty("name")
    private String name;

    @JsonProperty("source_name")
    private String sourceName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ImportedColumn() {}

    private ImportedColumn(Builder builder) {
        this.dataType = builder.dataType;
        this.name = builder.name;
        this.sourceName = builder.sourceName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ImportedColumn}.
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
        builder.dataType = dataType;
        builder.name = name;
        builder.sourceName = sourceName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data_type} property.
     *
     * @return the value, never null
     */
    public ImportColumnType dataType() {
        return Utils.required(dataType, "data_type");
    }

    /**
     * The column name in the table.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The header as it reads in the file.
     *
     * @return the value, never null
     */
    public String sourceName() {
        return Utils.required(sourceName, "source_name");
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
        ImportedColumn that = (ImportedColumn) o;
        return Objects.equals(dataType, that.dataType)
                && Objects.equals(name, that.name)
                && Objects.equals(sourceName, that.sourceName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataType, name, sourceName, additionalProperties);
    }

    @Override
    public String toString() {
        return "ImportedColumn{"
                + "dataType="
                + dataType
                + ", name="
                + name
                + ", sourceName="
                + sourceName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ImportedColumn}. */
    public static final class Builder {
        private ImportColumnType dataType;
        private String name;
        private String sourceName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data_type} property.
         *
         * @param dataType the value
         * @return this builder
         */
        public Builder dataType(ImportColumnType dataType) {
            this.dataType = dataType;
            return this;
        }

        /**
         * The column name in the table.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The header as it reads in the file.
         *
         * @param sourceName the value
         * @return this builder
         */
        public Builder sourceName(String sourceName) {
            this.sourceName = sourceName;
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
         * The {@code ImportedColumn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ImportedColumn build() {
            Utils.checkRequired(dataType, "data_type");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(sourceName, "source_name");
            return new ImportedColumn(this);
        }
    }

    /**
     * Parse {@code json} as {@code ImportedColumn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ImportedColumn fromJson(String json) {
        return Utils.parse(json, ImportedColumn.class);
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

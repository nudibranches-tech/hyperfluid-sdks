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
public final class CloneIcebergTableRequestBody {
    @JsonProperty("source_schema_name")
    private String sourceSchemaName;

    @JsonProperty("source_table_name")
    private String sourceTableName;

    @JsonProperty("target_schema_name")
    private String targetSchemaName;

    @JsonProperty("target_table_name")
    private String targetTableName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CloneIcebergTableRequestBody() {}

    private CloneIcebergTableRequestBody(Builder builder) {
        this.sourceSchemaName = builder.sourceSchemaName;
        this.sourceTableName = builder.sourceTableName;
        this.targetSchemaName = builder.targetSchemaName;
        this.targetTableName = builder.targetTableName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CloneIcebergTableRequestBody}.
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
        builder.sourceSchemaName = sourceSchemaName;
        builder.sourceTableName = sourceTableName;
        builder.targetSchemaName = targetSchemaName;
        builder.targetTableName = targetTableName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code source_schema_name} property.
     *
     * @return the value, never null
     */
    public String sourceSchemaName() {
        return Utils.required(sourceSchemaName, "source_schema_name");
    }

    /**
     * The {@code source_table_name} property.
     *
     * @return the value, never null
     */
    public String sourceTableName() {
        return Utils.required(sourceTableName, "source_table_name");
    }

    /**
     * The {@code target_schema_name} property.
     *
     * @return the value, never null
     */
    public String targetSchemaName() {
        return Utils.required(targetSchemaName, "target_schema_name");
    }

    /**
     * The {@code target_table_name} property.
     *
     * @return the value, never null
     */
    public String targetTableName() {
        return Utils.required(targetTableName, "target_table_name");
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
        CloneIcebergTableRequestBody that = (CloneIcebergTableRequestBody) o;
        return Objects.equals(sourceSchemaName, that.sourceSchemaName)
                && Objects.equals(sourceTableName, that.sourceTableName)
                && Objects.equals(targetSchemaName, that.targetSchemaName)
                && Objects.equals(targetTableName, that.targetTableName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                sourceSchemaName,
                sourceTableName,
                targetSchemaName,
                targetTableName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CloneIcebergTableRequestBody{"
                + "sourceSchemaName="
                + sourceSchemaName
                + ", sourceTableName="
                + sourceTableName
                + ", targetSchemaName="
                + targetSchemaName
                + ", targetTableName="
                + targetTableName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CloneIcebergTableRequestBody}. */
    public static final class Builder {
        private String sourceSchemaName;
        private String sourceTableName;
        private String targetSchemaName;
        private String targetTableName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code source_schema_name} property.
         *
         * @param sourceSchemaName the value
         * @return this builder
         */
        public Builder sourceSchemaName(String sourceSchemaName) {
            this.sourceSchemaName = sourceSchemaName;
            return this;
        }

        /**
         * The {@code source_table_name} property.
         *
         * @param sourceTableName the value
         * @return this builder
         */
        public Builder sourceTableName(String sourceTableName) {
            this.sourceTableName = sourceTableName;
            return this;
        }

        /**
         * The {@code target_schema_name} property.
         *
         * @param targetSchemaName the value
         * @return this builder
         */
        public Builder targetSchemaName(String targetSchemaName) {
            this.targetSchemaName = targetSchemaName;
            return this;
        }

        /**
         * The {@code target_table_name} property.
         *
         * @param targetTableName the value
         * @return this builder
         */
        public Builder targetTableName(String targetTableName) {
            this.targetTableName = targetTableName;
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
         * The {@code CloneIcebergTableRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CloneIcebergTableRequestBody build() {
            Utils.checkRequired(sourceSchemaName, "source_schema_name");
            Utils.checkRequired(sourceTableName, "source_table_name");
            Utils.checkRequired(targetSchemaName, "target_schema_name");
            Utils.checkRequired(targetTableName, "target_table_name");
            return new CloneIcebergTableRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CloneIcebergTableRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CloneIcebergTableRequestBody fromJson(String json) {
        return Utils.parse(json, CloneIcebergTableRequestBody.class);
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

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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Iceberg table metadata stored in Hyperfluid
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergTableMetadata {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("creator_id")
    private UUID creatorId;

    @JsonProperty("ddl_statement")
    private String ddlStatement;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("schema_id")
    private UUID schemaId;

    @JsonProperty("table_name")
    private String tableName;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergTableMetadata() {}

    private IcebergTableMetadata(Builder builder) {
        this.createdAt = builder.createdAt;
        this.creatorId = builder.creatorId;
        this.ddlStatement = builder.ddlStatement;
        this.id = builder.id;
        this.schemaId = builder.schemaId;
        this.tableName = builder.tableName;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergTableMetadata}.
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
        builder.createdAt = createdAt;
        builder.creatorId = creatorId;
        builder.ddlStatement = ddlStatement;
        builder.id = id;
        builder.schemaId = schemaId;
        builder.tableName = tableName;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code creator_id} property.
     *
     * @return the value, never null
     */
    public UUID creatorId() {
        return Utils.required(creatorId, "creator_id");
    }

    /**
     * The {@code ddl_statement} property.
     *
     * @return the value, never null
     */
    public String ddlStatement() {
        return Utils.required(ddlStatement, "ddl_statement");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code schema_id} property.
     *
     * @return the value, never null
     */
    public UUID schemaId() {
        return Utils.required(schemaId, "schema_id");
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
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        IcebergTableMetadata that = (IcebergTableMetadata) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(creatorId, that.creatorId)
                && Objects.equals(ddlStatement, that.ddlStatement)
                && Objects.equals(id, that.id)
                && Objects.equals(schemaId, that.schemaId)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                creatorId,
                ddlStatement,
                id,
                schemaId,
                tableName,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergTableMetadata{"
                + "createdAt="
                + createdAt
                + ", creatorId="
                + creatorId
                + ", ddlStatement="
                + ddlStatement
                + ", id="
                + id
                + ", schemaId="
                + schemaId
                + ", tableName="
                + tableName
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergTableMetadata}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private UUID creatorId;
        private String ddlStatement;
        private UUID id;
        private UUID schemaId;
        private String tableName;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code creator_id} property.
         *
         * @param creatorId the value
         * @return this builder
         */
        public Builder creatorId(UUID creatorId) {
            this.creatorId = creatorId;
            return this;
        }

        /**
         * The {@code ddl_statement} property.
         *
         * @param ddlStatement the value
         * @return this builder
         */
        public Builder ddlStatement(String ddlStatement) {
            this.ddlStatement = ddlStatement;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code schema_id} property.
         *
         * @param schemaId the value
         * @return this builder
         */
        public Builder schemaId(UUID schemaId) {
            this.schemaId = schemaId;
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
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code IcebergTableMetadata}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergTableMetadata build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(creatorId, "creator_id");
            Utils.checkRequired(ddlStatement, "ddl_statement");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(schemaId, "schema_id");
            Utils.checkRequired(tableName, "table_name");
            Utils.checkRequired(updatedAt, "updated_at");
            return new IcebergTableMetadata(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergTableMetadata}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergTableMetadata fromJson(String json) {
        return Utils.parse(json, IcebergTableMetadata.class);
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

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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergTableResponseData {
    @JsonProperty("annotations")
    private Map<String, String> annotations;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("creator_id")
    private UUID creatorId;

    @JsonProperty("data_container_id")
    private UUID dataContainerId;

    @JsonProperty("ddl_statement")
    private String ddlStatement;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("medallion_tier")
    private String medallionTier;

    @JsonProperty("schema_id")
    private UUID schemaId;

    @JsonProperty("schema_name")
    private String schemaName;

    @JsonProperty("source")
    private ResourceSource source;

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CrdStatusSnapshot> status = JsonField.missing();

    @JsonProperty("table_name")
    private String tableName;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergTableResponseData() {}

    private IcebergTableResponseData(Builder builder) {
        this.annotations = Utils.copyMap(builder.annotations);
        this.createdAt = builder.createdAt;
        this.creatorId = builder.creatorId;
        this.dataContainerId = builder.dataContainerId;
        this.ddlStatement = builder.ddlStatement;
        this.id = builder.id;
        this.medallionTier = builder.medallionTier;
        this.schemaId = builder.schemaId;
        this.schemaName = builder.schemaName;
        this.source = builder.source;
        this.status = builder.status;
        this.tableName = builder.tableName;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergTableResponseData}.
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
        builder.annotations = Utils.mutableMap(annotations);
        builder.createdAt = createdAt;
        builder.creatorId = creatorId;
        builder.dataContainerId = dataContainerId;
        builder.ddlStatement = ddlStatement;
        builder.id = id;
        builder.medallionTier = medallionTier;
        builder.schemaId = schemaId;
        builder.schemaName = schemaName;
        builder.source = source;
        builder.status = status;
        builder.tableName = tableName;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Metadata annotations copied from the CRD when <code>source = Crd</code>. The UI surfaces
     * well-known keys (e.g. <code>hyperfluid.nudibranches.tech/source</code>, <code>
     * hyperfluid.nudibranches.tech/pipeline</code>) as coloured badges.
     *
     * @return the value, never null
     */
    public Map<String, String> annotations() {
        return Utils.required(annotations, "annotations");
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
     * The {@code data_container_id} property.
     *
     * @return the value, never null
     */
    public UUID dataContainerId() {
        return Utils.required(dataContainerId, "data_container_id");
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
     * The {@code medallion_tier} property.
     *
     * @return the value, never null
     */
    public String medallionTier() {
        return Utils.required(medallionTier, "medallion_tier");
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
     * The {@code schema_name} property.
     *
     * @return the value, never null
     */
    public String schemaName() {
        return Utils.required(schemaName, "schema_name");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public ResourceSource source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CrdStatusSnapshot> status() {
        return status.asOptional();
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
        IcebergTableResponseData that = (IcebergTableResponseData) o;
        return Objects.equals(annotations, that.annotations)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(creatorId, that.creatorId)
                && Objects.equals(dataContainerId, that.dataContainerId)
                && Objects.equals(ddlStatement, that.ddlStatement)
                && Objects.equals(id, that.id)
                && Objects.equals(medallionTier, that.medallionTier)
                && Objects.equals(schemaId, that.schemaId)
                && Objects.equals(schemaName, that.schemaName)
                && Objects.equals(source, that.source)
                && Objects.equals(status, that.status)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                annotations,
                createdAt,
                creatorId,
                dataContainerId,
                ddlStatement,
                id,
                medallionTier,
                schemaId,
                schemaName,
                source,
                status,
                tableName,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergTableResponseData{"
                + "annotations="
                + annotations
                + ", createdAt="
                + createdAt
                + ", creatorId="
                + creatorId
                + ", dataContainerId="
                + dataContainerId
                + ", ddlStatement="
                + ddlStatement
                + ", id="
                + id
                + ", medallionTier="
                + medallionTier
                + ", schemaId="
                + schemaId
                + ", schemaName="
                + schemaName
                + ", source="
                + source
                + ", status="
                + status
                + ", tableName="
                + tableName
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergTableResponseData}. */
    public static final class Builder {
        private Map<String, String> annotations;
        private OffsetDateTime createdAt;
        private UUID creatorId;
        private UUID dataContainerId;
        private String ddlStatement;
        private UUID id;
        private String medallionTier;
        private UUID schemaId;
        private String schemaName;
        private ResourceSource source;
        private JsonField<CrdStatusSnapshot> status = JsonField.missing();
        private String tableName;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Metadata annotations copied from the CRD when <code>source = Crd</code>. The UI surfaces
         * well-known keys (e.g. <code>hyperfluid.nudibranches.tech/source</code>, <code>
         * hyperfluid.nudibranches.tech/pipeline</code>) as coloured badges.
         *
         * @param annotations the value
         * @return this builder
         */
        public Builder annotations(Map<String, String> annotations) {
            this.annotations = Utils.mutableMap(annotations);
            return this;
        }

        /**
         * Puts an entry in {@code annotations}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putAnnotationsItem(String key, String item) {
            if (this.annotations == null) {
                this.annotations = new LinkedHashMap<>();
            }
            this.annotations.put(key, item);
            return this;
        }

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
         * The {@code data_container_id} property.
         *
         * @param dataContainerId the value
         * @return this builder
         */
        public Builder dataContainerId(UUID dataContainerId) {
            this.dataContainerId = dataContainerId;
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
         * The {@code medallion_tier} property.
         *
         * @param medallionTier the value
         * @return this builder
         */
        public Builder medallionTier(String medallionTier) {
            this.medallionTier = medallionTier;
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
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(ResourceSource source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(CrdStatusSnapshot status) {
            this.status = JsonField.ofNullable(status);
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
         * The {@code IcebergTableResponseData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergTableResponseData build() {
            Utils.checkRequired(annotations, "annotations");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(creatorId, "creator_id");
            Utils.checkRequired(dataContainerId, "data_container_id");
            Utils.checkRequired(ddlStatement, "ddl_statement");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(medallionTier, "medallion_tier");
            Utils.checkRequired(schemaId, "schema_id");
            Utils.checkRequired(schemaName, "schema_name");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(tableName, "table_name");
            Utils.checkRequired(updatedAt, "updated_at");
            return new IcebergTableResponseData(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergTableResponseData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergTableResponseData fromJson(String json) {
        return Utils.parse(json, IcebergTableResponseData.class);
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

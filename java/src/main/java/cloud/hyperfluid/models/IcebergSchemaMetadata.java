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
public final class IcebergSchemaMetadata {
    @JsonProperty("annotations")
    private Map<String, String> annotations;

    @JsonProperty("cdc_enabled")
    private Boolean cdcEnabled;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("creator_id")
    private UUID creatorId;

    @JsonProperty("data_container_id")
    private UUID dataContainerId;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("location")
    private String location;

    @JsonProperty("medallion_tier")
    private String medallionTier;

    @JsonProperty("schema_name")
    private String schemaName;

    @JsonProperty("source")
    private ResourceSource source;

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CrdStatusSnapshot> status = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergSchemaMetadata() {}

    private IcebergSchemaMetadata(Builder builder) {
        this.annotations = Utils.copyMap(builder.annotations);
        this.cdcEnabled = builder.cdcEnabled;
        this.createdAt = builder.createdAt;
        this.creatorId = builder.creatorId;
        this.dataContainerId = builder.dataContainerId;
        this.description = builder.description;
        this.id = builder.id;
        this.location = builder.location;
        this.medallionTier = builder.medallionTier;
        this.schemaName = builder.schemaName;
        this.source = builder.source;
        this.status = builder.status;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergSchemaMetadata}.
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
        builder.cdcEnabled = cdcEnabled;
        builder.createdAt = createdAt;
        builder.creatorId = creatorId;
        builder.dataContainerId = dataContainerId;
        builder.description = description;
        builder.id = id;
        builder.location = location;
        builder.medallionTier = medallionTier;
        builder.schemaName = schemaName;
        builder.source = source;
        builder.status = status;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Annotations mirrored from the <code>TrinoSchema</code> CRD metadata when <code>source = Crd
     * </code>. Empty otherwise.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> annotations() {
        return Optional.ofNullable(annotations);
    }

    /**
     * The {@code cdc_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean cdcEnabled() {
        return Utils.required(cdcEnabled, "cdc_enabled");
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
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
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
     * The {@code location} property.
     *
     * @return the value, never null
     */
    public String location() {
        return Utils.required(location, "location");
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
     * @return the value, empty when unset
     */
    public Optional<ResourceSource> source() {
        return Optional.ofNullable(source);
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
        IcebergSchemaMetadata that = (IcebergSchemaMetadata) o;
        return Objects.equals(annotations, that.annotations)
                && Objects.equals(cdcEnabled, that.cdcEnabled)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(creatorId, that.creatorId)
                && Objects.equals(dataContainerId, that.dataContainerId)
                && Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(location, that.location)
                && Objects.equals(medallionTier, that.medallionTier)
                && Objects.equals(schemaName, that.schemaName)
                && Objects.equals(source, that.source)
                && Objects.equals(status, that.status)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                annotations,
                cdcEnabled,
                createdAt,
                creatorId,
                dataContainerId,
                description,
                id,
                location,
                medallionTier,
                schemaName,
                source,
                status,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergSchemaMetadata{"
                + "annotations="
                + annotations
                + ", cdcEnabled="
                + cdcEnabled
                + ", createdAt="
                + createdAt
                + ", creatorId="
                + creatorId
                + ", dataContainerId="
                + dataContainerId
                + ", description="
                + description
                + ", id="
                + id
                + ", location="
                + location
                + ", medallionTier="
                + medallionTier
                + ", schemaName="
                + schemaName
                + ", source="
                + source
                + ", status="
                + status
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergSchemaMetadata}. */
    public static final class Builder {
        private Map<String, String> annotations;
        private Boolean cdcEnabled;
        private OffsetDateTime createdAt;
        private UUID creatorId;
        private UUID dataContainerId;
        private JsonField<String> description = JsonField.missing();
        private UUID id;
        private String location;
        private String medallionTier;
        private String schemaName;
        private ResourceSource source;
        private JsonField<CrdStatusSnapshot> status = JsonField.missing();
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Annotations mirrored from the <code>TrinoSchema</code> CRD metadata when <code>
         * source = Crd</code>. Empty otherwise.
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
         * The {@code cdc_enabled} property.
         *
         * @param cdcEnabled the value
         * @return this builder
         */
        public Builder cdcEnabled(Boolean cdcEnabled) {
            this.cdcEnabled = cdcEnabled;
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
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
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
         * The {@code location} property.
         *
         * @param location the value
         * @return this builder
         */
        public Builder location(String location) {
            this.location = location;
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
         * The {@code IcebergSchemaMetadata}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergSchemaMetadata build() {
            Utils.checkRequired(cdcEnabled, "cdc_enabled");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(creatorId, "creator_id");
            Utils.checkRequired(dataContainerId, "data_container_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(location, "location");
            Utils.checkRequired(medallionTier, "medallion_tier");
            Utils.checkRequired(schemaName, "schema_name");
            Utils.checkRequired(updatedAt, "updated_at");
            return new IcebergSchemaMetadata(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergSchemaMetadata}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergSchemaMetadata fromJson(String json) {
        return Utils.parse(json, IcebergSchemaMetadata.class);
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

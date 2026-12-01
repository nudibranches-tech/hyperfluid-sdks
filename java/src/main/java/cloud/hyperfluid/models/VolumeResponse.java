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
public final class VolumeResponse {
    @JsonProperty("attachment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeAttachmentDto> attachment = JsonField.missing();

    @JsonProperty("capacity_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> capacityBytes = JsonField.missing();

    @JsonProperty("conditions")
    private Object conditions;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("effective_volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();

    @JsonProperty("expandable")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> expandable = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("phase")
    private HfVolumePhase phase;

    @JsonProperty("size_gib")
    private Integer sizeGib;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("volume_backup_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> volumeBackupEnabled = JsonField.missing();

    @JsonProperty("volume_backup_target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackupTarget = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeResponse() {}

    private VolumeResponse(Builder builder) {
        this.attachment = builder.attachment;
        this.capacityBytes = builder.capacityBytes;
        this.conditions = builder.conditions;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.effectiveVolumeBackend = builder.effectiveVolumeBackend;
        this.expandable = builder.expandable;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.phase = builder.phase;
        this.sizeGib = builder.sizeGib;
        this.updatedAt = builder.updatedAt;
        this.volumeBackupEnabled = builder.volumeBackupEnabled;
        this.volumeBackupTarget = builder.volumeBackupTarget;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeResponse}.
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
        builder.attachment = attachment;
        builder.capacityBytes = capacityBytes;
        builder.conditions = conditions;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.effectiveVolumeBackend = effectiveVolumeBackend;
        builder.expandable = expandable;
        builder.harborId = harborId;
        builder.id = id;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.phase = phase;
        builder.sizeGib = sizeGib;
        builder.updatedAt = updatedAt;
        builder.volumeBackupEnabled = volumeBackupEnabled;
        builder.volumeBackupTarget = volumeBackupTarget;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code attachment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeAttachmentDto> attachment() {
        return attachment.asOptional();
    }

    /**
     * Usable capacity of the claim in bytes, once the claim is bound.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> capacityBytes() {
        return capacityBytes.asOptional();
    }

    /**
     * The conditions the operator last reported.
     *
     * @return the value, never null
     */
    public Object conditions() {
        return Utils.required(conditions, "conditions");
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
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code effective_volume_backend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EffectiveVolumeBackend> effectiveVolumeBackend() {
        return effectiveVolumeBackend.asOptional();
    }

    /**
     * Whether the volume's storage class can grow a bound claim. Absent until the operator has
     * found out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> expandable() {
        return expandable.asOptional();
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public HfVolumePhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The size the volume was created or last grown to, in GiB.
     *
     * @return the value, never null
     */
    public Integer sizeGib() {
        return Utils.required(sizeGib, "size_gib");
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
     * Whether the volume is backed up (<code>spec.volumeBackup</code>). Set by the single-volume
     * read and the patch only; <code>null</code> in lists or when the resource could not be read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> volumeBackupEnabled() {
        return volumeBackupEnabled.asOptional();
    }

    /**
     * The backup target (its name) the volume's points go to, <code>null</code> for the platform's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeBackupTarget() {
        return volumeBackupTarget.asOptional();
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
        VolumeResponse that = (VolumeResponse) o;
        return Objects.equals(attachment, that.attachment)
                && Objects.equals(capacityBytes, that.capacityBytes)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(effectiveVolumeBackend, that.effectiveVolumeBackend)
                && Objects.equals(expandable, that.expandable)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(sizeGib, that.sizeGib)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(volumeBackupEnabled, that.volumeBackupEnabled)
                && Objects.equals(volumeBackupTarget, that.volumeBackupTarget)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attachment,
                capacityBytes,
                conditions,
                createdAt,
                description,
                effectiveVolumeBackend,
                expandable,
                harborId,
                id,
                name,
                organizationId,
                phase,
                sizeGib,
                updatedAt,
                volumeBackupEnabled,
                volumeBackupTarget,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeResponse{"
                + "attachment="
                + attachment
                + ", capacityBytes="
                + capacityBytes
                + ", conditions="
                + conditions
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", effectiveVolumeBackend="
                + effectiveVolumeBackend
                + ", expandable="
                + expandable
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", phase="
                + phase
                + ", sizeGib="
                + sizeGib
                + ", updatedAt="
                + updatedAt
                + ", volumeBackupEnabled="
                + volumeBackupEnabled
                + ", volumeBackupTarget="
                + volumeBackupTarget
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeResponse}. */
    public static final class Builder {
        private JsonField<VolumeAttachmentDto> attachment = JsonField.missing();
        private JsonField<Long> capacityBytes = JsonField.missing();
        private Object conditions;
        private OffsetDateTime createdAt;
        private JsonField<String> description = JsonField.missing();
        private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();
        private JsonField<Boolean> expandable = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private String name;
        private UUID organizationId;
        private HfVolumePhase phase;
        private Integer sizeGib;
        private OffsetDateTime updatedAt;
        private JsonField<Boolean> volumeBackupEnabled = JsonField.missing();
        private JsonField<String> volumeBackupTarget = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code attachment} property.
         *
         * @param attachment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder attachment(VolumeAttachmentDto attachment) {
            this.attachment = JsonField.ofNullable(attachment);
            return this;
        }

        /**
         * Usable capacity of the claim in bytes, once the claim is bound.
         *
         * @param capacityBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder capacityBytes(Long capacityBytes) {
            this.capacityBytes = JsonField.ofNullable(capacityBytes);
            return this;
        }

        /**
         * The conditions the operator last reported.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(Object conditions) {
            this.conditions = conditions;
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
         * The {@code effective_volume_backend} property.
         *
         * @param effectiveVolumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveVolumeBackend(EffectiveVolumeBackend effectiveVolumeBackend) {
            this.effectiveVolumeBackend = JsonField.ofNullable(effectiveVolumeBackend);
            return this;
        }

        /**
         * Whether the volume's storage class can grow a bound claim. Absent until the operator has
         * found out.
         *
         * @param expandable the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expandable(Boolean expandable) {
            this.expandable = JsonField.ofNullable(expandable);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(HfVolumePhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The size the volume was created or last grown to, in GiB.
         *
         * @param sizeGib the value
         * @return this builder
         */
        public Builder sizeGib(Integer sizeGib) {
            this.sizeGib = sizeGib;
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
         * Whether the volume is backed up (<code>spec.volumeBackup</code>). Set by the
         * single-volume read and the patch only; <code>null</code> in lists or when the resource
         * could not be read.
         *
         * @param volumeBackupEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackupEnabled(Boolean volumeBackupEnabled) {
            this.volumeBackupEnabled = JsonField.ofNullable(volumeBackupEnabled);
            return this;
        }

        /**
         * The backup target (its name) the volume's points go to, <code>null</code> for the
         * platform's.
         *
         * @param volumeBackupTarget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackupTarget(String volumeBackupTarget) {
            this.volumeBackupTarget = JsonField.ofNullable(volumeBackupTarget);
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
         * The {@code VolumeResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeResponse build() {
            Utils.checkRequired(conditions, "conditions");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(sizeGib, "size_gib");
            Utils.checkRequired(updatedAt, "updated_at");
            return new VolumeResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeResponse fromJson(String json) {
        return Utils.parse(json, VolumeResponse.class);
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

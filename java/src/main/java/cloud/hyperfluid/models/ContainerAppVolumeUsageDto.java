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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One persistent volume of a container app with its current fill.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppVolumeUsageDto {
    @JsonProperty("backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupCoverageResponse> backup = JsonField.missing();

    @JsonProperty("capacity_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> capacityBytes = JsonField.missing();

    @JsonProperty("claim_name")
    private String claimName;

    @JsonProperty("effective_storage_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> effectiveStorageClass = JsonField.missing();

    @JsonProperty("effective_volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();

    @JsonProperty("mount_path")
    private String mountPath;

    @JsonProperty("name")
    private String name;

    @JsonProperty("size")
    private String size;

    @JsonProperty("storage_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storageClass = JsonField.missing();

    @JsonProperty("usage_percent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> usagePercent = JsonField.missing();

    @JsonProperty("used_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> usedBytes = JsonField.missing();

    @JsonProperty("volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackend = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppVolumeUsageDto() {}

    private ContainerAppVolumeUsageDto(Builder builder) {
        this.backup = builder.backup;
        this.capacityBytes = builder.capacityBytes;
        this.claimName = builder.claimName;
        this.effectiveStorageClass = builder.effectiveStorageClass;
        this.effectiveVolumeBackend = builder.effectiveVolumeBackend;
        this.mountPath = builder.mountPath;
        this.name = builder.name;
        this.size = builder.size;
        this.storageClass = builder.storageClass;
        this.usagePercent = builder.usagePercent;
        this.usedBytes = builder.usedBytes;
        this.volumeBackend = builder.volumeBackend;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppVolumeUsageDto}.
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
        builder.backup = backup;
        builder.capacityBytes = capacityBytes;
        builder.claimName = claimName;
        builder.effectiveStorageClass = effectiveStorageClass;
        builder.effectiveVolumeBackend = effectiveVolumeBackend;
        builder.mountPath = mountPath;
        builder.name = name;
        builder.size = size;
        builder.storageClass = storageClass;
        builder.usagePercent = usagePercent;
        builder.usedBytes = usedBytes;
        builder.volumeBackend = volumeBackend;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backup} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupCoverageResponse> backup() {
        return backup.asOptional();
    }

    /**
     * The filesystem's capacity in bytes — a little under <code>size</code>, the filesystem keeps
     * its own overhead. <code>null</code> without a recent sample.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> capacityBytes() {
        return capacityBytes.asOptional();
    }

    /**
     * The <code>PersistentVolumeClaim</code> backing it (<code>&lt;app&gt;-&lt;name&gt;</code>).
     *
     * @return the value, never null
     */
    public String claimName() {
        return Utils.required(claimName, "claim_name");
    }

    /**
     * The class the volume is actually on: the class the operator recorded for it (<code>
     * status.volumes</code>), else the cluster default's name when the volume took it, else <code>
     * storage_class</code>. <code>null</code> when none is known.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> effectiveStorageClass() {
        return effectiveStorageClass.asOptional();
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
     * Absolute mount path inside the container.
     *
     * @return the value, never null
     */
    public String mountPath() {
        return Utils.required(mountPath, "mount_path");
    }

    /**
     * <code>spec.persistence[*].name</code> — the volume's logical name within the app.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Requested size, the K8s quantity the app was created with (e.g. <code>10Gi</code>).
     *
     * @return the value, never null
     */
    public String size() {
        return Utils.required(size, "size");
    }

    /**
     * StorageClass the claim was provisioned from; <code>null</code> when the cluster default
     * applies.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storageClass() {
        return storageClass.asOptional();
    }

    /**
     * <code>used / capacity</code> in percent; <code>null</code> when either side is unknown.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> usagePercent() {
        return usagePercent.asOptional();
    }

    /**
     * Bytes in use on the volume's filesystem. <code>null</code> without a recent sample — the
     * kubelet only reports a volume while a pod has it mounted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> usedBytes() {
        return usedBytes.asOptional();
    }

    /**
     * The <code>VolumeBackend</code> <code>effective_storage_class</code> belongs to, when the
     * platform's volume catalogue links it. <code>null</code> when the class is not linked to a
     * backend.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeBackend() {
        return volumeBackend.asOptional();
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
        ContainerAppVolumeUsageDto that = (ContainerAppVolumeUsageDto) o;
        return Objects.equals(backup, that.backup)
                && Objects.equals(capacityBytes, that.capacityBytes)
                && Objects.equals(claimName, that.claimName)
                && Objects.equals(effectiveStorageClass, that.effectiveStorageClass)
                && Objects.equals(effectiveVolumeBackend, that.effectiveVolumeBackend)
                && Objects.equals(mountPath, that.mountPath)
                && Objects.equals(name, that.name)
                && Objects.equals(size, that.size)
                && Objects.equals(storageClass, that.storageClass)
                && Objects.equals(usagePercent, that.usagePercent)
                && Objects.equals(usedBytes, that.usedBytes)
                && Objects.equals(volumeBackend, that.volumeBackend)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backup,
                capacityBytes,
                claimName,
                effectiveStorageClass,
                effectiveVolumeBackend,
                mountPath,
                name,
                size,
                storageClass,
                usagePercent,
                usedBytes,
                volumeBackend,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppVolumeUsageDto{"
                + "backup="
                + backup
                + ", capacityBytes="
                + capacityBytes
                + ", claimName="
                + claimName
                + ", effectiveStorageClass="
                + effectiveStorageClass
                + ", effectiveVolumeBackend="
                + effectiveVolumeBackend
                + ", mountPath="
                + mountPath
                + ", name="
                + name
                + ", size="
                + size
                + ", storageClass="
                + storageClass
                + ", usagePercent="
                + usagePercent
                + ", usedBytes="
                + usedBytes
                + ", volumeBackend="
                + volumeBackend
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppVolumeUsageDto}. */
    public static final class Builder {
        private JsonField<VolumeBackupCoverageResponse> backup = JsonField.missing();
        private JsonField<Long> capacityBytes = JsonField.missing();
        private String claimName;
        private JsonField<String> effectiveStorageClass = JsonField.missing();
        private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();
        private String mountPath;
        private String name;
        private String size;
        private JsonField<String> storageClass = JsonField.missing();
        private JsonField<Double> usagePercent = JsonField.missing();
        private JsonField<Long> usedBytes = JsonField.missing();
        private JsonField<String> volumeBackend = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backup} property.
         *
         * @param backup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backup(VolumeBackupCoverageResponse backup) {
            this.backup = JsonField.ofNullable(backup);
            return this;
        }

        /**
         * The filesystem's capacity in bytes — a little under <code>size</code>, the filesystem
         * keeps its own overhead. <code>null</code> without a recent sample.
         *
         * @param capacityBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder capacityBytes(Long capacityBytes) {
            this.capacityBytes = JsonField.ofNullable(capacityBytes);
            return this;
        }

        /**
         * The <code>PersistentVolumeClaim</code> backing it (<code>&lt;app&gt;-&lt;name&gt;</code>
         * ).
         *
         * @param claimName the value
         * @return this builder
         */
        public Builder claimName(String claimName) {
            this.claimName = claimName;
            return this;
        }

        /**
         * The class the volume is actually on: the class the operator recorded for it (<code>
         * status.volumes</code>), else the cluster default's name when the volume took it, else
         * <code>storage_class</code>. <code>null</code> when none is known.
         *
         * @param effectiveStorageClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveStorageClass(String effectiveStorageClass) {
            this.effectiveStorageClass = JsonField.ofNullable(effectiveStorageClass);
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
         * Absolute mount path inside the container.
         *
         * @param mountPath the value
         * @return this builder
         */
        public Builder mountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }

        /**
         * <code>spec.persistence[*].name</code> — the volume's logical name within the app.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Requested size, the K8s quantity the app was created with (e.g. <code>10Gi</code>).
         *
         * @param size the value
         * @return this builder
         */
        public Builder size(String size) {
            this.size = size;
            return this;
        }

        /**
         * StorageClass the claim was provisioned from; <code>null</code> when the cluster default
         * applies.
         *
         * @param storageClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageClass(String storageClass) {
            this.storageClass = JsonField.ofNullable(storageClass);
            return this;
        }

        /**
         * <code>used / capacity</code> in percent; <code>null</code> when either side is unknown.
         *
         * @param usagePercent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder usagePercent(Double usagePercent) {
            this.usagePercent = JsonField.ofNullable(usagePercent);
            return this;
        }

        /**
         * Bytes in use on the volume's filesystem. <code>null</code> without a recent sample — the
         * kubelet only reports a volume while a pod has it mounted.
         *
         * @param usedBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder usedBytes(Long usedBytes) {
            this.usedBytes = JsonField.ofNullable(usedBytes);
            return this;
        }

        /**
         * The <code>VolumeBackend</code> <code>effective_storage_class</code> belongs to, when the
         * platform's volume catalogue links it. <code>null</code> when the class is not linked to a
         * backend.
         *
         * @param volumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackend(String volumeBackend) {
            this.volumeBackend = JsonField.ofNullable(volumeBackend);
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
         * The {@code ContainerAppVolumeUsageDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppVolumeUsageDto build() {
            Utils.checkRequired(claimName, "claim_name");
            Utils.checkRequired(mountPath, "mount_path");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(size, "size");
            return new ContainerAppVolumeUsageDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppVolumeUsageDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppVolumeUsageDto fromJson(String json) {
        return Utils.parse(json, ContainerAppVolumeUsageDto.class);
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

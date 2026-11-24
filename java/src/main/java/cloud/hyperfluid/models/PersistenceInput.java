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
 * One persistent volume attached to the container.
 *
 * <p>Lifecycle is coupled to the <code>ContainerApp</code> — deleting the app deletes the PVC,
 * which in turn releases the PV per its StorageClass <code>reclaimPolicy</code>. <code>size</code>,
 * <code>storageClass</code> and <code>access</code> are immutable after creation (volume expansion
 * is out of scope for v1).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PersistenceInput {
    @JsonProperty("access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PersistenceAccess> access = JsonField.missing();

    @JsonProperty("mount_path")
    private String mountPath;

    @JsonProperty("name")
    private String name;

    @JsonProperty("restore_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> restoreFrom = JsonField.missing();

    @JsonProperty("size")
    private String size;

    @JsonProperty("storage_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storageClass = JsonField.missing();

    @JsonProperty("volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackend = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PersistenceInput() {}

    private PersistenceInput(Builder builder) {
        this.access = builder.access;
        this.mountPath = builder.mountPath;
        this.name = builder.name;
        this.restoreFrom = builder.restoreFrom;
        this.size = builder.size;
        this.storageClass = builder.storageClass;
        this.volumeBackend = builder.volumeBackend;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PersistenceInput}.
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
        builder.access = access;
        builder.mountPath = mountPath;
        builder.name = name;
        builder.restoreFrom = restoreFrom;
        builder.size = size;
        builder.storageClass = storageClass;
        builder.volumeBackend = volumeBackend;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PersistenceAccess> access() {
        return access.asOptional();
    }

    /**
     * Absolute filesystem path inside the container, e.g. <code>/data</code>.
     *
     * @return the value, never null
     */
    public String mountPath() {
        return Utils.required(mountPath, "mount_path");
    }

    /**
     * Logical name within the <code>ContainerApp</code>. Must be a DNS-1123 label fragment
     * (lowercase letters, digits, hyphens; 1-50 chars; cannot start or end with a hyphen).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * A restore point (<code>GET /volume-backups</code>) of an app's volume to create this volume
     * from. The restore is started before the app and holds the volume until it is done, so the app
     * starts on the restored data. Needs <code>volume_backup:restore</code>; <code>400</code> when
     * the volume is smaller than the point (<code>restore_size_bytes</code>) or <code>perReplica
     * </code>, <code>409</code> when the point is not complete. Not stored in the app.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> restoreFrom() {
        return restoreFrom.asOptional();
    }

    /**
     * K8s storage quantity, e.g. <code>"10Gi"</code>, <code>"500Mi"</code>.
     *
     * @return the value, never null
     */
    public String size() {
        return Utils.required(size, "size");
    }

    /**
     * StorageClass name. When omitted, the cluster default is used. Under the <code>Enforced</code>
     * volume catalogue the class must belong to a backend granted to the environment (else 422);
     * prefer <code>volume_backend</code>. Mutually exclusive with <code>volume_backend</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storageClass() {
        return storageClass.asOptional();
    }

    /**
     * Volume backend (a <code>VolumeBackend</code> id, from <code>
     * GET /organizations/{id}/volume-backends</code>) to place the volume on. Omitted, the platform
     * resolves the default at reconcile time and nothing is stored. Mutually exclusive with <code>
     * storage_class</code>; <code>403</code> when the backend is not granted to the environment,
     * <code>422</code> when it is not ready or does not serve this volume's access mode.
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
        PersistenceInput that = (PersistenceInput) o;
        return Objects.equals(access, that.access)
                && Objects.equals(mountPath, that.mountPath)
                && Objects.equals(name, that.name)
                && Objects.equals(restoreFrom, that.restoreFrom)
                && Objects.equals(size, that.size)
                && Objects.equals(storageClass, that.storageClass)
                && Objects.equals(volumeBackend, that.volumeBackend)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                access,
                mountPath,
                name,
                restoreFrom,
                size,
                storageClass,
                volumeBackend,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PersistenceInput{"
                + "access="
                + access
                + ", mountPath="
                + mountPath
                + ", name="
                + name
                + ", restoreFrom="
                + restoreFrom
                + ", size="
                + size
                + ", storageClass="
                + storageClass
                + ", volumeBackend="
                + volumeBackend
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PersistenceInput}. */
    public static final class Builder {
        private JsonField<PersistenceAccess> access = JsonField.missing();
        private String mountPath;
        private String name;
        private JsonField<String> restoreFrom = JsonField.missing();
        private String size;
        private JsonField<String> storageClass = JsonField.missing();
        private JsonField<String> volumeBackend = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder access(PersistenceAccess access) {
            this.access = JsonField.ofNullable(access);
            return this;
        }

        /**
         * Absolute filesystem path inside the container, e.g. <code>/data</code>.
         *
         * @param mountPath the value
         * @return this builder
         */
        public Builder mountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }

        /**
         * Logical name within the <code>ContainerApp</code>. Must be a DNS-1123 label fragment
         * (lowercase letters, digits, hyphens; 1-50 chars; cannot start or end with a hyphen).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * A restore point (<code>GET /volume-backups</code>) of an app's volume to create this
         * volume from. The restore is started before the app and holds the volume until it is done,
         * so the app starts on the restored data. Needs <code>volume_backup:restore</code>; <code>
         * 400</code> when the volume is smaller than the point (<code>restore_size_bytes</code>) or
         * <code>perReplica</code>, <code>409</code> when the point is not complete. Not stored in
         * the app.
         *
         * @param restoreFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restoreFrom(String restoreFrom) {
            this.restoreFrom = JsonField.ofNullable(restoreFrom);
            return this;
        }

        /**
         * K8s storage quantity, e.g. <code>"10Gi"</code>, <code>"500Mi"</code>.
         *
         * @param size the value
         * @return this builder
         */
        public Builder size(String size) {
            this.size = size;
            return this;
        }

        /**
         * StorageClass name. When omitted, the cluster default is used. Under the <code>Enforced
         * </code> volume catalogue the class must belong to a backend granted to the environment
         * (else 422); prefer <code>volume_backend</code>. Mutually exclusive with <code>
         * volume_backend</code>.
         *
         * @param storageClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageClass(String storageClass) {
            this.storageClass = JsonField.ofNullable(storageClass);
            return this;
        }

        /**
         * Volume backend (a <code>VolumeBackend</code> id, from <code>
         * GET /organizations/{id}/volume-backends</code>) to place the volume on. Omitted, the
         * platform resolves the default at reconcile time and nothing is stored. Mutually exclusive
         * with <code>storage_class</code>; <code>403</code> when the backend is not granted to the
         * environment, <code>422</code> when it is not ready or does not serve this volume's access
         * mode.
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
         * The {@code PersistenceInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PersistenceInput build() {
            Utils.checkRequired(mountPath, "mount_path");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(size, "size");
            return new PersistenceInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code PersistenceInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PersistenceInput fromJson(String json) {
        return Utils.parse(json, PersistenceInput.class);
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

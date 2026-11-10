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
 * The environment's shared work volume (ADR-0050 §2). Omitted fields resolve to the platform
 * defaults.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NextflowStorageRequest {
    @JsonProperty("size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> size = JsonField.missing();

    @JsonProperty("storage_class_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storageClassName = JsonField.missing();

    @JsonProperty("volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackend = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowStorageRequest() {}

    private NextflowStorageRequest(Builder builder) {
        this.size = builder.size;
        this.storageClassName = builder.storageClassName;
        this.volumeBackend = builder.volumeBackend;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowStorageRequest}.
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
        builder.size = size;
        builder.storageClassName = storageClassName;
        builder.volumeBackend = volumeBackend;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Requested size of the work volume, as a Kubernetes quantity (<code>500Gi</code>). May grow; a
     * PATCH that would shrink it is refused with a 400.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> size() {
        return size.asOptional();
    }

    /**
     * <code>ReadWriteMany</code> StorageClass. Immutable once bound: a PATCH that would change it
     * away from an already-set value is refused with a 400.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storageClassName() {
        return storageClassName.asOptional();
    }

    /**
     * Volume backend (a <code>VolumeBackend</code> id, from <code>
     * GET /organizations/{id}/volume-backends?product=NextflowWork</code>) for the work volume,
     * which needs <code>ReadWriteMany</code>. Omitted, the platform resolves the default at
     * reconcile time and nothing is stored. Mutually exclusive with <code>storage_class_name</code>
     * ; <code>403</code> when the backend is not granted to the environment, <code>422</code> when
     * it is not ready or is not <code>ReadWriteMany</code>. Never returned: reads show the
     * effective backend.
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
        NextflowStorageRequest that = (NextflowStorageRequest) o;
        return Objects.equals(size, that.size)
                && Objects.equals(storageClassName, that.storageClassName)
                && Objects.equals(volumeBackend, that.volumeBackend)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(size, storageClassName, volumeBackend, additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowStorageRequest{"
                + "size="
                + size
                + ", storageClassName="
                + storageClassName
                + ", volumeBackend="
                + volumeBackend
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowStorageRequest}. */
    public static final class Builder {
        private JsonField<String> size = JsonField.missing();
        private JsonField<String> storageClassName = JsonField.missing();
        private JsonField<String> volumeBackend = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Requested size of the work volume, as a Kubernetes quantity (<code>500Gi</code>). May
         * grow; a PATCH that would shrink it is refused with a 400.
         *
         * @param size the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder size(String size) {
            this.size = JsonField.ofNullable(size);
            return this;
        }

        /**
         * <code>ReadWriteMany</code> StorageClass. Immutable once bound: a PATCH that would change
         * it away from an already-set value is refused with a 400.
         *
         * @param storageClassName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageClassName(String storageClassName) {
            this.storageClassName = JsonField.ofNullable(storageClassName);
            return this;
        }

        /**
         * Volume backend (a <code>VolumeBackend</code> id, from <code>
         * GET /organizations/{id}/volume-backends?product=NextflowWork</code>) for the work volume,
         * which needs <code>ReadWriteMany</code>. Omitted, the platform resolves the default at
         * reconcile time and nothing is stored. Mutually exclusive with <code>storage_class_name
         * </code>; <code>403</code> when the backend is not granted to the environment, <code>422
         * </code> when it is not ready or is not <code>ReadWriteMany</code>. Never returned: reads
         * show the effective backend.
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
         * The {@code NextflowStorageRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowStorageRequest build() {
            return new NextflowStorageRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowStorageRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowStorageRequest fromJson(String json) {
        return Utils.parse(json, NextflowStorageRequest.class);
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

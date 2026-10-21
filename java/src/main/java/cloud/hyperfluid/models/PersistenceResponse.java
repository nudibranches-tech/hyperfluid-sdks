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
 * One persistent volume attached to the container, as returned to the UI.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PersistenceResponse {
    @JsonProperty("access")
    private PersistenceAccess access;

    @JsonProperty("mount_path")
    private String mountPath;

    @JsonProperty("name")
    private String name;

    @JsonProperty("size")
    private String size;

    @JsonProperty("storage_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storageClass = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PersistenceResponse() {}

    private PersistenceResponse(Builder builder) {
        this.access = builder.access;
        this.mountPath = builder.mountPath;
        this.name = builder.name;
        this.size = builder.size;
        this.storageClass = builder.storageClass;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PersistenceResponse}.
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
        builder.size = size;
        builder.storageClass = storageClass;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, never null
     */
    public PersistenceAccess access() {
        return Utils.required(access, "access");
    }

    /**
     * The {@code mount_path} property.
     *
     * @return the value, never null
     */
    public String mountPath() {
        return Utils.required(mountPath, "mount_path");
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
     * The {@code size} property.
     *
     * @return the value, never null
     */
    public String size() {
        return Utils.required(size, "size");
    }

    /**
     * The {@code storage_class} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storageClass() {
        return storageClass.asOptional();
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
        PersistenceResponse that = (PersistenceResponse) o;
        return Objects.equals(access, that.access)
                && Objects.equals(mountPath, that.mountPath)
                && Objects.equals(name, that.name)
                && Objects.equals(size, that.size)
                && Objects.equals(storageClass, that.storageClass)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(access, mountPath, name, size, storageClass, additionalProperties);
    }

    @Override
    public String toString() {
        return "PersistenceResponse{"
                + "access="
                + access
                + ", mountPath="
                + mountPath
                + ", name="
                + name
                + ", size="
                + size
                + ", storageClass="
                + storageClass
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PersistenceResponse}. */
    public static final class Builder {
        private PersistenceAccess access;
        private String mountPath;
        private String name;
        private String size;
        private JsonField<String> storageClass = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(PersistenceAccess access) {
            this.access = access;
            return this;
        }

        /**
         * The {@code mount_path} property.
         *
         * @param mountPath the value
         * @return this builder
         */
        public Builder mountPath(String mountPath) {
            this.mountPath = mountPath;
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
         * The {@code size} property.
         *
         * @param size the value
         * @return this builder
         */
        public Builder size(String size) {
            this.size = size;
            return this;
        }

        /**
         * The {@code storage_class} property.
         *
         * @param storageClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageClass(String storageClass) {
            this.storageClass = JsonField.ofNullable(storageClass);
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
         * The {@code PersistenceResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PersistenceResponse build() {
            Utils.checkRequired(access, "access");
            Utils.checkRequired(mountPath, "mount_path");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(size, "size");
            return new PersistenceResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code PersistenceResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PersistenceResponse fromJson(String json) {
        return Utils.parse(json, PersistenceResponse.class);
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

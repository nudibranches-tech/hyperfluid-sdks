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
public final class Persistence {
    @JsonProperty("mount_path")
    private String mountPath;

    @JsonProperty("name")
    private String name;

    @JsonProperty("size")
    private String size;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Persistence() {}

    private Persistence(Builder builder) {
        this.mountPath = builder.mountPath;
        this.name = builder.name;
        this.size = builder.size;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Persistence}.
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
        builder.mountPath = mountPath;
        builder.name = name;
        builder.size = size;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
        Persistence that = (Persistence) o;
        return Objects.equals(mountPath, that.mountPath)
                && Objects.equals(name, that.name)
                && Objects.equals(size, that.size)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mountPath, name, size, additionalProperties);
    }

    @Override
    public String toString() {
        return "Persistence{"
                + "mountPath="
                + mountPath
                + ", name="
                + name
                + ", size="
                + size
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Persistence}. */
    public static final class Builder {
        private String mountPath;
        private String name;
        private String size;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code Persistence}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Persistence build() {
            Utils.checkRequired(mountPath, "mount_path");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(size, "size");
            return new Persistence(this);
        }
    }

    /**
     * Parse {@code json} as {@code Persistence}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Persistence fromJson(String json) {
        return Utils.parse(json, Persistence.class);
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

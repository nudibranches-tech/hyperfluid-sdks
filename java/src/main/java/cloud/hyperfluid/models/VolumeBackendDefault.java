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

/**
 * The backend a volume of the product lands on when the request names none.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeBackendDefault {
    @JsonProperty("backend")
    private String backend;

    @JsonProperty("level")
    private VolumeDefaultLevel level;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeBackendDefault() {}

    private VolumeBackendDefault(Builder builder) {
        this.backend = builder.backend;
        this.level = builder.level;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeBackendDefault}.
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
        builder.backend = backend;
        builder.level = level;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backend} property.
     *
     * @return the value, never null
     */
    public String backend() {
        return Utils.required(backend, "backend");
    }

    /**
     * The {@code level} property.
     *
     * @return the value, never null
     */
    public VolumeDefaultLevel level() {
        return Utils.required(level, "level");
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
        VolumeBackendDefault that = (VolumeBackendDefault) o;
        return Objects.equals(backend, that.backend)
                && Objects.equals(level, that.level)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(backend, level, additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeBackendDefault{"
                + "backend="
                + backend
                + ", level="
                + level
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeBackendDefault}. */
    public static final class Builder {
        private String backend;
        private VolumeDefaultLevel level;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backend} property.
         *
         * @param backend the value
         * @return this builder
         */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /**
         * The {@code level} property.
         *
         * @param level the value
         * @return this builder
         */
        public Builder level(VolumeDefaultLevel level) {
            this.level = level;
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
         * The {@code VolumeBackendDefault}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeBackendDefault build() {
            Utils.checkRequired(backend, "backend");
            Utils.checkRequired(level, "level");
            return new VolumeBackendDefault(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeBackendDefault}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeBackendDefault fromJson(String json) {
        return Utils.parse(json, VolumeBackendDefault.class);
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

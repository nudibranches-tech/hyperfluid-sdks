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
 * An OS/architecture pair. Shared with the registry read views ([<code>TagResponse</code>
 * ](crate::hf_console::inbound::http::handlers::registry_views::TagResponse)<code>::platforms
 * </code>) — a single <code>Platform</code> DTO rather than a second one per consumer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Platform {
    @JsonProperty("arch")
    private String arch;

    @JsonProperty("os")
    private String os;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Platform() {}

    private Platform(Builder builder) {
        this.arch = builder.arch;
        this.os = builder.os;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Platform}.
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
        builder.arch = arch;
        builder.os = os;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code arch} property.
     *
     * @return the value, never null
     */
    public String arch() {
        return Utils.required(arch, "arch");
    }

    /**
     * The {@code os} property.
     *
     * @return the value, never null
     */
    public String os() {
        return Utils.required(os, "os");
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
        Platform that = (Platform) o;
        return Objects.equals(arch, that.arch)
                && Objects.equals(os, that.os)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(arch, os, additionalProperties);
    }

    @Override
    public String toString() {
        return "Platform{"
                + "arch="
                + arch
                + ", os="
                + os
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Platform}. */
    public static final class Builder {
        private String arch;
        private String os;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code arch} property.
         *
         * @param arch the value
         * @return this builder
         */
        public Builder arch(String arch) {
            this.arch = arch;
            return this;
        }

        /**
         * The {@code os} property.
         *
         * @param os the value
         * @return this builder
         */
        public Builder os(String os) {
            this.os = os;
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
         * The {@code Platform}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Platform build() {
            Utils.checkRequired(arch, "arch");
            Utils.checkRequired(os, "os");
            return new Platform(this);
        }
    }

    /**
     * Parse {@code json} as {@code Platform}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Platform fromJson(String json) {
        return Utils.parse(json, Platform.class);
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

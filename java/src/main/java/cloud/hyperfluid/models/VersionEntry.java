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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VersionEntry {
    @JsonProperty("platforms")
    private List<Platform> platforms;

    @JsonProperty("protocols")
    private List<String> protocols;

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VersionEntry() {}

    private VersionEntry(Builder builder) {
        this.platforms = Utils.copyList(builder.platforms);
        this.protocols = Utils.copyList(builder.protocols);
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VersionEntry}.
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
        builder.platforms = Utils.mutableList(platforms);
        builder.protocols = Utils.mutableList(protocols);
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code platforms} property.
     *
     * @return the value, never null
     */
    public List<Platform> platforms() {
        return Utils.required(platforms, "platforms");
    }

    /**
     * The {@code protocols} property.
     *
     * @return the value, never null
     */
    public List<String> protocols() {
        return Utils.required(protocols, "protocols");
    }

    /**
     * The {@code version} property.
     *
     * @return the value, never null
     */
    public String version() {
        return Utils.required(version, "version");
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
        VersionEntry that = (VersionEntry) o;
        return Objects.equals(platforms, that.platforms)
                && Objects.equals(protocols, that.protocols)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(platforms, protocols, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "VersionEntry{"
                + "platforms="
                + platforms
                + ", protocols="
                + protocols
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VersionEntry}. */
    public static final class Builder {
        private List<Platform> platforms;
        private List<String> protocols;
        private String version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code platforms} property.
         *
         * @param platforms the value
         * @return this builder
         */
        public Builder platforms(List<Platform> platforms) {
            this.platforms = Utils.mutableList(platforms);
            return this;
        }

        /**
         * Adds an item to {@code platforms}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPlatformsItem(Platform item) {
            if (this.platforms == null) {
                this.platforms = new ArrayList<>();
            }
            this.platforms.add(item);
            return this;
        }

        /**
         * The {@code protocols} property.
         *
         * @param protocols the value
         * @return this builder
         */
        public Builder protocols(List<String> protocols) {
            this.protocols = Utils.mutableList(protocols);
            return this;
        }

        /**
         * Adds an item to {@code protocols}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProtocolsItem(String item) {
            if (this.protocols == null) {
                this.protocols = new ArrayList<>();
            }
            this.protocols.add(item);
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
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
         * The {@code VersionEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VersionEntry build() {
            Utils.checkRequired(platforms, "platforms");
            Utils.checkRequired(protocols, "protocols");
            Utils.checkRequired(version, "version");
            return new VersionEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code VersionEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VersionEntry fromJson(String json) {
        return Utils.parse(json, VersionEntry.class);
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

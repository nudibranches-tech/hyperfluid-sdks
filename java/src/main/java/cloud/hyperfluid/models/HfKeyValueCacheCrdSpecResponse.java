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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HfKeyValueCacheCrdSpecResponse {
    @JsonProperty("image")
    private String image;

    @JsonProperty("maxmemory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maxmemory = JsonField.missing();

    @JsonProperty("maxmemory_policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maxmemoryPolicy = JsonField.missing();

    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HfKeyValueCacheCrdSpecResponse() {}

    private HfKeyValueCacheCrdSpecResponse(Builder builder) {
        this.image = builder.image;
        this.maxmemory = builder.maxmemory;
        this.maxmemoryPolicy = builder.maxmemoryPolicy;
        this.resources = builder.resources;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HfKeyValueCacheCrdSpecResponse}.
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
        builder.image = image;
        builder.maxmemory = maxmemory;
        builder.maxmemoryPolicy = maxmemoryPolicy;
        builder.resources = resources;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code image} property.
     *
     * @return the value, never null
     */
    public String image() {
        return Utils.required(image, "image");
    }

    /**
     * The {@code maxmemory} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maxmemory() {
        return maxmemory.asOptional();
    }

    /**
     * The {@code maxmemory_policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maxmemoryPolicy() {
        return maxmemoryPolicy.asOptional();
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceRequirementsSpec> resources() {
        return resources.asOptional();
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
        HfKeyValueCacheCrdSpecResponse that = (HfKeyValueCacheCrdSpecResponse) o;
        return Objects.equals(image, that.image)
                && Objects.equals(maxmemory, that.maxmemory)
                && Objects.equals(maxmemoryPolicy, that.maxmemoryPolicy)
                && Objects.equals(resources, that.resources)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(image, maxmemory, maxmemoryPolicy, resources, additionalProperties);
    }

    @Override
    public String toString() {
        return "HfKeyValueCacheCrdSpecResponse{"
                + "image="
                + image
                + ", maxmemory="
                + maxmemory
                + ", maxmemoryPolicy="
                + maxmemoryPolicy
                + ", resources="
                + resources
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HfKeyValueCacheCrdSpecResponse}. */
    public static final class Builder {
        private String image;
        private JsonField<String> maxmemory = JsonField.missing();
        private JsonField<String> maxmemoryPolicy = JsonField.missing();
        private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code image} property.
         *
         * @param image the value
         * @return this builder
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * The {@code maxmemory} property.
         *
         * @param maxmemory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxmemory(String maxmemory) {
            this.maxmemory = JsonField.ofNullable(maxmemory);
            return this;
        }

        /**
         * The {@code maxmemory_policy} property.
         *
         * @param maxmemoryPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxmemoryPolicy(String maxmemoryPolicy) {
            this.maxmemoryPolicy = JsonField.ofNullable(maxmemoryPolicy);
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resources(ResourceRequirementsSpec resources) {
            this.resources = JsonField.ofNullable(resources);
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
         * The {@code HfKeyValueCacheCrdSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HfKeyValueCacheCrdSpecResponse build() {
            Utils.checkRequired(image, "image");
            return new HfKeyValueCacheCrdSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HfKeyValueCacheCrdSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HfKeyValueCacheCrdSpecResponse fromJson(String json) {
        return Utils.parse(json, HfKeyValueCacheCrdSpecResponse.class);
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

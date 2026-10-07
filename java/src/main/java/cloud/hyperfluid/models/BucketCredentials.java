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
public final class BucketCredentials {
    @JsonProperty("access_key")
    private String accessKey;

    @JsonProperty("endpoint")
    private String endpoint;

    @JsonProperty("secret_key")
    private String secretKey;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketCredentials() {}

    private BucketCredentials(Builder builder) {
        this.accessKey = builder.accessKey;
        this.endpoint = builder.endpoint;
        this.secretKey = builder.secretKey;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketCredentials}.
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
        builder.accessKey = accessKey;
        builder.endpoint = endpoint;
        builder.secretKey = secretKey;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_key} property.
     *
     * @return the value, never null
     */
    public String accessKey() {
        return Utils.required(accessKey, "access_key");
    }

    /**
     * The {@code endpoint} property.
     *
     * @return the value, never null
     */
    public String endpoint() {
        return Utils.required(endpoint, "endpoint");
    }

    /**
     * The {@code secret_key} property.
     *
     * @return the value, never null
     */
    public String secretKey() {
        return Utils.required(secretKey, "secret_key");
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
        BucketCredentials that = (BucketCredentials) o;
        return Objects.equals(accessKey, that.accessKey)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(secretKey, that.secretKey)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accessKey, endpoint, secretKey, additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketCredentials{"
                + "accessKey="
                + accessKey
                + ", endpoint="
                + endpoint
                + ", secretKey="
                + secretKey
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketCredentials}. */
    public static final class Builder {
        private String accessKey;
        private String endpoint;
        private String secretKey;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_key} property.
         *
         * @param accessKey the value
         * @return this builder
         */
        public Builder accessKey(String accessKey) {
            this.accessKey = accessKey;
            return this;
        }

        /**
         * The {@code endpoint} property.
         *
         * @param endpoint the value
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * The {@code secret_key} property.
         *
         * @param secretKey the value
         * @return this builder
         */
        public Builder secretKey(String secretKey) {
            this.secretKey = secretKey;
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
         * The {@code BucketCredentials}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketCredentials build() {
            Utils.checkRequired(accessKey, "access_key");
            Utils.checkRequired(endpoint, "endpoint");
            Utils.checkRequired(secretKey, "secret_key");
            return new BucketCredentials(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketCredentials}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketCredentials fromJson(String json) {
        return Utils.parse(json, BucketCredentials.class);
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

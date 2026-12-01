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
import java.util.UUID;

/**
 * A higher budget or rate for one of the requester's own API keys.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LlmKeyLimitRequest {
    @JsonProperty("api_key_id")
    private UUID apiKeyId;

    @JsonProperty("limit")
    private LlmKeyLimit limit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LlmKeyLimitRequest() {}

    private LlmKeyLimitRequest(Builder builder) {
        this.apiKeyId = builder.apiKeyId;
        this.limit = builder.limit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LlmKeyLimitRequest}.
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
        builder.apiKeyId = apiKeyId;
        builder.limit = limit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code api_key_id} property.
     *
     * @return the value, never null
     */
    public UUID apiKeyId() {
        return Utils.required(apiKeyId, "api_key_id");
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, never null
     */
    public LlmKeyLimit limit() {
        return Utils.required(limit, "limit");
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
        LlmKeyLimitRequest that = (LlmKeyLimitRequest) o;
        return Objects.equals(apiKeyId, that.apiKeyId)
                && Objects.equals(limit, that.limit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apiKeyId, limit, additionalProperties);
    }

    @Override
    public String toString() {
        return "LlmKeyLimitRequest{"
                + "apiKeyId="
                + apiKeyId
                + ", limit="
                + limit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LlmKeyLimitRequest}. */
    public static final class Builder {
        private UUID apiKeyId;
        private LlmKeyLimit limit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code api_key_id} property.
         *
         * @param apiKeyId the value
         * @return this builder
         */
        public Builder apiKeyId(UUID apiKeyId) {
            this.apiKeyId = apiKeyId;
            return this;
        }

        /**
         * The {@code limit} property.
         *
         * @param limit the value
         * @return this builder
         */
        public Builder limit(LlmKeyLimit limit) {
            this.limit = limit;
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
         * The {@code LlmKeyLimitRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LlmKeyLimitRequest build() {
            Utils.checkRequired(apiKeyId, "api_key_id");
            Utils.checkRequired(limit, "limit");
            return new LlmKeyLimitRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code LlmKeyLimitRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LlmKeyLimitRequest fromJson(String json) {
        return Utils.parse(json, LlmKeyLimitRequest.class);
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

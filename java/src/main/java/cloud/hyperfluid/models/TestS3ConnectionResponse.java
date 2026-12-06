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
 * <code>success</code> is false when the probe ran and failed; <code>message</code> names the step
 * that failed (<code>endpoint</code>, <code>secret</code>, <code>bucket</code>, <code>list</code>)
 * and never the key.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TestS3ConnectionResponse {
    @JsonProperty("message")
    private String message;

    @JsonProperty("success")
    private Boolean success;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestS3ConnectionResponse() {}

    private TestS3ConnectionResponse(Builder builder) {
        this.message = builder.message;
        this.success = builder.success;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestS3ConnectionResponse}.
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
        builder.message = message;
        builder.success = success;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * The {@code success} property.
     *
     * @return the value, never null
     */
    public Boolean success() {
        return Utils.required(success, "success");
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
        TestS3ConnectionResponse that = (TestS3ConnectionResponse) o;
        return Objects.equals(message, that.message)
                && Objects.equals(success, that.success)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(message, success, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestS3ConnectionResponse{"
                + "message="
                + message
                + ", success="
                + success
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestS3ConnectionResponse}. */
    public static final class Builder {
        private String message;
        private Boolean success;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * The {@code success} property.
         *
         * @param success the value
         * @return this builder
         */
        public Builder success(Boolean success) {
            this.success = success;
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
         * The {@code TestS3ConnectionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestS3ConnectionResponse build() {
            Utils.checkRequired(message, "message");
            Utils.checkRequired(success, "success");
            return new TestS3ConnectionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestS3ConnectionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestS3ConnectionResponse fromJson(String json) {
        return Utils.parse(json, TestS3ConnectionResponse.class);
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

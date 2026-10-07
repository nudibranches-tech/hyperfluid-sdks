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
public final class TestOciLoginFailure {
    @JsonProperty("code")
    private String code;

    @JsonProperty("message")
    private String message;

    @JsonProperty("reason")
    private TestOciLoginFailureReason reason;

    @JsonProperty("registry")
    private String registry;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestOciLoginFailure() {}

    private TestOciLoginFailure(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.reason = builder.reason;
        this.registry = builder.registry;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestOciLoginFailure}.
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
        builder.code = code;
        builder.message = message;
        builder.reason = reason;
        builder.registry = registry;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code code} property.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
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
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public TestOciLoginFailureReason reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The {@code registry} property.
     *
     * @return the value, never null
     */
    public String registry() {
        return Utils.required(registry, "registry");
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
        TestOciLoginFailure that = (TestOciLoginFailure) o;
        return Objects.equals(code, that.code)
                && Objects.equals(message, that.message)
                && Objects.equals(reason, that.reason)
                && Objects.equals(registry, that.registry)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, message, reason, registry, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestOciLoginFailure{"
                + "code="
                + code
                + ", message="
                + message
                + ", reason="
                + reason
                + ", registry="
                + registry
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestOciLoginFailure}. */
    public static final class Builder {
        private String code;
        private String message;
        private TestOciLoginFailureReason reason;
        private String registry;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code code} property.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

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
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(TestOciLoginFailureReason reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code registry} property.
         *
         * @param registry the value
         * @return this builder
         */
        public Builder registry(String registry) {
            this.registry = registry;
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
         * The {@code TestOciLoginFailure}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestOciLoginFailure build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(message, "message");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(registry, "registry");
            return new TestOciLoginFailure(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestOciLoginFailure}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestOciLoginFailure fromJson(String json) {
        return Utils.parse(json, TestOciLoginFailure.class);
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

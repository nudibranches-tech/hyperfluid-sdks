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
public final class TestImagePullFailure {
    @JsonProperty("code")
    private String code;

    @JsonProperty("message")
    private String message;

    @JsonProperty("reason")
    private TestImagePullFailureReason reason;

    @JsonProperty("registry")
    private String registry;

    @JsonProperty("repository")
    private String repository;

    @JsonProperty("tag")
    private String tag;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestImagePullFailure() {}

    private TestImagePullFailure(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.reason = builder.reason;
        this.registry = builder.registry;
        this.repository = builder.repository;
        this.tag = builder.tag;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestImagePullFailure}.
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
        builder.repository = repository;
        builder.tag = tag;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Stable identifier the frontend can branch on.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * Human-readable detail, mostly for surfacing in the UI.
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
    public TestImagePullFailureReason reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * Registry host the request was made against.
     *
     * @return the value, never null
     */
    public String registry() {
        return Utils.required(registry, "registry");
    }

    /**
     * Repository portion of the reference.
     *
     * @return the value, never null
     */
    public String repository() {
        return Utils.required(repository, "repository");
    }

    /**
     * Tag (or digest) portion of the reference.
     *
     * @return the value, never null
     */
    public String tag() {
        return Utils.required(tag, "tag");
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
        TestImagePullFailure that = (TestImagePullFailure) o;
        return Objects.equals(code, that.code)
                && Objects.equals(message, that.message)
                && Objects.equals(reason, that.reason)
                && Objects.equals(registry, that.registry)
                && Objects.equals(repository, that.repository)
                && Objects.equals(tag, that.tag)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, message, reason, registry, repository, tag, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestImagePullFailure{"
                + "code="
                + code
                + ", message="
                + message
                + ", reason="
                + reason
                + ", registry="
                + registry
                + ", repository="
                + repository
                + ", tag="
                + tag
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestImagePullFailure}. */
    public static final class Builder {
        private String code;
        private String message;
        private TestImagePullFailureReason reason;
        private String registry;
        private String repository;
        private String tag;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Stable identifier the frontend can branch on.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Human-readable detail, mostly for surfacing in the UI.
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
        public Builder reason(TestImagePullFailureReason reason) {
            this.reason = reason;
            return this;
        }

        /**
         * Registry host the request was made against.
         *
         * @param registry the value
         * @return this builder
         */
        public Builder registry(String registry) {
            this.registry = registry;
            return this;
        }

        /**
         * Repository portion of the reference.
         *
         * @param repository the value
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = repository;
            return this;
        }

        /**
         * Tag (or digest) portion of the reference.
         *
         * @param tag the value
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = tag;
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
         * The {@code TestImagePullFailure}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestImagePullFailure build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(message, "message");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(registry, "registry");
            Utils.checkRequired(repository, "repository");
            Utils.checkRequired(tag, "tag");
            return new TestImagePullFailure(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestImagePullFailure}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestImagePullFailure fromJson(String json) {
        return Utils.parse(json, TestImagePullFailure.class);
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

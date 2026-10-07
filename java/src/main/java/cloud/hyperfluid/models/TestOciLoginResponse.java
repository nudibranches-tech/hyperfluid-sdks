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
public final class TestOciLoginResponse {
    @JsonProperty("failure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TestOciLoginFailure> failure = JsonField.missing();

    @JsonProperty("ok")
    private Boolean ok;

    @JsonProperty("verdict")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TestOciLoginVerdict> verdict = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestOciLoginResponse() {}

    private TestOciLoginResponse(Builder builder) {
        this.failure = builder.failure;
        this.ok = builder.ok;
        this.verdict = builder.verdict;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestOciLoginResponse}.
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
        builder.failure = failure;
        builder.ok = ok;
        builder.verdict = verdict;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code failure} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TestOciLoginFailure> failure() {
        return failure.asOptional();
    }

    /**
     * <code>true</code> when the registry validated the credentials or accepted the request
     * anonymously; <code>false</code> for any structured login failure.
     *
     * @return the value, never null
     */
    public Boolean ok() {
        return Utils.required(ok, "ok");
    }

    /**
     * The {@code verdict} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TestOciLoginVerdict> verdict() {
        return verdict.asOptional();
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
        TestOciLoginResponse that = (TestOciLoginResponse) o;
        return Objects.equals(failure, that.failure)
                && Objects.equals(ok, that.ok)
                && Objects.equals(verdict, that.verdict)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(failure, ok, verdict, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestOciLoginResponse{"
                + "failure="
                + failure
                + ", ok="
                + ok
                + ", verdict="
                + verdict
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestOciLoginResponse}. */
    public static final class Builder {
        private JsonField<TestOciLoginFailure> failure = JsonField.missing();
        private Boolean ok;
        private JsonField<TestOciLoginVerdict> verdict = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code failure} property.
         *
         * @param failure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder failure(TestOciLoginFailure failure) {
            this.failure = JsonField.ofNullable(failure);
            return this;
        }

        /**
         * <code>true</code> when the registry validated the credentials or accepted the request
         * anonymously; <code>false</code> for any structured login failure.
         *
         * @param ok the value
         * @return this builder
         */
        public Builder ok(Boolean ok) {
            this.ok = ok;
            return this;
        }

        /**
         * The {@code verdict} property.
         *
         * @param verdict the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder verdict(TestOciLoginVerdict verdict) {
            this.verdict = JsonField.ofNullable(verdict);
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
         * The {@code TestOciLoginResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestOciLoginResponse build() {
            Utils.checkRequired(ok, "ok");
            return new TestOciLoginResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestOciLoginResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestOciLoginResponse fromJson(String json) {
        return Utils.parse(json, TestOciLoginResponse.class);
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

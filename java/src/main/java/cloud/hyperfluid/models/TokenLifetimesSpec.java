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
public final class TokenLifetimesSpec {
    @JsonProperty("accessTokenSeconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> accessTokenSeconds = JsonField.missing();

    @JsonProperty("sessionIdleSeconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> sessionIdleSeconds = JsonField.missing();

    @JsonProperty("sessionMaxSeconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> sessionMaxSeconds = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TokenLifetimesSpec() {}

    private TokenLifetimesSpec(Builder builder) {
        this.accessTokenSeconds = builder.accessTokenSeconds;
        this.sessionIdleSeconds = builder.sessionIdleSeconds;
        this.sessionMaxSeconds = builder.sessionMaxSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TokenLifetimesSpec}.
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
        builder.accessTokenSeconds = accessTokenSeconds;
        builder.sessionIdleSeconds = sessionIdleSeconds;
        builder.sessionMaxSeconds = sessionMaxSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code accessTokenSeconds} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> accessTokenSeconds() {
        return accessTokenSeconds.asOptional();
    }

    /**
     * A session ends after this much inactivity.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> sessionIdleSeconds() {
        return sessionIdleSeconds.asOptional();
    }

    /**
     * A session ends after this long, active or not.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> sessionMaxSeconds() {
        return sessionMaxSeconds.asOptional();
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
        TokenLifetimesSpec that = (TokenLifetimesSpec) o;
        return Objects.equals(accessTokenSeconds, that.accessTokenSeconds)
                && Objects.equals(sessionIdleSeconds, that.sessionIdleSeconds)
                && Objects.equals(sessionMaxSeconds, that.sessionMaxSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessTokenSeconds, sessionIdleSeconds, sessionMaxSeconds, additionalProperties);
    }

    @Override
    public String toString() {
        return "TokenLifetimesSpec{"
                + "accessTokenSeconds="
                + accessTokenSeconds
                + ", sessionIdleSeconds="
                + sessionIdleSeconds
                + ", sessionMaxSeconds="
                + sessionMaxSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TokenLifetimesSpec}. */
    public static final class Builder {
        private JsonField<Integer> accessTokenSeconds = JsonField.missing();
        private JsonField<Integer> sessionIdleSeconds = JsonField.missing();
        private JsonField<Integer> sessionMaxSeconds = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code accessTokenSeconds} property.
         *
         * @param accessTokenSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder accessTokenSeconds(Integer accessTokenSeconds) {
            this.accessTokenSeconds = JsonField.ofNullable(accessTokenSeconds);
            return this;
        }

        /**
         * A session ends after this much inactivity.
         *
         * @param sessionIdleSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionIdleSeconds(Integer sessionIdleSeconds) {
            this.sessionIdleSeconds = JsonField.ofNullable(sessionIdleSeconds);
            return this;
        }

        /**
         * A session ends after this long, active or not.
         *
         * @param sessionMaxSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionMaxSeconds(Integer sessionMaxSeconds) {
            this.sessionMaxSeconds = JsonField.ofNullable(sessionMaxSeconds);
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
         * The {@code TokenLifetimesSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TokenLifetimesSpec build() {
            return new TokenLifetimesSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code TokenLifetimesSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TokenLifetimesSpec fromJson(String json) {
        return Utils.parse(json, TokenLifetimesSpec.class);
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

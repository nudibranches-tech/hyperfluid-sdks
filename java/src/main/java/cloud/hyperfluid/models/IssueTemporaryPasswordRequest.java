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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IssueTemporaryPasswordRequest {
    @JsonProperty("password_id")
    private UUID passwordId;

    @JsonProperty("scram_verifier")
    private String scramVerifier;

    @JsonProperty("ttl_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> ttlSeconds = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IssueTemporaryPasswordRequest() {}

    private IssueTemporaryPasswordRequest(Builder builder) {
        this.passwordId = builder.passwordId;
        this.scramVerifier = builder.scramVerifier;
        this.ttlSeconds = builder.ttlSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IssueTemporaryPasswordRequest}.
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
        builder.passwordId = passwordId;
        builder.scramVerifier = scramVerifier;
        builder.ttlSeconds = ttlSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A random name the client gives this password, no secret: it tells it from another one of the
     * same member, and gives up that one alone.
     *
     * @return the value, never null
     */
    public UUID passwordId() {
        return Utils.required(passwordId, "password_id");
    }

    /**
     * What PostgreSQL stores for the password, never the password: <code>
     * SCRAM-SHA-256$&lt;iterations&gt;:&lt;salt&gt;$&lt;StoredKey&gt;:&lt;ServerKey&gt;</code>,
     * with a salt of 16 bytes and 4096 to 100000 iterations.
     *
     * @return the value, never null
     */
    public String scramVerifier() {
        return Utils.required(scramVerifier, "scram_verifier");
    }

    /**
     * How long it lasts. An hour when absent, or the organization's maximum when that is less.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> ttlSeconds() {
        return ttlSeconds.asOptional();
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
        IssueTemporaryPasswordRequest that = (IssueTemporaryPasswordRequest) o;
        return Objects.equals(passwordId, that.passwordId)
                && Objects.equals(scramVerifier, that.scramVerifier)
                && Objects.equals(ttlSeconds, that.ttlSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(passwordId, scramVerifier, ttlSeconds, additionalProperties);
    }

    @Override
    public String toString() {
        return "IssueTemporaryPasswordRequest{"
                + "passwordId="
                + passwordId
                + ", scramVerifier="
                + scramVerifier
                + ", ttlSeconds="
                + ttlSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IssueTemporaryPasswordRequest}. */
    public static final class Builder {
        private UUID passwordId;
        private String scramVerifier;
        private JsonField<Long> ttlSeconds = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A random name the client gives this password, no secret: it tells it from another one of
         * the same member, and gives up that one alone.
         *
         * @param passwordId the value
         * @return this builder
         */
        public Builder passwordId(UUID passwordId) {
            this.passwordId = passwordId;
            return this;
        }

        /**
         * What PostgreSQL stores for the password, never the password: <code>
         * SCRAM-SHA-256$&lt;iterations&gt;:&lt;salt&gt;$&lt;StoredKey&gt;:&lt;ServerKey&gt;</code>,
         * with a salt of 16 bytes and 4096 to 100000 iterations.
         *
         * @param scramVerifier the value
         * @return this builder
         */
        public Builder scramVerifier(String scramVerifier) {
            this.scramVerifier = scramVerifier;
            return this;
        }

        /**
         * How long it lasts. An hour when absent, or the organization's maximum when that is less.
         *
         * @param ttlSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ttlSeconds(Long ttlSeconds) {
            this.ttlSeconds = JsonField.ofNullable(ttlSeconds);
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
         * The {@code IssueTemporaryPasswordRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IssueTemporaryPasswordRequest build() {
            Utils.checkRequired(passwordId, "password_id");
            Utils.checkRequired(scramVerifier, "scram_verifier");
            return new IssueTemporaryPasswordRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code IssueTemporaryPasswordRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IssueTemporaryPasswordRequest fromJson(String json) {
        return Utils.parse(json, IssueTemporaryPasswordRequest.class);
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

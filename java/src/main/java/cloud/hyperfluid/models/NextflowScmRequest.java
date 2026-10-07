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

/**
 * Private Git provider the head pulls pipelines from (ADR-0050 §7).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NextflowScmRequest {
    @JsonProperty("platform")
    private NextflowScmPlatform platform;

    @JsonProperty("server")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> server = JsonField.missing();

    @JsonProperty("token_secret")
    private String tokenSecret;

    @JsonProperty("user")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> user = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowScmRequest() {}

    private NextflowScmRequest(Builder builder) {
        this.platform = builder.platform;
        this.server = builder.server;
        this.tokenSecret = builder.tokenSecret;
        this.user = builder.user;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowScmRequest}.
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
        builder.platform = platform;
        builder.server = server;
        builder.tokenSecret = tokenSecret;
        builder.user = user;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code platform} property.
     *
     * @return the value, never null
     */
    public NextflowScmPlatform platform() {
        return Utils.required(platform, "platform");
    }

    /**
     * Base URL of a self-hosted server. <code>None</code> means the platform's public service.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> server() {
        return server.asOptional();
    }

    /**
     * Name of a plaintext secret-manager entry holding the access token.
     *
     * @return the value, never null
     */
    public String tokenSecret() {
        return Utils.required(tokenSecret, "token_secret");
    }

    /**
     * The {@code user} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> user() {
        return user.asOptional();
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
        NextflowScmRequest that = (NextflowScmRequest) o;
        return Objects.equals(platform, that.platform)
                && Objects.equals(server, that.server)
                && Objects.equals(tokenSecret, that.tokenSecret)
                && Objects.equals(user, that.user)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(platform, server, tokenSecret, user, additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowScmRequest{"
                + "platform="
                + platform
                + ", server="
                + server
                + ", tokenSecret="
                + tokenSecret
                + ", user="
                + user
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowScmRequest}. */
    public static final class Builder {
        private NextflowScmPlatform platform;
        private JsonField<String> server = JsonField.missing();
        private String tokenSecret;
        private JsonField<String> user = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code platform} property.
         *
         * @param platform the value
         * @return this builder
         */
        public Builder platform(NextflowScmPlatform platform) {
            this.platform = platform;
            return this;
        }

        /**
         * Base URL of a self-hosted server. <code>None</code> means the platform's public service.
         *
         * @param server the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder server(String server) {
            this.server = JsonField.ofNullable(server);
            return this;
        }

        /**
         * Name of a plaintext secret-manager entry holding the access token.
         *
         * @param tokenSecret the value
         * @return this builder
         */
        public Builder tokenSecret(String tokenSecret) {
            this.tokenSecret = tokenSecret;
            return this;
        }

        /**
         * The {@code user} property.
         *
         * @param user the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder user(String user) {
            this.user = JsonField.ofNullable(user);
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
         * The {@code NextflowScmRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowScmRequest build() {
            Utils.checkRequired(platform, "platform");
            Utils.checkRequired(tokenSecret, "token_secret");
            return new NextflowScmRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowScmRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowScmRequest fromJson(String json) {
        return Utils.parse(json, NextflowScmRequest.class);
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

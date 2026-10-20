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
public final class TestGitCredentialRequest {
    @JsonProperty("base_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> baseUrl = JsonField.missing();

    @JsonProperty("credential")
    private String credential;

    @JsonProperty("provider")
    private GitProvider provider;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestGitCredentialRequest() {}

    private TestGitCredentialRequest(Builder builder) {
        this.baseUrl = builder.baseUrl;
        this.credential = builder.credential;
        this.provider = builder.provider;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestGitCredentialRequest}.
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
        builder.baseUrl = baseUrl;
        builder.credential = credential;
        builder.provider = provider;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The instance, as the source would name it. Absent means the provider's public instance, or
     * the environment's own Forgejo.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> baseUrl() {
        return baseUrl.asOptional();
    }

    /**
     * Name of the Git Credential secret.
     *
     * @return the value, never null
     */
    public String credential() {
        return Utils.required(credential, "credential");
    }

    /**
     * The {@code provider} property.
     *
     * @return the value, never null
     */
    public GitProvider provider() {
        return Utils.required(provider, "provider");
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
        TestGitCredentialRequest that = (TestGitCredentialRequest) o;
        return Objects.equals(baseUrl, that.baseUrl)
                && Objects.equals(credential, that.credential)
                && Objects.equals(provider, that.provider)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(baseUrl, credential, provider, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestGitCredentialRequest{"
                + "baseUrl="
                + baseUrl
                + ", credential="
                + credential
                + ", provider="
                + provider
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestGitCredentialRequest}. */
    public static final class Builder {
        private JsonField<String> baseUrl = JsonField.missing();
        private String credential;
        private GitProvider provider;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The instance, as the source would name it. Absent means the provider's public instance,
         * or the environment's own Forgejo.
         *
         * @param baseUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = JsonField.ofNullable(baseUrl);
            return this;
        }

        /**
         * Name of the Git Credential secret.
         *
         * @param credential the value
         * @return this builder
         */
        public Builder credential(String credential) {
            this.credential = credential;
            return this;
        }

        /**
         * The {@code provider} property.
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(GitProvider provider) {
            this.provider = provider;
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
         * The {@code TestGitCredentialRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestGitCredentialRequest build() {
            Utils.checkRequired(credential, "credential");
            Utils.checkRequired(provider, "provider");
            return new TestGitCredentialRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestGitCredentialRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestGitCredentialRequest fromJson(String json) {
        return Utils.parse(json, TestGitCredentialRequest.class);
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

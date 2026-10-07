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
 * Request body for creating a <code>GithubConnection</code>.
 *
 * <p>Not <code>Serialize</code> for the same reason as [<code>GithubConnectionCredentialDto</code>
 * ]: it carries one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateGithubConnectionRequest {
    @JsonProperty("base_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> baseUrl = JsonField.missing();

    @JsonProperty("credential")
    private GithubConnectionCredentialDto credential;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateGithubConnectionRequest() {}

    private CreateGithubConnectionRequest(Builder builder) {
        this.baseUrl = builder.baseUrl;
        this.credential = builder.credential;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateGithubConnectionRequest}.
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
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * GitHub base URL. Defaults to <code>https://github.com</code>; set for GHES.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> baseUrl() {
        return baseUrl.asOptional();
    }

    /**
     * The {@code credential} property.
     *
     * @return the value, never null
     */
    public GithubConnectionCredentialDto credential() {
        return Utils.required(credential, "credential");
    }

    /**
     * Connection name — a DNS-1123-style label (lowercase alphanumerics and hyphens), unique per
     * organization.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        CreateGithubConnectionRequest that = (CreateGithubConnectionRequest) o;
        return Objects.equals(baseUrl, that.baseUrl)
                && Objects.equals(credential, that.credential)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(baseUrl, credential, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateGithubConnectionRequest{"
                + "baseUrl="
                + baseUrl
                + ", credential="
                + credential
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateGithubConnectionRequest}. */
    public static final class Builder {
        private JsonField<String> baseUrl = JsonField.missing();
        private GithubConnectionCredentialDto credential;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * GitHub base URL. Defaults to <code>https://github.com</code>; set for GHES.
         *
         * @param baseUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = JsonField.ofNullable(baseUrl);
            return this;
        }

        /**
         * The {@code credential} property.
         *
         * @param credential the value
         * @return this builder
         */
        public Builder credential(GithubConnectionCredentialDto credential) {
            this.credential = credential;
            return this;
        }

        /**
         * Connection name — a DNS-1123-style label (lowercase alphanumerics and hyphens), unique
         * per organization.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code CreateGithubConnectionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateGithubConnectionRequest build() {
            Utils.checkRequired(credential, "credential");
            Utils.checkRequired(name, "name");
            return new CreateGithubConnectionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateGithubConnectionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateGithubConnectionRequest fromJson(String json) {
        return Utils.parse(json, CreateGithubConnectionRequest.class);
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

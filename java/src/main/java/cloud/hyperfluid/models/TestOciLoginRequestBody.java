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
public final class TestOciLoginRequestBody {
    @JsonProperty("password")
    private String password;

    @JsonProperty("registry_url")
    private String registryUrl;

    @JsonProperty("username")
    private String username;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestOciLoginRequestBody() {}

    private TestOciLoginRequestBody(Builder builder) {
        this.password = builder.password;
        this.registryUrl = builder.registryUrl;
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestOciLoginRequestBody}.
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
        builder.password = password;
        builder.registryUrl = registryUrl;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code password} property.
     *
     * @return the value, never null
     */
    public String password() {
        return Utils.required(password, "password");
    }

    /**
     * Registry URL, e.g. <code>https://ghcr.io</code> or <code>registry.example.com:5000</code>.
     *
     * @return the value, never null
     */
    public String registryUrl() {
        return Utils.required(registryUrl, "registry_url");
    }

    /**
     * The {@code username} property.
     *
     * @return the value, never null
     */
    public String username() {
        return Utils.required(username, "username");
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
        TestOciLoginRequestBody that = (TestOciLoginRequestBody) o;
        return Objects.equals(password, that.password)
                && Objects.equals(registryUrl, that.registryUrl)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(password, registryUrl, username, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestOciLoginRequestBody{"
                + "password="
                + password
                + ", registryUrl="
                + registryUrl
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestOciLoginRequestBody}. */
    public static final class Builder {
        private String password;
        private String registryUrl;
        private String username;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code password} property.
         *
         * @param password the value
         * @return this builder
         */
        public Builder password(String password) {
            this.password = password;
            return this;
        }

        /**
         * Registry URL, e.g. <code>https://ghcr.io</code> or <code>registry.example.com:5000</code>
         * .
         *
         * @param registryUrl the value
         * @return this builder
         */
        public Builder registryUrl(String registryUrl) {
            this.registryUrl = registryUrl;
            return this;
        }

        /**
         * The {@code username} property.
         *
         * @param username the value
         * @return this builder
         */
        public Builder username(String username) {
            this.username = username;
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
         * The {@code TestOciLoginRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestOciLoginRequestBody build() {
            Utils.checkRequired(password, "password");
            Utils.checkRequired(registryUrl, "registry_url");
            Utils.checkRequired(username, "username");
            return new TestOciLoginRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestOciLoginRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestOciLoginRequestBody fromJson(String json) {
        return Utils.parse(json, TestOciLoginRequestBody.class);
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

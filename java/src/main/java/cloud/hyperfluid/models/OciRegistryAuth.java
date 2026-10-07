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
public final class OciRegistryAuth {
    @JsonProperty("auth")
    private String auth;

    @JsonProperty("password")
    private String password;

    @JsonProperty("username")
    private String username;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OciRegistryAuth() {}

    private OciRegistryAuth(Builder builder) {
        this.auth = builder.auth;
        this.password = builder.password;
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OciRegistryAuth}.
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
        builder.auth = auth;
        builder.password = password;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code auth} property.
     *
     * @return the value, never null
     */
    public String auth() {
        return Utils.required(auth, "auth");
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
        OciRegistryAuth that = (OciRegistryAuth) o;
        return Objects.equals(auth, that.auth)
                && Objects.equals(password, that.password)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(auth, password, username, additionalProperties);
    }

    @Override
    public String toString() {
        return "OciRegistryAuth{"
                + "auth="
                + auth
                + ", password="
                + password
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OciRegistryAuth}. */
    public static final class Builder {
        private String auth;
        private String password;
        private String username;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code auth} property.
         *
         * @param auth the value
         * @return this builder
         */
        public Builder auth(String auth) {
            this.auth = auth;
            return this;
        }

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
         * The {@code OciRegistryAuth}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OciRegistryAuth build() {
            Utils.checkRequired(auth, "auth");
            Utils.checkRequired(password, "password");
            Utils.checkRequired(username, "username");
            return new OciRegistryAuth(this);
        }
    }

    /**
     * Parse {@code json} as {@code OciRegistryAuth}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OciRegistryAuth fromJson(String json) {
        return Utils.parse(json, OciRegistryAuth.class);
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

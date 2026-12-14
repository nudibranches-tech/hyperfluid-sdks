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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class UserPoolClientSpec {
    @JsonProperty("kind")
    private UserPoolClientKind kind;

    @JsonProperty("native")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> native_ = JsonField.missing();

    @JsonProperty("poolRef")
    private String poolRef;

    @JsonProperty("postLogoutRedirectUris")
    private List<String> postLogoutRedirectUris;

    @JsonProperty("redirectUris")
    private List<String> redirectUris;

    @JsonProperty("scopes")
    private List<String> scopes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserPoolClientSpec() {}

    private UserPoolClientSpec(Builder builder) {
        this.kind = builder.kind;
        this.native_ = builder.native_;
        this.poolRef = builder.poolRef;
        this.postLogoutRedirectUris = Utils.copyList(builder.postLogoutRedirectUris);
        this.redirectUris = Utils.copyList(builder.redirectUris);
        this.scopes = Utils.copyList(builder.scopes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserPoolClientSpec}.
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
        builder.kind = kind;
        builder.native_ = native_;
        builder.poolRef = poolRef;
        builder.postLogoutRedirectUris = Utils.mutableList(postLogoutRedirectUris);
        builder.redirectUris = Utils.mutableList(redirectUris);
        builder.scopes = Utils.mutableList(scopes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public UserPoolClientKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * <code>Public</code> only: a native app (RFC 8252 private-use schemes and loopback).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> native_() {
        return native_.asOptional();
    }

    /**
     * Name of a <code>UserPool</code> in the same namespace.
     *
     * @return the value, never null
     */
    public String poolRef() {
        return Utils.required(poolRef, "poolRef");
    }

    /**
     * The {@code postLogoutRedirectUris} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> postLogoutRedirectUris() {
        return Optional.ofNullable(postLogoutRedirectUris);
    }

    /**
     * Exact redirect URIs.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> redirectUris() {
        return Optional.ofNullable(redirectUris);
    }

    /**
     * <code>Machine</code> only: <code>management:read</code> / <code>management:write</code> grant
     * access to the pool's Management API.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> scopes() {
        return Optional.ofNullable(scopes);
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
        UserPoolClientSpec that = (UserPoolClientSpec) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(native_, that.native_)
                && Objects.equals(poolRef, that.poolRef)
                && Objects.equals(postLogoutRedirectUris, that.postLogoutRedirectUris)
                && Objects.equals(redirectUris, that.redirectUris)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                kind,
                native_,
                poolRef,
                postLogoutRedirectUris,
                redirectUris,
                scopes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UserPoolClientSpec{"
                + "kind="
                + kind
                + ", native_="
                + native_
                + ", poolRef="
                + poolRef
                + ", postLogoutRedirectUris="
                + postLogoutRedirectUris
                + ", redirectUris="
                + redirectUris
                + ", scopes="
                + scopes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserPoolClientSpec}. */
    public static final class Builder {
        private UserPoolClientKind kind;
        private JsonField<Boolean> native_ = JsonField.missing();
        private String poolRef;
        private List<String> postLogoutRedirectUris;
        private List<String> redirectUris;
        private List<String> scopes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(UserPoolClientKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * <code>Public</code> only: a native app (RFC 8252 private-use schemes and loopback).
         *
         * @param native_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder native_(Boolean native_) {
            this.native_ = JsonField.ofNullable(native_);
            return this;
        }

        /**
         * Name of a <code>UserPool</code> in the same namespace.
         *
         * @param poolRef the value
         * @return this builder
         */
        public Builder poolRef(String poolRef) {
            this.poolRef = poolRef;
            return this;
        }

        /**
         * The {@code postLogoutRedirectUris} property.
         *
         * @param postLogoutRedirectUris the value
         * @return this builder
         */
        public Builder postLogoutRedirectUris(List<String> postLogoutRedirectUris) {
            this.postLogoutRedirectUris = Utils.mutableList(postLogoutRedirectUris);
            return this;
        }

        /**
         * Adds an item to {@code postLogoutRedirectUris}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPostLogoutRedirectUrisItem(String item) {
            if (this.postLogoutRedirectUris == null) {
                this.postLogoutRedirectUris = new ArrayList<>();
            }
            this.postLogoutRedirectUris.add(item);
            return this;
        }

        /**
         * Exact redirect URIs.
         *
         * @param redirectUris the value
         * @return this builder
         */
        public Builder redirectUris(List<String> redirectUris) {
            this.redirectUris = Utils.mutableList(redirectUris);
            return this;
        }

        /**
         * Adds an item to {@code redirectUris}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRedirectUrisItem(String item) {
            if (this.redirectUris == null) {
                this.redirectUris = new ArrayList<>();
            }
            this.redirectUris.add(item);
            return this;
        }

        /**
         * <code>Machine</code> only: <code>management:read</code> / <code>management:write</code>
         * grant access to the pool's Management API.
         *
         * @param scopes the value
         * @return this builder
         */
        public Builder scopes(List<String> scopes) {
            this.scopes = Utils.mutableList(scopes);
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(String item) {
            if (this.scopes == null) {
                this.scopes = new ArrayList<>();
            }
            this.scopes.add(item);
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
         * The {@code UserPoolClientSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserPoolClientSpec build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(poolRef, "poolRef");
            return new UserPoolClientSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserPoolClientSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserPoolClientSpec fromJson(String json) {
        return Utils.parse(json, UserPoolClientSpec.class);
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

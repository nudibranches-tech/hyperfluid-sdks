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
public final class CreateUserPoolClientRequest {
    @JsonProperty("kind")
    private UserPoolClientKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("native")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> native_ = JsonField.missing();

    @JsonProperty("post_logout_redirect_uris")
    private List<String> postLogoutRedirectUris;

    @JsonProperty("redirect_uris")
    private List<String> redirectUris;

    @JsonProperty("scopes")
    private List<String> scopes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateUserPoolClientRequest() {}

    private CreateUserPoolClientRequest(Builder builder) {
        this.kind = builder.kind;
        this.name = builder.name;
        this.native_ = builder.native_;
        this.postLogoutRedirectUris = Utils.copyList(builder.postLogoutRedirectUris);
        this.redirectUris = Utils.copyList(builder.redirectUris);
        this.scopes = Utils.copyList(builder.scopes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateUserPoolClientRequest}.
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
        builder.name = name;
        builder.native_ = native_;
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code native} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> native_() {
        return native_.asOptional();
    }

    /**
     * The {@code post_logout_redirect_uris} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> postLogoutRedirectUris() {
        return Optional.ofNullable(postLogoutRedirectUris);
    }

    /**
     * The {@code redirect_uris} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> redirectUris() {
        return Optional.ofNullable(redirectUris);
    }

    /**
     * The {@code scopes} property.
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
        CreateUserPoolClientRequest that = (CreateUserPoolClientRequest) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(native_, that.native_)
                && Objects.equals(postLogoutRedirectUris, that.postLogoutRedirectUris)
                && Objects.equals(redirectUris, that.redirectUris)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                kind,
                name,
                native_,
                postLogoutRedirectUris,
                redirectUris,
                scopes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateUserPoolClientRequest{"
                + "kind="
                + kind
                + ", name="
                + name
                + ", native_="
                + native_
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

    /** Builds {@link CreateUserPoolClientRequest}. */
    public static final class Builder {
        private UserPoolClientKind kind;
        private String name;
        private JsonField<Boolean> native_ = JsonField.missing();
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code native} property.
         *
         * @param native_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder native_(Boolean native_) {
            this.native_ = JsonField.ofNullable(native_);
            return this;
        }

        /**
         * The {@code post_logout_redirect_uris} property.
         *
         * @param postLogoutRedirectUris the value
         * @return this builder
         */
        public Builder postLogoutRedirectUris(List<String> postLogoutRedirectUris) {
            this.postLogoutRedirectUris = Utils.mutableList(postLogoutRedirectUris);
            return this;
        }

        /**
         * Adds an item to {@code post_logout_redirect_uris}.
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
         * The {@code redirect_uris} property.
         *
         * @param redirectUris the value
         * @return this builder
         */
        public Builder redirectUris(List<String> redirectUris) {
            this.redirectUris = Utils.mutableList(redirectUris);
            return this;
        }

        /**
         * Adds an item to {@code redirect_uris}.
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
         * The {@code scopes} property.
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
         * The {@code CreateUserPoolClientRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateUserPoolClientRequest build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            return new CreateUserPoolClientRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateUserPoolClientRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateUserPoolClientRequest fromJson(String json) {
        return Utils.parse(json, CreateUserPoolClientRequest.class);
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

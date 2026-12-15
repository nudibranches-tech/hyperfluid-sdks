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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The client's redirect addresses: what can change without a new client ID.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateUserPoolClientRequest {
    @JsonProperty("post_logout_redirect_uris")
    private List<String> postLogoutRedirectUris;

    @JsonProperty("redirect_uris")
    private List<String> redirectUris;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateUserPoolClientRequest() {}

    private UpdateUserPoolClientRequest(Builder builder) {
        this.postLogoutRedirectUris = Utils.copyList(builder.postLogoutRedirectUris);
        this.redirectUris = Utils.copyList(builder.redirectUris);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateUserPoolClientRequest}.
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
        builder.postLogoutRedirectUris = Utils.mutableList(postLogoutRedirectUris);
        builder.redirectUris = Utils.mutableList(redirectUris);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * @return the value, never null
     */
    public List<String> redirectUris() {
        return Utils.required(redirectUris, "redirect_uris");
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
        UpdateUserPoolClientRequest that = (UpdateUserPoolClientRequest) o;
        return Objects.equals(postLogoutRedirectUris, that.postLogoutRedirectUris)
                && Objects.equals(redirectUris, that.redirectUris)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(postLogoutRedirectUris, redirectUris, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateUserPoolClientRequest{"
                + "postLogoutRedirectUris="
                + postLogoutRedirectUris
                + ", redirectUris="
                + redirectUris
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateUserPoolClientRequest}. */
    public static final class Builder {
        private List<String> postLogoutRedirectUris;
        private List<String> redirectUris;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code UpdateUserPoolClientRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateUserPoolClientRequest build() {
            Utils.checkRequired(redirectUris, "redirect_uris");
            return new UpdateUserPoolClientRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateUserPoolClientRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateUserPoolClientRequest fromJson(String json) {
        return Utils.parse(json, UpdateUserPoolClientRequest.class);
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

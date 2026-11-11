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

/**
 * The organization's brokers, and whether it may change them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IdentityProviderList {
    @JsonProperty("providers")
    private List<IdentityProvider> providers;

    @JsonProperty("sign_in_enforced_by_platform")
    private Boolean signInEnforcedByPlatform;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IdentityProviderList() {}

    private IdentityProviderList(Builder builder) {
        this.providers = Utils.copyList(builder.providers);
        this.signInEnforcedByPlatform = builder.signInEnforcedByPlatform;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IdentityProviderList}.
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
        builder.providers = Utils.mutableList(providers);
        builder.signInEnforcedByPlatform = signInEnforcedByPlatform;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code providers} property.
     *
     * @return the value, never null
     */
    public List<IdentityProvider> providers() {
        return Utils.required(providers, "providers");
    }

    /**
     * A platform provider owns this organization's sign-in exclusively: its own brokers cannot be
     * created, edited or enabled until it lets go.
     *
     * @return the value, never null
     */
    public Boolean signInEnforcedByPlatform() {
        return Utils.required(signInEnforcedByPlatform, "sign_in_enforced_by_platform");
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
        IdentityProviderList that = (IdentityProviderList) o;
        return Objects.equals(providers, that.providers)
                && Objects.equals(signInEnforcedByPlatform, that.signInEnforcedByPlatform)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(providers, signInEnforcedByPlatform, additionalProperties);
    }

    @Override
    public String toString() {
        return "IdentityProviderList{"
                + "providers="
                + providers
                + ", signInEnforcedByPlatform="
                + signInEnforcedByPlatform
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IdentityProviderList}. */
    public static final class Builder {
        private List<IdentityProvider> providers;
        private Boolean signInEnforcedByPlatform;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code providers} property.
         *
         * @param providers the value
         * @return this builder
         */
        public Builder providers(List<IdentityProvider> providers) {
            this.providers = Utils.mutableList(providers);
            return this;
        }

        /**
         * Adds an item to {@code providers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProvidersItem(IdentityProvider item) {
            if (this.providers == null) {
                this.providers = new ArrayList<>();
            }
            this.providers.add(item);
            return this;
        }

        /**
         * A platform provider owns this organization's sign-in exclusively: its own brokers cannot
         * be created, edited or enabled until it lets go.
         *
         * @param signInEnforcedByPlatform the value
         * @return this builder
         */
        public Builder signInEnforcedByPlatform(Boolean signInEnforcedByPlatform) {
            this.signInEnforcedByPlatform = signInEnforcedByPlatform;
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
         * The {@code IdentityProviderList}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IdentityProviderList build() {
            Utils.checkRequired(providers, "providers");
            Utils.checkRequired(signInEnforcedByPlatform, "sign_in_enforced_by_platform");
            return new IdentityProviderList(this);
        }
    }

    /**
     * Parse {@code json} as {@code IdentityProviderList}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IdentityProviderList fromJson(String json) {
        return Utils.parse(json, IdentityProviderList.class);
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

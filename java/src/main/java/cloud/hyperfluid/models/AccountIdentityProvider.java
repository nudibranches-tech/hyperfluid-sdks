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
public final class AccountIdentityProvider {
    @JsonProperty("alias")
    private String alias;

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("linked")
    private Boolean linked;

    @JsonProperty("username")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> username = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccountIdentityProvider() {}

    private AccountIdentityProvider(Builder builder) {
        this.alias = builder.alias;
        this.displayName = builder.displayName;
        this.linked = builder.linked;
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccountIdentityProvider}.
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
        builder.alias = alias;
        builder.displayName = displayName;
        builder.linked = linked;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Alias in the organization's realm, the argument of Keycloak's <code>idp_link</code> action.
     *
     * @return the value, never null
     */
    public String alias() {
        return Utils.required(alias, "alias");
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
    }

    /**
     * The {@code linked} property.
     *
     * @return the value, never null
     */
    public Boolean linked() {
        return Utils.required(linked, "linked");
    }

    /**
     * The account's username at that provider, when linked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> username() {
        return username.asOptional();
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
        AccountIdentityProvider that = (AccountIdentityProvider) o;
        return Objects.equals(alias, that.alias)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(linked, that.linked)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alias, displayName, linked, username, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccountIdentityProvider{"
                + "alias="
                + alias
                + ", displayName="
                + displayName
                + ", linked="
                + linked
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccountIdentityProvider}. */
    public static final class Builder {
        private String alias;
        private String displayName;
        private Boolean linked;
        private JsonField<String> username = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Alias in the organization's realm, the argument of Keycloak's <code>idp_link</code>
         * action.
         *
         * @param alias the value
         * @return this builder
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * The {@code linked} property.
         *
         * @param linked the value
         * @return this builder
         */
        public Builder linked(Boolean linked) {
            this.linked = linked;
            return this;
        }

        /**
         * The account's username at that provider, when linked.
         *
         * @param username the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder username(String username) {
            this.username = JsonField.ofNullable(username);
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
         * The {@code AccountIdentityProvider}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccountIdentityProvider build() {
            Utils.checkRequired(alias, "alias");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(linked, "linked");
            return new AccountIdentityProvider(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccountIdentityProvider}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccountIdentityProvider fromJson(String json) {
        return Utils.parse(json, AccountIdentityProvider.class);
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

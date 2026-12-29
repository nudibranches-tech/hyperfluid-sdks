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

    @JsonProperty("enforced_by_platform")
    private Boolean enforcedByPlatform;

    @JsonProperty("linked")
    private Boolean linked;

    @JsonProperty("suspended_by_platform")
    private Boolean suspendedByPlatform;

    @JsonProperty("username")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> username = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccountIdentityProvider() {}

    private AccountIdentityProvider(Builder builder) {
        this.alias = builder.alias;
        this.displayName = builder.displayName;
        this.enforcedByPlatform = builder.enforcedByPlatform;
        this.linked = builder.linked;
        this.suspendedByPlatform = builder.suspendedByPlatform;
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
        builder.enforcedByPlatform = enforcedByPlatform;
        builder.linked = linked;
        builder.suspendedByPlatform = suspendedByPlatform;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Alias of the provider in the organization's realm, the argument of the <code>idp_link</code>
     * account action.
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
     * The organization's sign-in is enforced through this provider by the platform administrator:
     * the link cannot be removed.
     *
     * @return the value, never null
     */
    public Boolean enforcedByPlatform() {
        return Utils.required(enforcedByPlatform, "enforced_by_platform");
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
     * Disabled by the platform while another provider owns the organization's sign-in: it cannot be
     * linked or used meanwhile.
     *
     * @return the value, never null
     */
    public Boolean suspendedByPlatform() {
        return Utils.required(suspendedByPlatform, "suspended_by_platform");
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
                && Objects.equals(enforcedByPlatform, that.enforcedByPlatform)
                && Objects.equals(linked, that.linked)
                && Objects.equals(suspendedByPlatform, that.suspendedByPlatform)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alias,
                displayName,
                enforcedByPlatform,
                linked,
                suspendedByPlatform,
                username,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccountIdentityProvider{"
                + "alias="
                + alias
                + ", displayName="
                + displayName
                + ", enforcedByPlatform="
                + enforcedByPlatform
                + ", linked="
                + linked
                + ", suspendedByPlatform="
                + suspendedByPlatform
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
        private Boolean enforcedByPlatform;
        private Boolean linked;
        private Boolean suspendedByPlatform;
        private JsonField<String> username = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Alias of the provider in the organization's realm, the argument of the <code>idp_link
         * </code> account action.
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
         * The organization's sign-in is enforced through this provider by the platform
         * administrator: the link cannot be removed.
         *
         * @param enforcedByPlatform the value
         * @return this builder
         */
        public Builder enforcedByPlatform(Boolean enforcedByPlatform) {
            this.enforcedByPlatform = enforcedByPlatform;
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
         * Disabled by the platform while another provider owns the organization's sign-in: it
         * cannot be linked or used meanwhile.
         *
         * @param suspendedByPlatform the value
         * @return this builder
         */
        public Builder suspendedByPlatform(Boolean suspendedByPlatform) {
            this.suspendedByPlatform = suspendedByPlatform;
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
            Utils.checkRequired(enforcedByPlatform, "enforced_by_platform");
            Utils.checkRequired(linked, "linked");
            Utils.checkRequired(suspendedByPlatform, "suspended_by_platform");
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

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

/**
 * An identity provider offered on the invitation page, so the invitee can sign in through it
 * instead of setting a password. Only the fields the public invite page needs — never any secret.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvitationIdentityProvider {
    @JsonProperty("alias")
    private String alias;

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("enforced")
    private Boolean enforced;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvitationIdentityProvider() {}

    private InvitationIdentityProvider(Builder builder) {
        this.alias = builder.alias;
        this.displayName = builder.displayName;
        this.enforced = builder.enforced;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvitationIdentityProvider}.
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
        builder.enforced = enforced;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code alias} property.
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
     * The organization signs in only through this provider (a platform provider in exclusive mode):
     * the invite page offers no password form.
     *
     * @return the value, never null
     */
    public Boolean enforced() {
        return Utils.required(enforced, "enforced");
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
        InvitationIdentityProvider that = (InvitationIdentityProvider) o;
        return Objects.equals(alias, that.alias)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(enforced, that.enforced)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alias, displayName, enforced, additionalProperties);
    }

    @Override
    public String toString() {
        return "InvitationIdentityProvider{"
                + "alias="
                + alias
                + ", displayName="
                + displayName
                + ", enforced="
                + enforced
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvitationIdentityProvider}. */
    public static final class Builder {
        private String alias;
        private String displayName;
        private Boolean enforced;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code alias} property.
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
         * The organization signs in only through this provider (a platform provider in exclusive
         * mode): the invite page offers no password form.
         *
         * @param enforced the value
         * @return this builder
         */
        public Builder enforced(Boolean enforced) {
            this.enforced = enforced;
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
         * The {@code InvitationIdentityProvider}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvitationIdentityProvider build() {
            Utils.checkRequired(alias, "alias");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(enforced, "enforced");
            return new InvitationIdentityProvider(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvitationIdentityProvider}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InvitationIdentityProvider fromJson(String json) {
        return Utils.parse(json, InvitationIdentityProvider.class);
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

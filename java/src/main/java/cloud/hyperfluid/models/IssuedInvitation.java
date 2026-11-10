// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Unions;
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
 * A freshly minted invitation. <code>invite_url</code> is set only for <code>link</code> delivery:
 * it carries the raw token and is returned this once, never stored or listed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IssuedInvitation {
    @JsonProperty("invite_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> inviteUrl = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IssuedInvitation() {}

    private IssuedInvitation(Builder builder) {
        this.inviteUrl = builder.inviteUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IssuedInvitation}.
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
        builder.inviteUrl = inviteUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link OrganizationInvitation}, which this schema extends.
     *
     * @return the properties of this part
     */
    public OrganizationInvitation organizationInvitation() {
        return Unions.convert(additionalProperties, OrganizationInvitation.class);
    }

    /**
     * The {@code invite_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> inviteUrl() {
        return inviteUrl.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(organizationInvitation().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        IssuedInvitation that = (IssuedInvitation) o;
        return Objects.equals(inviteUrl, that.inviteUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inviteUrl, additionalProperties);
    }

    @Override
    public String toString() {
        return "IssuedInvitation{"
                + "inviteUrl="
                + inviteUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IssuedInvitation}. */
    public static final class Builder {
        private JsonField<String> inviteUrl = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link OrganizationInvitation}, which this schema extends.
         *
         * @param organizationInvitation the properties
         * @return this builder
         */
        public Builder organizationInvitation(OrganizationInvitation organizationInvitation) {
            additionalProperties.putAll(Utils.properties(organizationInvitation));
            return this;
        }

        /**
         * The {@code invite_url} property.
         *
         * @param inviteUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inviteUrl(String inviteUrl) {
            this.inviteUrl = JsonField.ofNullable(inviteUrl);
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
         * The {@code IssuedInvitation}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IssuedInvitation build() {
            return new IssuedInvitation(this);
        }
    }

    /**
     * Parse {@code json} as {@code IssuedInvitation}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IssuedInvitation fromJson(String json) {
        return Utils.parse(json, IssuedInvitation.class);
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

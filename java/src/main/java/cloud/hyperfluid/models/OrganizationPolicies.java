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
public final class OrganizationPolicies {
    @JsonProperty("mfa_required")
    private Boolean mfaRequired;

    @JsonProperty("sso_required")
    private Boolean ssoRequired;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationPolicies() {}

    private OrganizationPolicies(Builder builder) {
        this.mfaRequired = builder.mfaRequired;
        this.ssoRequired = builder.ssoRequired;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationPolicies}.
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
        builder.mfaRequired = mfaRequired;
        builder.ssoRequired = ssoRequired;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code mfa_required} property.
     *
     * @return the value, never null
     */
    public Boolean mfaRequired() {
        return Utils.required(mfaRequired, "mfa_required");
    }

    /**
     * Members at the organization's verified domains must use its connection.
     *
     * @return the value, never null
     */
    public Boolean ssoRequired() {
        return Utils.required(ssoRequired, "sso_required");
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
        OrganizationPolicies that = (OrganizationPolicies) o;
        return Objects.equals(mfaRequired, that.mfaRequired)
                && Objects.equals(ssoRequired, that.ssoRequired)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mfaRequired, ssoRequired, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationPolicies{"
                + "mfaRequired="
                + mfaRequired
                + ", ssoRequired="
                + ssoRequired
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationPolicies}. */
    public static final class Builder {
        private Boolean mfaRequired;
        private Boolean ssoRequired;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code mfa_required} property.
         *
         * @param mfaRequired the value
         * @return this builder
         */
        public Builder mfaRequired(Boolean mfaRequired) {
            this.mfaRequired = mfaRequired;
            return this;
        }

        /**
         * Members at the organization's verified domains must use its connection.
         *
         * @param ssoRequired the value
         * @return this builder
         */
        public Builder ssoRequired(Boolean ssoRequired) {
            this.ssoRequired = ssoRequired;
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
         * The {@code OrganizationPolicies}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationPolicies build() {
            Utils.checkRequired(mfaRequired, "mfa_required");
            Utils.checkRequired(ssoRequired, "sso_required");
            return new OrganizationPolicies(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationPolicies}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationPolicies fromJson(String json) {
        return Utils.parse(json, OrganizationPolicies.class);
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

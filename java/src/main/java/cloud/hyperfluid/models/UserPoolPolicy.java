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
public final class UserPoolPolicy {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("open_sign_up")
    private Boolean openSignUp;

    @JsonProperty("organization_connections")
    private Boolean organizationConnections;

    @JsonProperty("social_connections")
    private Boolean socialConnections;

    @JsonProperty("without_mfa")
    private Boolean withoutMfa;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserPoolPolicy() {}

    private UserPoolPolicy(Builder builder) {
        this.enabled = builder.enabled;
        this.openSignUp = builder.openSignUp;
        this.organizationConnections = builder.organizationConnections;
        this.socialConnections = builder.socialConnections;
        this.withoutMfa = builder.withoutMfa;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserPoolPolicy}.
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
        builder.enabled = enabled;
        builder.openSignUp = openSignUp;
        builder.organizationConnections = organizationConnections;
        builder.socialConnections = socialConnections;
        builder.withoutMfa = withoutMfa;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>OrgFeature::UserPoolsEnabled</code>, deployment kill switch included.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code open_sign_up} property.
     *
     * @return the value, never null
     */
    public Boolean openSignUp() {
        return Utils.required(openSignUp, "open_sign_up");
    }

    /**
     * The {@code organization_connections} property.
     *
     * @return the value, never null
     */
    public Boolean organizationConnections() {
        return Utils.required(organizationConnections, "organization_connections");
    }

    /**
     * The {@code social_connections} property.
     *
     * @return the value, never null
     */
    public Boolean socialConnections() {
        return Utils.required(socialConnections, "social_connections");
    }

    /**
     * The {@code without_mfa} property.
     *
     * @return the value, never null
     */
    public Boolean withoutMfa() {
        return Utils.required(withoutMfa, "without_mfa");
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
        UserPoolPolicy that = (UserPoolPolicy) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(openSignUp, that.openSignUp)
                && Objects.equals(organizationConnections, that.organizationConnections)
                && Objects.equals(socialConnections, that.socialConnections)
                && Objects.equals(withoutMfa, that.withoutMfa)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                enabled,
                openSignUp,
                organizationConnections,
                socialConnections,
                withoutMfa,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UserPoolPolicy{"
                + "enabled="
                + enabled
                + ", openSignUp="
                + openSignUp
                + ", organizationConnections="
                + organizationConnections
                + ", socialConnections="
                + socialConnections
                + ", withoutMfa="
                + withoutMfa
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserPoolPolicy}. */
    public static final class Builder {
        private Boolean enabled;
        private Boolean openSignUp;
        private Boolean organizationConnections;
        private Boolean socialConnections;
        private Boolean withoutMfa;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>OrgFeature::UserPoolsEnabled</code>, deployment kill switch included.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code open_sign_up} property.
         *
         * @param openSignUp the value
         * @return this builder
         */
        public Builder openSignUp(Boolean openSignUp) {
            this.openSignUp = openSignUp;
            return this;
        }

        /**
         * The {@code organization_connections} property.
         *
         * @param organizationConnections the value
         * @return this builder
         */
        public Builder organizationConnections(Boolean organizationConnections) {
            this.organizationConnections = organizationConnections;
            return this;
        }

        /**
         * The {@code social_connections} property.
         *
         * @param socialConnections the value
         * @return this builder
         */
        public Builder socialConnections(Boolean socialConnections) {
            this.socialConnections = socialConnections;
            return this;
        }

        /**
         * The {@code without_mfa} property.
         *
         * @param withoutMfa the value
         * @return this builder
         */
        public Builder withoutMfa(Boolean withoutMfa) {
            this.withoutMfa = withoutMfa;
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
         * The {@code UserPoolPolicy}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserPoolPolicy build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(openSignUp, "open_sign_up");
            Utils.checkRequired(organizationConnections, "organization_connections");
            Utils.checkRequired(socialConnections, "social_connections");
            Utils.checkRequired(withoutMfa, "without_mfa");
            return new UserPoolPolicy(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserPoolPolicy}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserPoolPolicy fromJson(String json) {
        return Utils.parse(json, UserPoolPolicy.class);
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

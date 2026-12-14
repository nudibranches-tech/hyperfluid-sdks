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
public final class UserPoolSpec {
    @JsonProperty("branding")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BrandingSpec> branding = JsonField.missing();

    @JsonProperty("connections")
    private List<PoolConnectionSpec> connections;

    @JsonProperty("customDomain")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> customDomain = JsonField.missing();

    @JsonProperty("displayName")
    private String displayName;

    @JsonProperty("mfa")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MfaSpec> mfa = JsonField.missing();

    @JsonProperty("organizations")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OrganizationsSpec> organizations = JsonField.missing();

    @JsonProperty("passkeys")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> passkeys = JsonField.missing();

    @JsonProperty("passwordPolicy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PasswordPolicySpec> passwordPolicy = JsonField.missing();

    @JsonProperty("signUp")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SignUpSpec> signUp = JsonField.missing();

    @JsonProperty("tokenLifetimes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TokenLifetimesSpec> tokenLifetimes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserPoolSpec() {}

    private UserPoolSpec(Builder builder) {
        this.branding = builder.branding;
        this.connections = Utils.copyList(builder.connections);
        this.customDomain = builder.customDomain;
        this.displayName = builder.displayName;
        this.mfa = builder.mfa;
        this.organizations = builder.organizations;
        this.passkeys = builder.passkeys;
        this.passwordPolicy = builder.passwordPolicy;
        this.signUp = builder.signUp;
        this.tokenLifetimes = builder.tokenLifetimes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserPoolSpec}.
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
        builder.branding = branding;
        builder.connections = Utils.mutableList(connections);
        builder.customDomain = customDomain;
        builder.displayName = displayName;
        builder.mfa = mfa;
        builder.organizations = organizations;
        builder.passkeys = passkeys;
        builder.passwordPolicy = passwordPolicy;
        builder.signUp = signUp;
        builder.tokenLifetimes = tokenLifetimes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code branding} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BrandingSpec> branding() {
        return branding.asOptional();
    }

    /**
     * Pool-wide sign-in methods besides email and password.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PoolConnectionSpec>> connections() {
        return Optional.ofNullable(connections);
    }

    /**
     * A domain the organization proved with a <code>DomainVerification</code>, serving the pool
     * instead of an allocated platform host. Absent = platform host.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> customDomain() {
        return customDomain.asOptional();
    }

    /**
     * Name shown on the sign-in pages and in emails.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "displayName");
    }

    /**
     * The {@code mfa} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MfaSpec> mfa() {
        return mfa.asOptional();
    }

    /**
     * The {@code organizations} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OrganizationsSpec> organizations() {
        return organizations.asOptional();
    }

    /**
     * Passkey sign-in. Absent = platform default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> passkeys() {
        return passkeys.asOptional();
    }

    /**
     * The {@code passwordPolicy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PasswordPolicySpec> passwordPolicy() {
        return passwordPolicy.asOptional();
    }

    /**
     * The {@code signUp} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SignUpSpec> signUp() {
        return signUp.asOptional();
    }

    /**
     * The {@code tokenLifetimes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TokenLifetimesSpec> tokenLifetimes() {
        return tokenLifetimes.asOptional();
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
        UserPoolSpec that = (UserPoolSpec) o;
        return Objects.equals(branding, that.branding)
                && Objects.equals(connections, that.connections)
                && Objects.equals(customDomain, that.customDomain)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(mfa, that.mfa)
                && Objects.equals(organizations, that.organizations)
                && Objects.equals(passkeys, that.passkeys)
                && Objects.equals(passwordPolicy, that.passwordPolicy)
                && Objects.equals(signUp, that.signUp)
                && Objects.equals(tokenLifetimes, that.tokenLifetimes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                branding,
                connections,
                customDomain,
                displayName,
                mfa,
                organizations,
                passkeys,
                passwordPolicy,
                signUp,
                tokenLifetimes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UserPoolSpec{"
                + "branding="
                + branding
                + ", connections="
                + connections
                + ", customDomain="
                + customDomain
                + ", displayName="
                + displayName
                + ", mfa="
                + mfa
                + ", organizations="
                + organizations
                + ", passkeys="
                + passkeys
                + ", passwordPolicy="
                + passwordPolicy
                + ", signUp="
                + signUp
                + ", tokenLifetimes="
                + tokenLifetimes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserPoolSpec}. */
    public static final class Builder {
        private JsonField<BrandingSpec> branding = JsonField.missing();
        private List<PoolConnectionSpec> connections;
        private JsonField<String> customDomain = JsonField.missing();
        private String displayName;
        private JsonField<MfaSpec> mfa = JsonField.missing();
        private JsonField<OrganizationsSpec> organizations = JsonField.missing();
        private JsonField<Boolean> passkeys = JsonField.missing();
        private JsonField<PasswordPolicySpec> passwordPolicy = JsonField.missing();
        private JsonField<SignUpSpec> signUp = JsonField.missing();
        private JsonField<TokenLifetimesSpec> tokenLifetimes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code branding} property.
         *
         * @param branding the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder branding(BrandingSpec branding) {
            this.branding = JsonField.ofNullable(branding);
            return this;
        }

        /**
         * Pool-wide sign-in methods besides email and password.
         *
         * @param connections the value
         * @return this builder
         */
        public Builder connections(List<PoolConnectionSpec> connections) {
            this.connections = Utils.mutableList(connections);
            return this;
        }

        /**
         * Adds an item to {@code connections}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConnectionsItem(PoolConnectionSpec item) {
            if (this.connections == null) {
                this.connections = new ArrayList<>();
            }
            this.connections.add(item);
            return this;
        }

        /**
         * A domain the organization proved with a <code>DomainVerification</code>, serving the pool
         * instead of an allocated platform host. Absent = platform host.
         *
         * @param customDomain the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customDomain(String customDomain) {
            this.customDomain = JsonField.ofNullable(customDomain);
            return this;
        }

        /**
         * Name shown on the sign-in pages and in emails.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * The {@code mfa} property.
         *
         * @param mfa the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mfa(MfaSpec mfa) {
            this.mfa = JsonField.ofNullable(mfa);
            return this;
        }

        /**
         * The {@code organizations} property.
         *
         * @param organizations the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizations(OrganizationsSpec organizations) {
            this.organizations = JsonField.ofNullable(organizations);
            return this;
        }

        /**
         * Passkey sign-in. Absent = platform default.
         *
         * @param passkeys the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder passkeys(Boolean passkeys) {
            this.passkeys = JsonField.ofNullable(passkeys);
            return this;
        }

        /**
         * The {@code passwordPolicy} property.
         *
         * @param passwordPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder passwordPolicy(PasswordPolicySpec passwordPolicy) {
            this.passwordPolicy = JsonField.ofNullable(passwordPolicy);
            return this;
        }

        /**
         * The {@code signUp} property.
         *
         * @param signUp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder signUp(SignUpSpec signUp) {
            this.signUp = JsonField.ofNullable(signUp);
            return this;
        }

        /**
         * The {@code tokenLifetimes} property.
         *
         * @param tokenLifetimes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokenLifetimes(TokenLifetimesSpec tokenLifetimes) {
            this.tokenLifetimes = JsonField.ofNullable(tokenLifetimes);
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
         * The {@code UserPoolSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserPoolSpec build() {
            Utils.checkRequired(displayName, "displayName");
            return new UserPoolSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserPoolSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserPoolSpec fromJson(String json) {
        return Utils.parse(json, UserPoolSpec.class);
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

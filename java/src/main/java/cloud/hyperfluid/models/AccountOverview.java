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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The caller's own account in the organization's identity realm.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccountOverview {
    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> createdAt = JsonField.missing();

    @JsonProperty("email")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> email = JsonField.missing();

    @JsonProperty("first_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> firstName = JsonField.missing();

    @JsonProperty("identity_providers")
    private List<AccountIdentityProvider> identityProviders;

    @JsonProperty("last_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastName = JsonField.missing();

    @JsonProperty("mfa_required")
    private Boolean mfaRequired;

    @JsonProperty("otp_authenticators")
    private List<AccountCredential> otpAuthenticators;

    @JsonProperty("password")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AccountPassword> password = JsonField.missing();

    @JsonProperty("username")
    private String username;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccountOverview() {}

    private AccountOverview(Builder builder) {
        this.createdAt = builder.createdAt;
        this.email = builder.email;
        this.firstName = builder.firstName;
        this.identityProviders = Utils.copyList(builder.identityProviders);
        this.lastName = builder.lastName;
        this.mfaRequired = builder.mfaRequired;
        this.otpAuthenticators = Utils.copyList(builder.otpAuthenticators);
        this.password = builder.password;
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccountOverview}.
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
        builder.createdAt = createdAt;
        builder.email = email;
        builder.firstName = firstName;
        builder.identityProviders = Utils.mutableList(identityProviders);
        builder.lastName = lastName;
        builder.mfaRequired = mfaRequired;
        builder.otpAuthenticators = Utils.mutableList(otpAuthenticators);
        builder.password = password;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> createdAt() {
        return createdAt.asOptional();
    }

    /**
     * The {@code email} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> email() {
        return email.asOptional();
    }

    /**
     * The {@code first_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> firstName() {
        return firstName.asOptional();
    }

    /**
     * The organization's enabled identity providers, plus any other the account is linked to.
     *
     * @return the value, never null
     */
    public List<AccountIdentityProvider> identityProviders() {
        return Utils.required(identityProviders, "identity_providers");
    }

    /**
     * The {@code last_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastName() {
        return lastName.asOptional();
    }

    /**
     * The organization requires every member to use an authenticator app.
     *
     * @return the value, never null
     */
    public Boolean mfaRequired() {
        return Utils.required(mfaRequired, "mfa_required");
    }

    /**
     * Registered authenticator apps (TOTP).
     *
     * @return the value, never null
     */
    public List<AccountCredential> otpAuthenticators() {
        return Utils.required(otpAuthenticators, "otp_authenticators");
    }

    /**
     * The {@code password} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AccountPassword> password() {
        return password.asOptional();
    }

    /**
     * The {@code username} property.
     *
     * @return the value, never null
     */
    public String username() {
        return Utils.required(username, "username");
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
        AccountOverview that = (AccountOverview) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(email, that.email)
                && Objects.equals(firstName, that.firstName)
                && Objects.equals(identityProviders, that.identityProviders)
                && Objects.equals(lastName, that.lastName)
                && Objects.equals(mfaRequired, that.mfaRequired)
                && Objects.equals(otpAuthenticators, that.otpAuthenticators)
                && Objects.equals(password, that.password)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                email,
                firstName,
                identityProviders,
                lastName,
                mfaRequired,
                otpAuthenticators,
                password,
                username,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccountOverview{"
                + "createdAt="
                + createdAt
                + ", email="
                + email
                + ", firstName="
                + firstName
                + ", identityProviders="
                + identityProviders
                + ", lastName="
                + lastName
                + ", mfaRequired="
                + mfaRequired
                + ", otpAuthenticators="
                + otpAuthenticators
                + ", password="
                + password
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccountOverview}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> createdAt = JsonField.missing();
        private JsonField<String> email = JsonField.missing();
        private JsonField<String> firstName = JsonField.missing();
        private List<AccountIdentityProvider> identityProviders;
        private JsonField<String> lastName = JsonField.missing();
        private Boolean mfaRequired;
        private List<AccountCredential> otpAuthenticators;
        private JsonField<AccountPassword> password = JsonField.missing();
        private String username;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = JsonField.ofNullable(createdAt);
            return this;
        }

        /**
         * The {@code email} property.
         *
         * @param email the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder email(String email) {
            this.email = JsonField.ofNullable(email);
            return this;
        }

        /**
         * The {@code first_name} property.
         *
         * @param firstName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder firstName(String firstName) {
            this.firstName = JsonField.ofNullable(firstName);
            return this;
        }

        /**
         * The organization's enabled identity providers, plus any other the account is linked to.
         *
         * @param identityProviders the value
         * @return this builder
         */
        public Builder identityProviders(List<AccountIdentityProvider> identityProviders) {
            this.identityProviders = Utils.mutableList(identityProviders);
            return this;
        }

        /**
         * Adds an item to {@code identity_providers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIdentityProvidersItem(AccountIdentityProvider item) {
            if (this.identityProviders == null) {
                this.identityProviders = new ArrayList<>();
            }
            this.identityProviders.add(item);
            return this;
        }

        /**
         * The {@code last_name} property.
         *
         * @param lastName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastName(String lastName) {
            this.lastName = JsonField.ofNullable(lastName);
            return this;
        }

        /**
         * The organization requires every member to use an authenticator app.
         *
         * @param mfaRequired the value
         * @return this builder
         */
        public Builder mfaRequired(Boolean mfaRequired) {
            this.mfaRequired = mfaRequired;
            return this;
        }

        /**
         * Registered authenticator apps (TOTP).
         *
         * @param otpAuthenticators the value
         * @return this builder
         */
        public Builder otpAuthenticators(List<AccountCredential> otpAuthenticators) {
            this.otpAuthenticators = Utils.mutableList(otpAuthenticators);
            return this;
        }

        /**
         * Adds an item to {@code otp_authenticators}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOtpAuthenticatorsItem(AccountCredential item) {
            if (this.otpAuthenticators == null) {
                this.otpAuthenticators = new ArrayList<>();
            }
            this.otpAuthenticators.add(item);
            return this;
        }

        /**
         * The {@code password} property.
         *
         * @param password the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder password(AccountPassword password) {
            this.password = JsonField.ofNullable(password);
            return this;
        }

        /**
         * The {@code username} property.
         *
         * @param username the value
         * @return this builder
         */
        public Builder username(String username) {
            this.username = username;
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
         * The {@code AccountOverview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccountOverview build() {
            Utils.checkRequired(identityProviders, "identity_providers");
            Utils.checkRequired(mfaRequired, "mfa_required");
            Utils.checkRequired(otpAuthenticators, "otp_authenticators");
            Utils.checkRequired(username, "username");
            return new AccountOverview(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccountOverview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccountOverview fromJson(String json) {
        return Utils.parse(json, AccountOverview.class);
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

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

/**
 * A user created by invitation: they get an email to verify their address and set a password.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UserInvite {
    @JsonProperty("client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientId = JsonField.missing();

    @JsonProperty("email")
    private String email;

    @JsonProperty("first_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> firstName = JsonField.missing();

    @JsonProperty("last_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastName = JsonField.missing();

    @JsonProperty("redirect_uri")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> redirectUri = JsonField.missing();

    @JsonProperty("send_invitation")
    private Boolean sendInvitation;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserInvite() {}

    private UserInvite(Builder builder) {
        this.clientId = builder.clientId;
        this.email = builder.email;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.redirectUri = builder.redirectUri;
        this.sendInvitation = builder.sendInvitation;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserInvite}.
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
        builder.clientId = clientId;
        builder.email = email;
        builder.firstName = firstName;
        builder.lastName = lastName;
        builder.redirectUri = redirectUri;
        builder.sendInvitation = sendInvitation;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Client of the pool the email's "back to application" link returns to. Goes with <code>
     * redirect_uri</code>: both or neither.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientId() {
        return clientId.asOptional();
    }

    /**
     * The {@code email} property.
     *
     * @return the value, never null
     */
    public String email() {
        return Utils.required(email, "email");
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
     * The {@code last_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastName() {
        return lastName.asOptional();
    }

    /**
     * One of the redirect URIs registered on <code>client_id</code>, matched exactly.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> redirectUri() {
        return redirectUri.asOptional();
    }

    /**
     * Email the invitation now. With <code>false</code> the account is only created and the
     * invitation can be sent later with <code>POST /users/{user_id}/invitation</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> sendInvitation() {
        return Optional.ofNullable(sendInvitation);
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
        UserInvite that = (UserInvite) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(email, that.email)
                && Objects.equals(firstName, that.firstName)
                && Objects.equals(lastName, that.lastName)
                && Objects.equals(redirectUri, that.redirectUri)
                && Objects.equals(sendInvitation, that.sendInvitation)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientId,
                email,
                firstName,
                lastName,
                redirectUri,
                sendInvitation,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UserInvite{"
                + "clientId="
                + clientId
                + ", email="
                + email
                + ", firstName="
                + firstName
                + ", lastName="
                + lastName
                + ", redirectUri="
                + redirectUri
                + ", sendInvitation="
                + sendInvitation
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserInvite}. */
    public static final class Builder {
        private JsonField<String> clientId = JsonField.missing();
        private String email;
        private JsonField<String> firstName = JsonField.missing();
        private JsonField<String> lastName = JsonField.missing();
        private JsonField<String> redirectUri = JsonField.missing();
        private Boolean sendInvitation;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Client of the pool the email's "back to application" link returns to. Goes with <code>
         * redirect_uri</code>: both or neither.
         *
         * @param clientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = JsonField.ofNullable(clientId);
            return this;
        }

        /**
         * The {@code email} property.
         *
         * @param email the value
         * @return this builder
         */
        public Builder email(String email) {
            this.email = email;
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
         * One of the redirect URIs registered on <code>client_id</code>, matched exactly.
         *
         * @param redirectUri the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder redirectUri(String redirectUri) {
            this.redirectUri = JsonField.ofNullable(redirectUri);
            return this;
        }

        /**
         * Email the invitation now. With <code>false</code> the account is only created and the
         * invitation can be sent later with <code>POST /users/{user_id}/invitation</code>.
         *
         * @param sendInvitation the value
         * @return this builder
         */
        public Builder sendInvitation(Boolean sendInvitation) {
            this.sendInvitation = sendInvitation;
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
         * The {@code UserInvite}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserInvite build() {
            Utils.checkRequired(email, "email");
            return new UserInvite(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserInvite}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserInvite fromJson(String json) {
        return Utils.parse(json, UserInvite.class);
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

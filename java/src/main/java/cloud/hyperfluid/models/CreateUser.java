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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateUser {
    @JsonProperty("email")
    private String email;

    @JsonProperty("first_name")
    private String firstName;

    @JsonProperty("last_name")
    private String lastName;

    @JsonProperty("oauth_id")
    private UUID oauthId;

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> organizationId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateUser() {}

    private CreateUser(Builder builder) {
        this.email = builder.email;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.oauthId = builder.oauthId;
        this.organizationId = builder.organizationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateUser}.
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
        builder.email = email;
        builder.firstName = firstName;
        builder.lastName = lastName;
        builder.oauthId = oauthId;
        builder.organizationId = organizationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * @return the value, never null
     */
    public String firstName() {
        return Utils.required(firstName, "first_name");
    }

    /**
     * The {@code last_name} property.
     *
     * @return the value, never null
     */
    public String lastName() {
        return Utils.required(lastName, "last_name");
    }

    /**
     * The {@code oauth_id} property.
     *
     * @return the value, never null
     */
    public UUID oauthId() {
        return Utils.required(oauthId, "oauth_id");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> organizationId() {
        return organizationId.asOptional();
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
        CreateUser that = (CreateUser) o;
        return Objects.equals(email, that.email)
                && Objects.equals(firstName, that.firstName)
                && Objects.equals(lastName, that.lastName)
                && Objects.equals(oauthId, that.oauthId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                email, firstName, lastName, oauthId, organizationId, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateUser{"
                + "email="
                + email
                + ", firstName="
                + firstName
                + ", lastName="
                + lastName
                + ", oauthId="
                + oauthId
                + ", organizationId="
                + organizationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateUser}. */
    public static final class Builder {
        private String email;
        private String firstName;
        private String lastName;
        private UUID oauthId;
        private JsonField<UUID> organizationId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * @param firstName the value
         * @return this builder
         */
        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        /**
         * The {@code last_name} property.
         *
         * @param lastName the value
         * @return this builder
         */
        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        /**
         * The {@code oauth_id} property.
         *
         * @param oauthId the value
         * @return this builder
         */
        public Builder oauthId(UUID oauthId) {
            this.oauthId = oauthId;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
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
         * The {@code CreateUser}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateUser build() {
            Utils.checkRequired(email, "email");
            Utils.checkRequired(firstName, "first_name");
            Utils.checkRequired(lastName, "last_name");
            Utils.checkRequired(oauthId, "oauth_id");
            return new CreateUser(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateUser}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateUser fromJson(String json) {
        return Utils.parse(json, CreateUser.class);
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

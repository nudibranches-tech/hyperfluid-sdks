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
public final class CreateInvitationRequest {
    @JsonProperty("access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InvitationAccessRequest> access = JsonField.missing();

    @JsonProperty("delivery")
    private InvitationDelivery delivery;

    @JsonProperty("email")
    private String email;

    @JsonProperty("role_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> roleId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateInvitationRequest() {}

    private CreateInvitationRequest(Builder builder) {
        this.access = builder.access;
        this.delivery = builder.delivery;
        this.email = builder.email;
        this.roleId = builder.roleId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateInvitationRequest}.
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
        builder.access = access;
        builder.delivery = delivery;
        builder.email = email;
        builder.roleId = roleId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InvitationAccessRequest> access() {
        return access.asOptional();
    }

    /**
     * The {@code delivery} property.
     *
     * @return the value, empty when unset
     */
    public Optional<InvitationDelivery> delivery() {
        return Optional.ofNullable(delivery);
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
     * Deprecated, sent only when <code>access</code> is absent: the one organization-wide role of
     * the previous format, or the default role when empty. With <code>access</code> it is a 422.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> roleId() {
        return roleId.asOptional();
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
        CreateInvitationRequest that = (CreateInvitationRequest) o;
        return Objects.equals(access, that.access)
                && Objects.equals(delivery, that.delivery)
                && Objects.equals(email, that.email)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(access, delivery, email, roleId, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateInvitationRequest{"
                + "access="
                + access
                + ", delivery="
                + delivery
                + ", email="
                + email
                + ", roleId="
                + roleId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateInvitationRequest}. */
    public static final class Builder {
        private JsonField<InvitationAccessRequest> access = JsonField.missing();
        private InvitationDelivery delivery;
        private String email;
        private JsonField<UUID> roleId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder access(InvitationAccessRequest access) {
            this.access = JsonField.ofNullable(access);
            return this;
        }

        /**
         * The {@code delivery} property.
         *
         * @param delivery the value
         * @return this builder
         */
        public Builder delivery(InvitationDelivery delivery) {
            this.delivery = delivery;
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
         * Deprecated, sent only when <code>access</code> is absent: the one organization-wide role
         * of the previous format, or the default role when empty. With <code>access</code> it is a
         * 422.
         *
         * @param roleId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder roleId(UUID roleId) {
            this.roleId = JsonField.ofNullable(roleId);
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
         * The {@code CreateInvitationRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateInvitationRequest build() {
            Utils.checkRequired(email, "email");
            return new CreateInvitationRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateInvitationRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateInvitationRequest fromJson(String json) {
        return Utils.parse(json, CreateInvitationRequest.class);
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

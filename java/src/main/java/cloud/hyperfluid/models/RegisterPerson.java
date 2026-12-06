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

/**
 * A person as the register records them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegisterPerson {
    @JsonProperty("account_deleted")
    private Boolean accountDeleted;

    @JsonProperty("display")
    private String display;

    @JsonProperty("email")
    private String email;

    @JsonProperty("user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> userId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegisterPerson() {}

    private RegisterPerson(Builder builder) {
        this.accountDeleted = builder.accountDeleted;
        this.display = builder.display;
        this.email = builder.email;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegisterPerson}.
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
        builder.accountDeleted = accountDeleted;
        builder.display = display;
        builder.email = email;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The account no longer exists: <code>display</code> and <code>email</code> are the record.
     *
     * @return the value, never null
     */
    public Boolean accountDeleted() {
        return Utils.required(accountDeleted, "account_deleted");
    }

    /**
     * The name, as snapshotted when they acted if the account is gone.
     *
     * @return the value, never null
     */
    public String display() {
        return Utils.required(display, "display");
    }

    /**
     * The address, as snapshotted. Only <code>request:audit</code> holders reach the register, so
     * it is always shown here.
     *
     * @return the value, never null
     */
    public String email() {
        return Utils.required(email, "email");
    }

    /**
     * <code>None</code> once the account was deleted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> userId() {
        return userId.asOptional();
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
        RegisterPerson that = (RegisterPerson) o;
        return Objects.equals(accountDeleted, that.accountDeleted)
                && Objects.equals(display, that.display)
                && Objects.equals(email, that.email)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountDeleted, display, email, userId, additionalProperties);
    }

    @Override
    public String toString() {
        return "RegisterPerson{"
                + "accountDeleted="
                + accountDeleted
                + ", display="
                + display
                + ", email="
                + email
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegisterPerson}. */
    public static final class Builder {
        private Boolean accountDeleted;
        private String display;
        private String email;
        private JsonField<UUID> userId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The account no longer exists: <code>display</code> and <code>email</code> are the record.
         *
         * @param accountDeleted the value
         * @return this builder
         */
        public Builder accountDeleted(Boolean accountDeleted) {
            this.accountDeleted = accountDeleted;
            return this;
        }

        /**
         * The name, as snapshotted when they acted if the account is gone.
         *
         * @param display the value
         * @return this builder
         */
        public Builder display(String display) {
            this.display = display;
            return this;
        }

        /**
         * The address, as snapshotted. Only <code>request:audit</code> holders reach the register,
         * so it is always shown here.
         *
         * @param email the value
         * @return this builder
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * <code>None</code> once the account was deleted.
         *
         * @param userId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userId(UUID userId) {
            this.userId = JsonField.ofNullable(userId);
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
         * The {@code RegisterPerson}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegisterPerson build() {
            Utils.checkRequired(accountDeleted, "account_deleted");
            Utils.checkRequired(display, "display");
            Utils.checkRequired(email, "email");
            return new RegisterPerson(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegisterPerson}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegisterPerson fromJson(String json) {
        return Utils.parse(json, RegisterPerson.class);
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

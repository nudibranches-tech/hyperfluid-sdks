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
public final class PagePoolUserItemsItem {
    @JsonProperty("connections")
    private List<String> connections;

    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> createdAt = JsonField.missing();

    @JsonProperty("email")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> email = JsonField.missing();

    @JsonProperty("email_verified")
    private Boolean emailVerified;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("first_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> firstName = JsonField.missing();

    @JsonProperty("has_password")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> hasPassword = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("last_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PagePoolUserItemsItem() {}

    private PagePoolUserItemsItem(Builder builder) {
        this.connections = Utils.copyList(builder.connections);
        this.createdAt = builder.createdAt;
        this.email = builder.email;
        this.emailVerified = builder.emailVerified;
        this.enabled = builder.enabled;
        this.firstName = builder.firstName;
        this.hasPassword = builder.hasPassword;
        this.id = builder.id;
        this.lastName = builder.lastName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PagePoolUserItemsItem}.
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
        builder.connections = Utils.mutableList(connections);
        builder.createdAt = createdAt;
        builder.email = email;
        builder.emailVerified = emailVerified;
        builder.enabled = enabled;
        builder.firstName = firstName;
        builder.hasPassword = hasPassword;
        builder.id = id;
        builder.lastName = lastName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Names of the connections the user signs in with, besides a password.
     *
     * @return the value, never null
     */
    public List<String> connections() {
        return Utils.required(connections, "connections");
    }

    /**
     * Milliseconds since the epoch.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> createdAt() {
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
     * The {@code email_verified} property.
     *
     * @return the value, never null
     */
    public Boolean emailVerified() {
        return Utils.required(emailVerified, "email_verified");
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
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
     * Whether the user has a password credential. Only set when a single user is read; absent from
     * list results, which would need one extra call per user.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> hasPassword() {
        return hasPassword.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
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
        PagePoolUserItemsItem that = (PagePoolUserItemsItem) o;
        return Objects.equals(connections, that.connections)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(email, that.email)
                && Objects.equals(emailVerified, that.emailVerified)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(firstName, that.firstName)
                && Objects.equals(hasPassword, that.hasPassword)
                && Objects.equals(id, that.id)
                && Objects.equals(lastName, that.lastName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                connections,
                createdAt,
                email,
                emailVerified,
                enabled,
                firstName,
                hasPassword,
                id,
                lastName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PagePoolUserItemsItem{"
                + "connections="
                + connections
                + ", createdAt="
                + createdAt
                + ", email="
                + email
                + ", emailVerified="
                + emailVerified
                + ", enabled="
                + enabled
                + ", firstName="
                + firstName
                + ", hasPassword="
                + hasPassword
                + ", id="
                + id
                + ", lastName="
                + lastName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PagePoolUserItemsItem}. */
    public static final class Builder {
        private List<String> connections;
        private JsonField<Long> createdAt = JsonField.missing();
        private JsonField<String> email = JsonField.missing();
        private Boolean emailVerified;
        private Boolean enabled;
        private JsonField<String> firstName = JsonField.missing();
        private JsonField<Boolean> hasPassword = JsonField.missing();
        private String id;
        private JsonField<String> lastName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Names of the connections the user signs in with, besides a password.
         *
         * @param connections the value
         * @return this builder
         */
        public Builder connections(List<String> connections) {
            this.connections = Utils.mutableList(connections);
            return this;
        }

        /**
         * Adds an item to {@code connections}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConnectionsItem(String item) {
            if (this.connections == null) {
                this.connections = new ArrayList<>();
            }
            this.connections.add(item);
            return this;
        }

        /**
         * Milliseconds since the epoch.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(Long createdAt) {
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
         * The {@code email_verified} property.
         *
         * @param emailVerified the value
         * @return this builder
         */
        public Builder emailVerified(Boolean emailVerified) {
            this.emailVerified = emailVerified;
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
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
         * Whether the user has a password credential. Only set when a single user is read; absent
         * from list results, which would need one extra call per user.
         *
         * @param hasPassword the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hasPassword(Boolean hasPassword) {
            this.hasPassword = JsonField.ofNullable(hasPassword);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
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
         * The {@code PagePoolUserItemsItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PagePoolUserItemsItem build() {
            Utils.checkRequired(connections, "connections");
            Utils.checkRequired(emailVerified, "email_verified");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(id, "id");
            return new PagePoolUserItemsItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code PagePoolUserItemsItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PagePoolUserItemsItem fromJson(String json) {
        return Utils.parse(json, PagePoolUserItemsItem.class);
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

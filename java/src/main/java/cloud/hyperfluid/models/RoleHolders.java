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

/**
 * Who holds a role, by kind.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RoleHolders {
    @JsonProperty("groups")
    private Integer groups;

    @JsonProperty("service_accounts")
    private Integer serviceAccounts;

    @JsonProperty("users")
    private Integer users;

    @JsonProperty("via_requests")
    private Integer viaRequests;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RoleHolders() {}

    private RoleHolders(Builder builder) {
        this.groups = builder.groups;
        this.serviceAccounts = builder.serviceAccounts;
        this.users = builder.users;
        this.viaRequests = builder.viaRequests;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RoleHolders}.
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
        builder.groups = groups;
        builder.serviceAccounts = serviceAccounts;
        builder.users = users;
        builder.viaRequests = viaRequests;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code groups} property.
     *
     * @return the value, never null
     */
    public Integer groups() {
        return Utils.required(groups, "groups");
    }

    /**
     * The {@code service_accounts} property.
     *
     * @return the value, never null
     */
    public Integer serviceAccounts() {
        return Utils.required(serviceAccounts, "service_accounts");
    }

    /**
     * The {@code users} property.
     *
     * @return the value, never null
     */
    public Integer users() {
        return Utils.required(users, "users");
    }

    /**
     * Holders that got the role through an approved access request.
     *
     * @return the value, never null
     */
    public Integer viaRequests() {
        return Utils.required(viaRequests, "via_requests");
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
        RoleHolders that = (RoleHolders) o;
        return Objects.equals(groups, that.groups)
                && Objects.equals(serviceAccounts, that.serviceAccounts)
                && Objects.equals(users, that.users)
                && Objects.equals(viaRequests, that.viaRequests)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groups, serviceAccounts, users, viaRequests, additionalProperties);
    }

    @Override
    public String toString() {
        return "RoleHolders{"
                + "groups="
                + groups
                + ", serviceAccounts="
                + serviceAccounts
                + ", users="
                + users
                + ", viaRequests="
                + viaRequests
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RoleHolders}. */
    public static final class Builder {
        private Integer groups;
        private Integer serviceAccounts;
        private Integer users;
        private Integer viaRequests;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code groups} property.
         *
         * @param groups the value
         * @return this builder
         */
        public Builder groups(Integer groups) {
            this.groups = groups;
            return this;
        }

        /**
         * The {@code service_accounts} property.
         *
         * @param serviceAccounts the value
         * @return this builder
         */
        public Builder serviceAccounts(Integer serviceAccounts) {
            this.serviceAccounts = serviceAccounts;
            return this;
        }

        /**
         * The {@code users} property.
         *
         * @param users the value
         * @return this builder
         */
        public Builder users(Integer users) {
            this.users = users;
            return this;
        }

        /**
         * Holders that got the role through an approved access request.
         *
         * @param viaRequests the value
         * @return this builder
         */
        public Builder viaRequests(Integer viaRequests) {
            this.viaRequests = viaRequests;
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
         * The {@code RoleHolders}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RoleHolders build() {
            Utils.checkRequired(groups, "groups");
            Utils.checkRequired(serviceAccounts, "service_accounts");
            Utils.checkRequired(users, "users");
            Utils.checkRequired(viaRequests, "via_requests");
            return new RoleHolders(this);
        }
    }

    /**
     * Parse {@code json} as {@code RoleHolders}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RoleHolders fromJson(String json) {
        return Utils.parse(json, RoleHolders.class);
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

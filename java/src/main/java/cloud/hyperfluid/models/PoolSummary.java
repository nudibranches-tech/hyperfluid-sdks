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
public final class PoolSummary {
    @JsonProperty("failed_sign_ins_24h")
    private Long failedSignIns24h;

    @JsonProperty("monthly_active_users")
    private Long monthlyActiveUsers;

    @JsonProperty("passkey_sign_ins_24h")
    private Long passkeySignIns24h;

    @JsonProperty("sign_ins_24h")
    private Long signIns24h;

    @JsonProperty("users")
    private Long users;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PoolSummary() {}

    private PoolSummary(Builder builder) {
        this.failedSignIns24h = builder.failedSignIns24h;
        this.monthlyActiveUsers = builder.monthlyActiveUsers;
        this.passkeySignIns24h = builder.passkeySignIns24h;
        this.signIns24h = builder.signIns24h;
        this.users = builder.users;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PoolSummary}.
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
        builder.failedSignIns24h = failedSignIns24h;
        builder.monthlyActiveUsers = monthlyActiveUsers;
        builder.passkeySignIns24h = passkeySignIns24h;
        builder.signIns24h = signIns24h;
        builder.users = users;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code failed_sign_ins_24h} property.
     *
     * @return the value, never null
     */
    public Long failedSignIns24h() {
        return Utils.required(failedSignIns24h, "failed_sign_ins_24h");
    }

    /**
     * The {@code monthly_active_users} property.
     *
     * @return the value, never null
     */
    public Long monthlyActiveUsers() {
        return Utils.required(monthlyActiveUsers, "monthly_active_users");
    }

    /**
     * The {@code passkey_sign_ins_24h} property.
     *
     * @return the value, never null
     */
    public Long passkeySignIns24h() {
        return Utils.required(passkeySignIns24h, "passkey_sign_ins_24h");
    }

    /**
     * The {@code sign_ins_24h} property.
     *
     * @return the value, never null
     */
    public Long signIns24h() {
        return Utils.required(signIns24h, "sign_ins_24h");
    }

    /**
     * The {@code users} property.
     *
     * @return the value, never null
     */
    public Long users() {
        return Utils.required(users, "users");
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
        PoolSummary that = (PoolSummary) o;
        return Objects.equals(failedSignIns24h, that.failedSignIns24h)
                && Objects.equals(monthlyActiveUsers, that.monthlyActiveUsers)
                && Objects.equals(passkeySignIns24h, that.passkeySignIns24h)
                && Objects.equals(signIns24h, that.signIns24h)
                && Objects.equals(users, that.users)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                failedSignIns24h,
                monthlyActiveUsers,
                passkeySignIns24h,
                signIns24h,
                users,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PoolSummary{"
                + "failedSignIns24h="
                + failedSignIns24h
                + ", monthlyActiveUsers="
                + monthlyActiveUsers
                + ", passkeySignIns24h="
                + passkeySignIns24h
                + ", signIns24h="
                + signIns24h
                + ", users="
                + users
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PoolSummary}. */
    public static final class Builder {
        private Long failedSignIns24h;
        private Long monthlyActiveUsers;
        private Long passkeySignIns24h;
        private Long signIns24h;
        private Long users;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code failed_sign_ins_24h} property.
         *
         * @param failedSignIns24h the value
         * @return this builder
         */
        public Builder failedSignIns24h(Long failedSignIns24h) {
            this.failedSignIns24h = failedSignIns24h;
            return this;
        }

        /**
         * The {@code monthly_active_users} property.
         *
         * @param monthlyActiveUsers the value
         * @return this builder
         */
        public Builder monthlyActiveUsers(Long monthlyActiveUsers) {
            this.monthlyActiveUsers = monthlyActiveUsers;
            return this;
        }

        /**
         * The {@code passkey_sign_ins_24h} property.
         *
         * @param passkeySignIns24h the value
         * @return this builder
         */
        public Builder passkeySignIns24h(Long passkeySignIns24h) {
            this.passkeySignIns24h = passkeySignIns24h;
            return this;
        }

        /**
         * The {@code sign_ins_24h} property.
         *
         * @param signIns24h the value
         * @return this builder
         */
        public Builder signIns24h(Long signIns24h) {
            this.signIns24h = signIns24h;
            return this;
        }

        /**
         * The {@code users} property.
         *
         * @param users the value
         * @return this builder
         */
        public Builder users(Long users) {
            this.users = users;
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
         * The {@code PoolSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PoolSummary build() {
            Utils.checkRequired(failedSignIns24h, "failed_sign_ins_24h");
            Utils.checkRequired(monthlyActiveUsers, "monthly_active_users");
            Utils.checkRequired(passkeySignIns24h, "passkey_sign_ins_24h");
            Utils.checkRequired(signIns24h, "sign_ins_24h");
            Utils.checkRequired(users, "users");
            return new PoolSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code PoolSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PoolSummary fromJson(String json) {
        return Utils.parse(json, PoolSummary.class);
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

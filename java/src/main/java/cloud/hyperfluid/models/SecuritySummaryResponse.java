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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SecuritySummaryResponse {
    @JsonProperty("allowed")
    private Long allowed;

    @JsonProperty("denied")
    private Long denied;

    @JsonProperty("top_denied_resources")
    private List<ResourceDenialCount> topDeniedResources;

    @JsonProperty("top_denied_users")
    private List<UserDenialCount> topDeniedUsers;

    @JsonProperty("total_attempts")
    private Long totalAttempts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SecuritySummaryResponse() {}

    private SecuritySummaryResponse(Builder builder) {
        this.allowed = builder.allowed;
        this.denied = builder.denied;
        this.topDeniedResources = Utils.copyList(builder.topDeniedResources);
        this.topDeniedUsers = Utils.copyList(builder.topDeniedUsers);
        this.totalAttempts = builder.totalAttempts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SecuritySummaryResponse}.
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
        builder.allowed = allowed;
        builder.denied = denied;
        builder.topDeniedResources = Utils.mutableList(topDeniedResources);
        builder.topDeniedUsers = Utils.mutableList(topDeniedUsers);
        builder.totalAttempts = totalAttempts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code allowed} property.
     *
     * @return the value, never null
     */
    public Long allowed() {
        return Utils.required(allowed, "allowed");
    }

    /**
     * The {@code denied} property.
     *
     * @return the value, never null
     */
    public Long denied() {
        return Utils.required(denied, "denied");
    }

    /**
     * The {@code top_denied_resources} property.
     *
     * @return the value, never null
     */
    public List<ResourceDenialCount> topDeniedResources() {
        return Utils.required(topDeniedResources, "top_denied_resources");
    }

    /**
     * The {@code top_denied_users} property.
     *
     * @return the value, never null
     */
    public List<UserDenialCount> topDeniedUsers() {
        return Utils.required(topDeniedUsers, "top_denied_users");
    }

    /**
     * The {@code total_attempts} property.
     *
     * @return the value, never null
     */
    public Long totalAttempts() {
        return Utils.required(totalAttempts, "total_attempts");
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
        SecuritySummaryResponse that = (SecuritySummaryResponse) o;
        return Objects.equals(allowed, that.allowed)
                && Objects.equals(denied, that.denied)
                && Objects.equals(topDeniedResources, that.topDeniedResources)
                && Objects.equals(topDeniedUsers, that.topDeniedUsers)
                && Objects.equals(totalAttempts, that.totalAttempts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowed,
                denied,
                topDeniedResources,
                topDeniedUsers,
                totalAttempts,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SecuritySummaryResponse{"
                + "allowed="
                + allowed
                + ", denied="
                + denied
                + ", topDeniedResources="
                + topDeniedResources
                + ", topDeniedUsers="
                + topDeniedUsers
                + ", totalAttempts="
                + totalAttempts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SecuritySummaryResponse}. */
    public static final class Builder {
        private Long allowed;
        private Long denied;
        private List<ResourceDenialCount> topDeniedResources;
        private List<UserDenialCount> topDeniedUsers;
        private Long totalAttempts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code allowed} property.
         *
         * @param allowed the value
         * @return this builder
         */
        public Builder allowed(Long allowed) {
            this.allowed = allowed;
            return this;
        }

        /**
         * The {@code denied} property.
         *
         * @param denied the value
         * @return this builder
         */
        public Builder denied(Long denied) {
            this.denied = denied;
            return this;
        }

        /**
         * The {@code top_denied_resources} property.
         *
         * @param topDeniedResources the value
         * @return this builder
         */
        public Builder topDeniedResources(List<ResourceDenialCount> topDeniedResources) {
            this.topDeniedResources = Utils.mutableList(topDeniedResources);
            return this;
        }

        /**
         * Adds an item to {@code top_denied_resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTopDeniedResourcesItem(ResourceDenialCount item) {
            if (this.topDeniedResources == null) {
                this.topDeniedResources = new ArrayList<>();
            }
            this.topDeniedResources.add(item);
            return this;
        }

        /**
         * The {@code top_denied_users} property.
         *
         * @param topDeniedUsers the value
         * @return this builder
         */
        public Builder topDeniedUsers(List<UserDenialCount> topDeniedUsers) {
            this.topDeniedUsers = Utils.mutableList(topDeniedUsers);
            return this;
        }

        /**
         * Adds an item to {@code top_denied_users}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTopDeniedUsersItem(UserDenialCount item) {
            if (this.topDeniedUsers == null) {
                this.topDeniedUsers = new ArrayList<>();
            }
            this.topDeniedUsers.add(item);
            return this;
        }

        /**
         * The {@code total_attempts} property.
         *
         * @param totalAttempts the value
         * @return this builder
         */
        public Builder totalAttempts(Long totalAttempts) {
            this.totalAttempts = totalAttempts;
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
         * The {@code SecuritySummaryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SecuritySummaryResponse build() {
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(denied, "denied");
            Utils.checkRequired(topDeniedResources, "top_denied_resources");
            Utils.checkRequired(topDeniedUsers, "top_denied_users");
            Utils.checkRequired(totalAttempts, "total_attempts");
            return new SecuritySummaryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SecuritySummaryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SecuritySummaryResponse fromJson(String json) {
        return Utils.parse(json, SecuritySummaryResponse.class);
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

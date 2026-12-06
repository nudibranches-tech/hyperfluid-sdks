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
 * How many lines answer each question, over the lines the environment and principal filters keep,
 * whatever the filter of the page.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InventoryCounts {
    @JsonProperty("changed_without_request")
    private Integer changedWithoutRequest;

    @JsonProperty("direct_outside_groups")
    private Integer directOutsideGroups;

    @JsonProperty("ending_in_7_days")
    private Integer endingIn7Days;

    @JsonProperty("roles_changed_since_request")
    private Integer rolesChangedSinceRequest;

    @JsonProperty("sensitive_holders")
    private Integer sensitiveHolders;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InventoryCounts() {}

    private InventoryCounts(Builder builder) {
        this.changedWithoutRequest = builder.changedWithoutRequest;
        this.directOutsideGroups = builder.directOutsideGroups;
        this.endingIn7Days = builder.endingIn7Days;
        this.rolesChangedSinceRequest = builder.rolesChangedSinceRequest;
        this.sensitiveHolders = builder.sensitiveHolders;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InventoryCounts}.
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
        builder.changedWithoutRequest = changedWithoutRequest;
        builder.directOutsideGroups = directOutsideGroups;
        builder.endingIn7Days = endingIn7Days;
        builder.rolesChangedSinceRequest = rolesChangedSinceRequest;
        builder.sensitiveHolders = sensitiveHolders;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code changed_without_request} property.
     *
     * @return the value, never null
     */
    public Integer changedWithoutRequest() {
        return Utils.required(changedWithoutRequest, "changed_without_request");
    }

    /**
     * The {@code direct_outside_groups} property.
     *
     * @return the value, never null
     */
    public Integer directOutsideGroups() {
        return Utils.required(directOutsideGroups, "direct_outside_groups");
    }

    /**
     * The {@code ending_in_7_days} property.
     *
     * @return the value, never null
     */
    public Integer endingIn7Days() {
        return Utils.required(endingIn7Days, "ending_in_7_days");
    }

    /**
     * The {@code roles_changed_since_request} property.
     *
     * @return the value, never null
     */
    public Integer rolesChangedSinceRequest() {
        return Utils.required(rolesChangedSinceRequest, "roles_changed_since_request");
    }

    /**
     * The {@code sensitive_holders} property.
     *
     * @return the value, never null
     */
    public Integer sensitiveHolders() {
        return Utils.required(sensitiveHolders, "sensitive_holders");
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
        InventoryCounts that = (InventoryCounts) o;
        return Objects.equals(changedWithoutRequest, that.changedWithoutRequest)
                && Objects.equals(directOutsideGroups, that.directOutsideGroups)
                && Objects.equals(endingIn7Days, that.endingIn7Days)
                && Objects.equals(rolesChangedSinceRequest, that.rolesChangedSinceRequest)
                && Objects.equals(sensitiveHolders, that.sensitiveHolders)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                changedWithoutRequest,
                directOutsideGroups,
                endingIn7Days,
                rolesChangedSinceRequest,
                sensitiveHolders,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InventoryCounts{"
                + "changedWithoutRequest="
                + changedWithoutRequest
                + ", directOutsideGroups="
                + directOutsideGroups
                + ", endingIn7Days="
                + endingIn7Days
                + ", rolesChangedSinceRequest="
                + rolesChangedSinceRequest
                + ", sensitiveHolders="
                + sensitiveHolders
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InventoryCounts}. */
    public static final class Builder {
        private Integer changedWithoutRequest;
        private Integer directOutsideGroups;
        private Integer endingIn7Days;
        private Integer rolesChangedSinceRequest;
        private Integer sensitiveHolders;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code changed_without_request} property.
         *
         * @param changedWithoutRequest the value
         * @return this builder
         */
        public Builder changedWithoutRequest(Integer changedWithoutRequest) {
            this.changedWithoutRequest = changedWithoutRequest;
            return this;
        }

        /**
         * The {@code direct_outside_groups} property.
         *
         * @param directOutsideGroups the value
         * @return this builder
         */
        public Builder directOutsideGroups(Integer directOutsideGroups) {
            this.directOutsideGroups = directOutsideGroups;
            return this;
        }

        /**
         * The {@code ending_in_7_days} property.
         *
         * @param endingIn7Days the value
         * @return this builder
         */
        public Builder endingIn7Days(Integer endingIn7Days) {
            this.endingIn7Days = endingIn7Days;
            return this;
        }

        /**
         * The {@code roles_changed_since_request} property.
         *
         * @param rolesChangedSinceRequest the value
         * @return this builder
         */
        public Builder rolesChangedSinceRequest(Integer rolesChangedSinceRequest) {
            this.rolesChangedSinceRequest = rolesChangedSinceRequest;
            return this;
        }

        /**
         * The {@code sensitive_holders} property.
         *
         * @param sensitiveHolders the value
         * @return this builder
         */
        public Builder sensitiveHolders(Integer sensitiveHolders) {
            this.sensitiveHolders = sensitiveHolders;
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
         * The {@code InventoryCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InventoryCounts build() {
            Utils.checkRequired(changedWithoutRequest, "changed_without_request");
            Utils.checkRequired(directOutsideGroups, "direct_outside_groups");
            Utils.checkRequired(endingIn7Days, "ending_in_7_days");
            Utils.checkRequired(rolesChangedSinceRequest, "roles_changed_since_request");
            Utils.checkRequired(sensitiveHolders, "sensitive_holders");
            return new InventoryCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code InventoryCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InventoryCounts fromJson(String json) {
        return Utils.parse(json, InventoryCounts.class);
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

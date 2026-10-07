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
public final class OrganizationQuotaResponse {
    @JsonProperty("capacity")
    private List<CapacityUsageItemResponse> capacity;

    @JsonProperty("profile")
    private QuotaProfileResponse profile;

    @JsonProperty("usage")
    private List<QuotaUsageItemResponse> usage;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationQuotaResponse() {}

    private OrganizationQuotaResponse(Builder builder) {
        this.capacity = Utils.copyList(builder.capacity);
        this.profile = builder.profile;
        this.usage = Utils.copyList(builder.usage);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationQuotaResponse}.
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
        builder.capacity = Utils.mutableList(capacity);
        builder.profile = profile;
        builder.usage = Utils.mutableList(usage);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code capacity} property.
     *
     * @return the value, never null
     */
    public List<CapacityUsageItemResponse> capacity() {
        return Utils.required(capacity, "capacity");
    }

    /**
     * The {@code profile} property.
     *
     * @return the value, never null
     */
    public QuotaProfileResponse profile() {
        return Utils.required(profile, "profile");
    }

    /**
     * The {@code usage} property.
     *
     * @return the value, never null
     */
    public List<QuotaUsageItemResponse> usage() {
        return Utils.required(usage, "usage");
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
        OrganizationQuotaResponse that = (OrganizationQuotaResponse) o;
        return Objects.equals(capacity, that.capacity)
                && Objects.equals(profile, that.profile)
                && Objects.equals(usage, that.usage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capacity, profile, usage, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationQuotaResponse{"
                + "capacity="
                + capacity
                + ", profile="
                + profile
                + ", usage="
                + usage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationQuotaResponse}. */
    public static final class Builder {
        private List<CapacityUsageItemResponse> capacity;
        private QuotaProfileResponse profile;
        private List<QuotaUsageItemResponse> usage;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code capacity} property.
         *
         * @param capacity the value
         * @return this builder
         */
        public Builder capacity(List<CapacityUsageItemResponse> capacity) {
            this.capacity = Utils.mutableList(capacity);
            return this;
        }

        /**
         * Adds an item to {@code capacity}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCapacityItem(CapacityUsageItemResponse item) {
            if (this.capacity == null) {
                this.capacity = new ArrayList<>();
            }
            this.capacity.add(item);
            return this;
        }

        /**
         * The {@code profile} property.
         *
         * @param profile the value
         * @return this builder
         */
        public Builder profile(QuotaProfileResponse profile) {
            this.profile = profile;
            return this;
        }

        /**
         * The {@code usage} property.
         *
         * @param usage the value
         * @return this builder
         */
        public Builder usage(List<QuotaUsageItemResponse> usage) {
            this.usage = Utils.mutableList(usage);
            return this;
        }

        /**
         * Adds an item to {@code usage}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUsageItem(QuotaUsageItemResponse item) {
            if (this.usage == null) {
                this.usage = new ArrayList<>();
            }
            this.usage.add(item);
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
         * The {@code OrganizationQuotaResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationQuotaResponse build() {
            Utils.checkRequired(capacity, "capacity");
            Utils.checkRequired(profile, "profile");
            Utils.checkRequired(usage, "usage");
            return new OrganizationQuotaResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationQuotaResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationQuotaResponse fromJson(String json) {
        return Utils.parse(json, OrganizationQuotaResponse.class);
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

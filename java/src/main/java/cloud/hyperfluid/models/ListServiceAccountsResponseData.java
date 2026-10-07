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
public final class ListServiceAccountsResponseData {
    @JsonProperty("service_accounts")
    private List<ServiceAccount> serviceAccounts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ListServiceAccountsResponseData() {}

    private ListServiceAccountsResponseData(Builder builder) {
        this.serviceAccounts = Utils.copyList(builder.serviceAccounts);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ListServiceAccountsResponseData}.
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
        builder.serviceAccounts = Utils.mutableList(serviceAccounts);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code service_accounts} property.
     *
     * @return the value, never null
     */
    public List<ServiceAccount> serviceAccounts() {
        return Utils.required(serviceAccounts, "service_accounts");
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
        ListServiceAccountsResponseData that = (ListServiceAccountsResponseData) o;
        return Objects.equals(serviceAccounts, that.serviceAccounts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(serviceAccounts, additionalProperties);
    }

    @Override
    public String toString() {
        return "ListServiceAccountsResponseData{"
                + "serviceAccounts="
                + serviceAccounts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ListServiceAccountsResponseData}. */
    public static final class Builder {
        private List<ServiceAccount> serviceAccounts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code service_accounts} property.
         *
         * @param serviceAccounts the value
         * @return this builder
         */
        public Builder serviceAccounts(List<ServiceAccount> serviceAccounts) {
            this.serviceAccounts = Utils.mutableList(serviceAccounts);
            return this;
        }

        /**
         * Adds an item to {@code service_accounts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addServiceAccountsItem(ServiceAccount item) {
            if (this.serviceAccounts == null) {
                this.serviceAccounts = new ArrayList<>();
            }
            this.serviceAccounts.add(item);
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
         * The {@code ListServiceAccountsResponseData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ListServiceAccountsResponseData build() {
            Utils.checkRequired(serviceAccounts, "service_accounts");
            return new ListServiceAccountsResponseData(this);
        }
    }

    /**
     * Parse {@code json} as {@code ListServiceAccountsResponseData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ListServiceAccountsResponseData fromJson(String json) {
        return Utils.parse(json, ListServiceAccountsResponseData.class);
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

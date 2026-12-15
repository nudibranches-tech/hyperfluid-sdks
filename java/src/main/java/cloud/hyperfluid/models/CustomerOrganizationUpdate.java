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
public final class CustomerOrganizationUpdate {
    @JsonProperty("domains")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> domains = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("policies")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OrganizationPolicies> policies = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerOrganizationUpdate() {}

    private CustomerOrganizationUpdate(Builder builder) {
        this.domains = builder.domains.map(Utils::copyList);
        this.name = builder.name;
        this.policies = builder.policies;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerOrganizationUpdate}.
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
        builder.domains = domains.map(Utils::mutableList);
        builder.name = name;
        builder.policies = policies;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code domains} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> domains() {
        return domains.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The {@code policies} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OrganizationPolicies> policies() {
        return policies.asOptional();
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
        CustomerOrganizationUpdate that = (CustomerOrganizationUpdate) o;
        return Objects.equals(domains, that.domains)
                && Objects.equals(name, that.name)
                && Objects.equals(policies, that.policies)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(domains, name, policies, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerOrganizationUpdate{"
                + "domains="
                + domains
                + ", name="
                + name
                + ", policies="
                + policies
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerOrganizationUpdate}. */
    public static final class Builder {
        private JsonField<List<String>> domains = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<OrganizationPolicies> policies = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code domains} property.
         *
         * @param domains the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder domains(List<String> domains) {
            this.domains = JsonField.ofNullable(Utils.mutableList(domains));
            return this;
        }

        /**
         * Adds an item to {@code domains}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDomainsItem(String item) {
            List<String> items = this.domains.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.domains = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The {@code policies} property.
         *
         * @param policies the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder policies(OrganizationPolicies policies) {
            this.policies = JsonField.ofNullable(policies);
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
         * The {@code CustomerOrganizationUpdate}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerOrganizationUpdate build() {
            return new CustomerOrganizationUpdate(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerOrganizationUpdate}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomerOrganizationUpdate fromJson(String json) {
        return Utils.parse(json, CustomerOrganizationUpdate.class);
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

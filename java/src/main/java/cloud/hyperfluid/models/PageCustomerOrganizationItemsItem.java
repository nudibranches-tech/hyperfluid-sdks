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
public final class PageCustomerOrganizationItemsItem {
    @JsonProperty("connection")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OrganizationConnection> connection = JsonField.missing();

    @JsonProperty("domains")
    private List<OrganizationDomain> domains;

    @JsonProperty("id")
    private String id;

    @JsonProperty("members")
    private Long members;

    @JsonProperty("name")
    private String name;

    @JsonProperty("policies")
    private OrganizationPolicies policies;

    @JsonProperty("slug")
    private String slug;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PageCustomerOrganizationItemsItem() {}

    private PageCustomerOrganizationItemsItem(Builder builder) {
        this.connection = builder.connection;
        this.domains = Utils.copyList(builder.domains);
        this.id = builder.id;
        this.members = builder.members;
        this.name = builder.name;
        this.policies = builder.policies;
        this.slug = builder.slug;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PageCustomerOrganizationItemsItem}.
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
        builder.connection = connection;
        builder.domains = Utils.mutableList(domains);
        builder.id = id;
        builder.members = members;
        builder.name = name;
        builder.policies = policies;
        builder.slug = slug;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code connection} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OrganizationConnection> connection() {
        return connection.asOptional();
    }

    /**
     * The {@code domains} property.
     *
     * @return the value, never null
     */
    public List<OrganizationDomain> domains() {
        return Utils.required(domains, "domains");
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
     * The {@code members} property.
     *
     * @return the value, never null
     */
    public Long members() {
        return Utils.required(members, "members");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code policies} property.
     *
     * @return the value, never null
     */
    public OrganizationPolicies policies() {
        return Utils.required(policies, "policies");
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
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
        PageCustomerOrganizationItemsItem that = (PageCustomerOrganizationItemsItem) o;
        return Objects.equals(connection, that.connection)
                && Objects.equals(domains, that.domains)
                && Objects.equals(id, that.id)
                && Objects.equals(members, that.members)
                && Objects.equals(name, that.name)
                && Objects.equals(policies, that.policies)
                && Objects.equals(slug, that.slug)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                connection, domains, id, members, name, policies, slug, additionalProperties);
    }

    @Override
    public String toString() {
        return "PageCustomerOrganizationItemsItem{"
                + "connection="
                + connection
                + ", domains="
                + domains
                + ", id="
                + id
                + ", members="
                + members
                + ", name="
                + name
                + ", policies="
                + policies
                + ", slug="
                + slug
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PageCustomerOrganizationItemsItem}. */
    public static final class Builder {
        private JsonField<OrganizationConnection> connection = JsonField.missing();
        private List<OrganizationDomain> domains;
        private String id;
        private Long members;
        private String name;
        private OrganizationPolicies policies;
        private String slug;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code connection} property.
         *
         * @param connection the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder connection(OrganizationConnection connection) {
            this.connection = JsonField.ofNullable(connection);
            return this;
        }

        /**
         * The {@code domains} property.
         *
         * @param domains the value
         * @return this builder
         */
        public Builder domains(List<OrganizationDomain> domains) {
            this.domains = Utils.mutableList(domains);
            return this;
        }

        /**
         * Adds an item to {@code domains}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDomainsItem(OrganizationDomain item) {
            if (this.domains == null) {
                this.domains = new ArrayList<>();
            }
            this.domains.add(item);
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
         * The {@code members} property.
         *
         * @param members the value
         * @return this builder
         */
        public Builder members(Long members) {
            this.members = members;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code policies} property.
         *
         * @param policies the value
         * @return this builder
         */
        public Builder policies(OrganizationPolicies policies) {
            this.policies = policies;
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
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
         * The {@code PageCustomerOrganizationItemsItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PageCustomerOrganizationItemsItem build() {
            Utils.checkRequired(domains, "domains");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(members, "members");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(policies, "policies");
            Utils.checkRequired(slug, "slug");
            return new PageCustomerOrganizationItemsItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code PageCustomerOrganizationItemsItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PageCustomerOrganizationItemsItem fromJson(String json) {
        return Utils.parse(json, PageCustomerOrganizationItemsItem.class);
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

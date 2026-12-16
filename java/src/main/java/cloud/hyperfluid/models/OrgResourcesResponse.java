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
public final class OrgResourcesResponse {
    @JsonProperty("items")
    private List<ResourceItem> items;

    @JsonProperty("kinds")
    private List<InventoryKind> kinds;

    @JsonProperty("page")
    private Long page;

    @JsonProperty("per_page")
    private Long perPage;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgResourcesResponse() {}

    private OrgResourcesResponse(Builder builder) {
        this.items = Utils.copyList(builder.items);
        this.kinds = Utils.copyList(builder.kinds);
        this.page = builder.page;
        this.perPage = builder.perPage;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgResourcesResponse}.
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
        builder.items = Utils.mutableList(items);
        builder.kinds = Utils.mutableList(kinds);
        builder.page = page;
        builder.perPage = perPage;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code items} property.
     *
     * @return the value, never null
     */
    public List<ResourceItem> items() {
        return Utils.required(items, "items");
    }

    /**
     * The kinds the caller may see some of, whatever the filters: the products the organization has
     * and the caller's list pages would show.
     *
     * @return the value, never null
     */
    public List<InventoryKind> kinds() {
        return Utils.required(kinds, "kinds");
    }

    /**
     * The {@code page} property.
     *
     * @return the value, never null
     */
    public Long page() {
        return Utils.required(page, "page");
    }

    /**
     * The {@code per_page} property.
     *
     * @return the value, never null
     */
    public Long perPage() {
        return Utils.required(perPage, "per_page");
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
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
        OrgResourcesResponse that = (OrgResourcesResponse) o;
        return Objects.equals(items, that.items)
                && Objects.equals(kinds, that.kinds)
                && Objects.equals(page, that.page)
                && Objects.equals(perPage, that.perPage)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, kinds, page, perPage, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgResourcesResponse{"
                + "items="
                + items
                + ", kinds="
                + kinds
                + ", page="
                + page
                + ", perPage="
                + perPage
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgResourcesResponse}. */
    public static final class Builder {
        private List<ResourceItem> items;
        private List<InventoryKind> kinds;
        private Long page;
        private Long perPage;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code items} property.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<ResourceItem> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(ResourceItem item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The kinds the caller may see some of, whatever the filters: the products the organization
         * has and the caller's list pages would show.
         *
         * @param kinds the value
         * @return this builder
         */
        public Builder kinds(List<InventoryKind> kinds) {
            this.kinds = Utils.mutableList(kinds);
            return this;
        }

        /**
         * Adds an item to {@code kinds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKindsItem(InventoryKind item) {
            if (this.kinds == null) {
                this.kinds = new ArrayList<>();
            }
            this.kinds.add(item);
            return this;
        }

        /**
         * The {@code page} property.
         *
         * @param page the value
         * @return this builder
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * The {@code per_page} property.
         *
         * @param perPage the value
         * @return this builder
         */
        public Builder perPage(Long perPage) {
            this.perPage = perPage;
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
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
         * The {@code OrgResourcesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgResourcesResponse build() {
            Utils.checkRequired(items, "items");
            Utils.checkRequired(kinds, "kinds");
            Utils.checkRequired(page, "page");
            Utils.checkRequired(perPage, "per_page");
            Utils.checkRequired(total, "total");
            return new OrgResourcesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgResourcesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgResourcesResponse fromJson(String json) {
        return Utils.parse(json, OrgResourcesResponse.class);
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

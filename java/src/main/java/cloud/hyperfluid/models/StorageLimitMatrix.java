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
import java.util.UUID;

/**
 * The matrix of one organization.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StorageLimitMatrix {
    @JsonProperty("backends")
    private List<String> backends;

    @JsonProperty("cells")
    private List<StorageLimitCell> cells;

    @JsonProperty("harbors")
    private List<HarborBudgetView> harbors;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("products")
    private List<VolumeProduct> products;

    @JsonProperty("unplaced_gib")
    private Long unplacedGib;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StorageLimitMatrix() {}

    private StorageLimitMatrix(Builder builder) {
        this.backends = Utils.copyList(builder.backends);
        this.cells = Utils.copyList(builder.cells);
        this.harbors = Utils.copyList(builder.harbors);
        this.organizationId = builder.organizationId;
        this.products = Utils.copyList(builder.products);
        this.unplacedGib = builder.unplacedGib;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StorageLimitMatrix}.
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
        builder.backends = Utils.mutableList(backends);
        builder.cells = Utils.mutableList(cells);
        builder.harbors = Utils.mutableList(harbors);
        builder.organizationId = organizationId;
        builder.products = Utils.mutableList(products);
        builder.unplacedGib = unplacedGib;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Every backend a row is shown for, in order: the cluster's backends, then any other backend a
     * limit or a volume names.
     *
     * @return the value, never null
     */
    public List<String> backends() {
        return Utils.required(backends, "backends");
    }

    /**
     * The {@code cells} property.
     *
     * @return the value, never null
     */
    public List<StorageLimitCell> cells() {
        return Utils.required(cells, "cells");
    }

    /**
     * One entry per budgeted harbor.
     *
     * @return the value, never null
     */
    public List<HarborBudgetView> harbors() {
        return Utils.required(harbors, "harbors");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The products counted in storage limits.
     *
     * @return the value, never null
     */
    public List<VolumeProduct> products() {
        return Utils.required(products, "products");
    }

    /**
     * GiB of volumes whose backend is not resolved yet (a legacy class, or a row the operator has
     * not registered). They count in every level that names no backend.
     *
     * @return the value, never null
     */
    public Long unplacedGib() {
        return Utils.required(unplacedGib, "unplaced_gib");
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
        StorageLimitMatrix that = (StorageLimitMatrix) o;
        return Objects.equals(backends, that.backends)
                && Objects.equals(cells, that.cells)
                && Objects.equals(harbors, that.harbors)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(products, that.products)
                && Objects.equals(unplacedGib, that.unplacedGib)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backends,
                cells,
                harbors,
                organizationId,
                products,
                unplacedGib,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StorageLimitMatrix{"
                + "backends="
                + backends
                + ", cells="
                + cells
                + ", harbors="
                + harbors
                + ", organizationId="
                + organizationId
                + ", products="
                + products
                + ", unplacedGib="
                + unplacedGib
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StorageLimitMatrix}. */
    public static final class Builder {
        private List<String> backends;
        private List<StorageLimitCell> cells;
        private List<HarborBudgetView> harbors;
        private UUID organizationId;
        private List<VolumeProduct> products;
        private Long unplacedGib;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Every backend a row is shown for, in order: the cluster's backends, then any other
         * backend a limit or a volume names.
         *
         * @param backends the value
         * @return this builder
         */
        public Builder backends(List<String> backends) {
            this.backends = Utils.mutableList(backends);
            return this;
        }

        /**
         * Adds an item to {@code backends}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBackendsItem(String item) {
            if (this.backends == null) {
                this.backends = new ArrayList<>();
            }
            this.backends.add(item);
            return this;
        }

        /**
         * The {@code cells} property.
         *
         * @param cells the value
         * @return this builder
         */
        public Builder cells(List<StorageLimitCell> cells) {
            this.cells = Utils.mutableList(cells);
            return this;
        }

        /**
         * Adds an item to {@code cells}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCellsItem(StorageLimitCell item) {
            if (this.cells == null) {
                this.cells = new ArrayList<>();
            }
            this.cells.add(item);
            return this;
        }

        /**
         * One entry per budgeted harbor.
         *
         * @param harbors the value
         * @return this builder
         */
        public Builder harbors(List<HarborBudgetView> harbors) {
            this.harbors = Utils.mutableList(harbors);
            return this;
        }

        /**
         * Adds an item to {@code harbors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHarborsItem(HarborBudgetView item) {
            if (this.harbors == null) {
                this.harbors = new ArrayList<>();
            }
            this.harbors.add(item);
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The products counted in storage limits.
         *
         * @param products the value
         * @return this builder
         */
        public Builder products(List<VolumeProduct> products) {
            this.products = Utils.mutableList(products);
            return this;
        }

        /**
         * Adds an item to {@code products}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProductsItem(VolumeProduct item) {
            if (this.products == null) {
                this.products = new ArrayList<>();
            }
            this.products.add(item);
            return this;
        }

        /**
         * GiB of volumes whose backend is not resolved yet (a legacy class, or a row the operator
         * has not registered). They count in every level that names no backend.
         *
         * @param unplacedGib the value
         * @return this builder
         */
        public Builder unplacedGib(Long unplacedGib) {
            this.unplacedGib = unplacedGib;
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
         * The {@code StorageLimitMatrix}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StorageLimitMatrix build() {
            Utils.checkRequired(backends, "backends");
            Utils.checkRequired(cells, "cells");
            Utils.checkRequired(harbors, "harbors");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(products, "products");
            Utils.checkRequired(unplacedGib, "unplaced_gib");
            return new StorageLimitMatrix(this);
        }
    }

    /**
     * Parse {@code json} as {@code StorageLimitMatrix}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StorageLimitMatrix fromJson(String json) {
        return Utils.parse(json, StorageLimitMatrix.class);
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

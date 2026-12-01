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

/**
 * The placements an organization may choose, for one harbor and product.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlacementGroupListing {
    @JsonProperty("choice_allowed")
    private Boolean choiceAllowed;

    @JsonProperty("default")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlacementGroupDefault> default_ = JsonField.missing();

    @JsonProperty("items")
    private List<PlacementGroupOption> items;

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlacementProduct> product = JsonField.missing();

    @JsonProperty("spread")
    private SpreadLevel spread;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlacementGroupListing() {}

    private PlacementGroupListing(Builder builder) {
        this.choiceAllowed = builder.choiceAllowed;
        this.default_ = builder.default_;
        this.items = Utils.copyList(builder.items);
        this.product = builder.product;
        this.spread = builder.spread;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlacementGroupListing}.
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
        builder.choiceAllowed = choiceAllowed;
        builder.default_ = default_;
        builder.items = Utils.mutableList(items);
        builder.product = product;
        builder.spread = spread;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The asked product takes a tenant choice (D8: virtual machines do, dev workstations take their
     * defaults only). <code>false</code> without a product. The console shows its picker only when
     * this is <code>true</code> and there is more than one option (D5).
     *
     * @return the value, never null
     */
    public Boolean choiceAllowed() {
        return Utils.required(choiceAllowed, "choice_allowed");
    }

    /**
     * The {@code default} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlacementGroupDefault> default_() {
        return default_.asOptional();
    }

    /**
     * The shared pool first, then the groups by id.
     *
     * @return the value, never null
     */
    public List<PlacementGroupOption> items() {
        return Utils.required(items, "items");
    }

    /**
     * The {@code product} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlacementProduct> product() {
        return product.asOptional();
    }

    /**
     * The {@code spread} property.
     *
     * @return the value, never null
     */
    public SpreadLevel spread() {
        return Utils.required(spread, "spread");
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
        PlacementGroupListing that = (PlacementGroupListing) o;
        return Objects.equals(choiceAllowed, that.choiceAllowed)
                && Objects.equals(default_, that.default_)
                && Objects.equals(items, that.items)
                && Objects.equals(product, that.product)
                && Objects.equals(spread, that.spread)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(choiceAllowed, default_, items, product, spread, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlacementGroupListing{"
                + "choiceAllowed="
                + choiceAllowed
                + ", default_="
                + default_
                + ", items="
                + items
                + ", product="
                + product
                + ", spread="
                + spread
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlacementGroupListing}. */
    public static final class Builder {
        private Boolean choiceAllowed;
        private JsonField<PlacementGroupDefault> default_ = JsonField.missing();
        private List<PlacementGroupOption> items;
        private JsonField<PlacementProduct> product = JsonField.missing();
        private SpreadLevel spread;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The asked product takes a tenant choice (D8: virtual machines do, dev workstations take
         * their defaults only). <code>false</code> without a product. The console shows its picker
         * only when this is <code>true</code> and there is more than one option (D5).
         *
         * @param choiceAllowed the value
         * @return this builder
         */
        public Builder choiceAllowed(Boolean choiceAllowed) {
            this.choiceAllowed = choiceAllowed;
            return this;
        }

        /**
         * The {@code default} property.
         *
         * @param default_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder default_(PlacementGroupDefault default_) {
            this.default_ = JsonField.ofNullable(default_);
            return this;
        }

        /**
         * The shared pool first, then the groups by id.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<PlacementGroupOption> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(PlacementGroupOption item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The {@code product} property.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(PlacementProduct product) {
            this.product = JsonField.ofNullable(product);
            return this;
        }

        /**
         * The {@code spread} property.
         *
         * @param spread the value
         * @return this builder
         */
        public Builder spread(SpreadLevel spread) {
            this.spread = spread;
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
         * The {@code PlacementGroupListing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlacementGroupListing build() {
            Utils.checkRequired(choiceAllowed, "choice_allowed");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(spread, "spread");
            return new PlacementGroupListing(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlacementGroupListing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlacementGroupListing fromJson(String json) {
        return Utils.parse(json, PlacementGroupListing.class);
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

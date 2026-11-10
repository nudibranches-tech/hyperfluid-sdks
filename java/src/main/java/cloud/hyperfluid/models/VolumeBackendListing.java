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
 * What <code>GET …/volume-backends</code> answers.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeBackendListing {
    @JsonProperty("catalogue")
    private CatalogueMode catalogue;

    @JsonProperty("default")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackendDefault> default_ = JsonField.missing();

    @JsonProperty("items")
    private List<VolumeBackendView> items;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeBackendListing() {}

    private VolumeBackendListing(Builder builder) {
        this.catalogue = builder.catalogue;
        this.default_ = builder.default_;
        this.items = Utils.copyList(builder.items);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeBackendListing}.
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
        builder.catalogue = catalogue;
        builder.default_ = default_;
        builder.items = Utils.mutableList(items);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalogue} property.
     *
     * @return the value, never null
     */
    public CatalogueMode catalogue() {
        return Utils.required(catalogue, "catalogue");
    }

    /**
     * The {@code default} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackendDefault> default_() {
        return default_.asOptional();
    }

    /**
     * The backends granted to the organization (in the harbor, when one is named) that fit the
     * product (any product when none is named), by id.
     *
     * @return the value, never null
     */
    public List<VolumeBackendView> items() {
        return Utils.required(items, "items");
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
        VolumeBackendListing that = (VolumeBackendListing) o;
        return Objects.equals(catalogue, that.catalogue)
                && Objects.equals(default_, that.default_)
                && Objects.equals(items, that.items)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalogue, default_, items, additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeBackendListing{"
                + "catalogue="
                + catalogue
                + ", default_="
                + default_
                + ", items="
                + items
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeBackendListing}. */
    public static final class Builder {
        private CatalogueMode catalogue;
        private JsonField<VolumeBackendDefault> default_ = JsonField.missing();
        private List<VolumeBackendView> items;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalogue} property.
         *
         * @param catalogue the value
         * @return this builder
         */
        public Builder catalogue(CatalogueMode catalogue) {
            this.catalogue = catalogue;
            return this;
        }

        /**
         * The {@code default} property.
         *
         * @param default_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder default_(VolumeBackendDefault default_) {
            this.default_ = JsonField.ofNullable(default_);
            return this;
        }

        /**
         * The backends granted to the organization (in the harbor, when one is named) that fit the
         * product (any product when none is named), by id.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<VolumeBackendView> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(VolumeBackendView item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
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
         * The {@code VolumeBackendListing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeBackendListing build() {
            Utils.checkRequired(catalogue, "catalogue");
            Utils.checkRequired(items, "items");
            return new VolumeBackendListing(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeBackendListing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeBackendListing fromJson(String json) {
        return Utils.parse(json, VolumeBackendListing.class);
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

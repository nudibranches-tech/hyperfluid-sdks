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

/**
 * What a product's Spec may declare as resources, as the organization offers it now.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceKindsView {
    @JsonProperty("kinds")
    private List<ResourceKindView> kinds;

    @JsonProperty("models")
    private List<OfferedModelView> models;

    @JsonProperty("name_prefix")
    private String namePrefix;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceKindsView() {}

    private ResourceKindsView(Builder builder) {
        this.kinds = Utils.copyList(builder.kinds);
        this.models = Utils.copyList(builder.models);
        this.namePrefix = builder.namePrefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceKindsView}.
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
        builder.kinds = Utils.mutableList(kinds);
        builder.models = Utils.mutableList(models);
        builder.namePrefix = namePrefix;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kinds} property.
     *
     * @return the value, never null
     */
    public List<ResourceKindView> kinds() {
        return Utils.required(kinds, "kinds");
    }

    /**
     * The models a <code>model</code> resource may name.
     *
     * @return the value, never null
     */
    public List<OfferedModelView> models() {
        return Utils.required(models, "models");
    }

    /**
     * What every resource name of the product starts with (<code>ygg-&lt;product&gt;-</code>).
     *
     * @return the value, never null
     */
    public String namePrefix() {
        return Utils.required(namePrefix, "name_prefix");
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
        ResourceKindsView that = (ResourceKindsView) o;
        return Objects.equals(kinds, that.kinds)
                && Objects.equals(models, that.models)
                && Objects.equals(namePrefix, that.namePrefix)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kinds, models, namePrefix, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceKindsView{"
                + "kinds="
                + kinds
                + ", models="
                + models
                + ", namePrefix="
                + namePrefix
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceKindsView}. */
    public static final class Builder {
        private List<ResourceKindView> kinds;
        private List<OfferedModelView> models;
        private String namePrefix;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kinds} property.
         *
         * @param kinds the value
         * @return this builder
         */
        public Builder kinds(List<ResourceKindView> kinds) {
            this.kinds = Utils.mutableList(kinds);
            return this;
        }

        /**
         * Adds an item to {@code kinds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKindsItem(ResourceKindView item) {
            if (this.kinds == null) {
                this.kinds = new ArrayList<>();
            }
            this.kinds.add(item);
            return this;
        }

        /**
         * The models a <code>model</code> resource may name.
         *
         * @param models the value
         * @return this builder
         */
        public Builder models(List<OfferedModelView> models) {
            this.models = Utils.mutableList(models);
            return this;
        }

        /**
         * Adds an item to {@code models}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addModelsItem(OfferedModelView item) {
            if (this.models == null) {
                this.models = new ArrayList<>();
            }
            this.models.add(item);
            return this;
        }

        /**
         * What every resource name of the product starts with (<code>ygg-&lt;product&gt;-</code>).
         *
         * @param namePrefix the value
         * @return this builder
         */
        public Builder namePrefix(String namePrefix) {
            this.namePrefix = namePrefix;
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
         * The {@code ResourceKindsView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceKindsView build() {
            Utils.checkRequired(kinds, "kinds");
            Utils.checkRequired(models, "models");
            Utils.checkRequired(namePrefix, "name_prefix");
            return new ResourceKindsView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceKindsView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceKindsView fromJson(String json) {
        return Utils.parse(json, ResourceKindsView.class);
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

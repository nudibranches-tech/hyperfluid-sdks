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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Body of <code>PUT .../placement-groups/defaults</code>: one product at one level.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetPlacementDefaultRequest {
    @JsonProperty("group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> group = JsonField.missing();

    @JsonProperty("harbor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harbor = JsonField.missing();

    @JsonProperty("product")
    private PlacementProduct product;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetPlacementDefaultRequest() {}

    private SetPlacementDefaultRequest(Builder builder) {
        this.group = builder.group;
        this.harbor = builder.harbor;
        this.product = builder.product;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetPlacementDefaultRequest}.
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
        builder.group = group;
        builder.harbor = harbor;
        builder.product = product;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The group, or <code>shared-pool</code>. Null clears the default: the next level
     * (organization, then platform) applies.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> group() {
        return group.asOptional();
    }

    /**
     * Harbor id: a harbor-level default. Absent: organization level.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harbor() {
        return harbor.asOptional();
    }

    /**
     * The {@code product} property.
     *
     * @return the value, never null
     */
    public PlacementProduct product() {
        return Utils.required(product, "product");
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
        SetPlacementDefaultRequest that = (SetPlacementDefaultRequest) o;
        return Objects.equals(group, that.group)
                && Objects.equals(harbor, that.harbor)
                && Objects.equals(product, that.product)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(group, harbor, product, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetPlacementDefaultRequest{"
                + "group="
                + group
                + ", harbor="
                + harbor
                + ", product="
                + product
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetPlacementDefaultRequest}. */
    public static final class Builder {
        private JsonField<String> group = JsonField.missing();
        private JsonField<UUID> harbor = JsonField.missing();
        private PlacementProduct product;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The group, or <code>shared-pool</code>. Null clears the default: the next level
         * (organization, then platform) applies.
         *
         * @param group the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder group(String group) {
            this.group = JsonField.ofNullable(group);
            return this;
        }

        /**
         * Harbor id: a harbor-level default. Absent: organization level.
         *
         * @param harbor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harbor(UUID harbor) {
            this.harbor = JsonField.ofNullable(harbor);
            return this;
        }

        /**
         * The {@code product} property.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(PlacementProduct product) {
            this.product = product;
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
         * The {@code SetPlacementDefaultRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetPlacementDefaultRequest build() {
            Utils.checkRequired(product, "product");
            return new SetPlacementDefaultRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetPlacementDefaultRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetPlacementDefaultRequest fromJson(String json) {
        return Utils.parse(json, SetPlacementDefaultRequest.class);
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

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
 * One default of the organization.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlacementDefaultItem {
    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("editable")
    private Boolean editable;

    @JsonProperty("effective")
    private Boolean effective;

    @JsonProperty("group")
    private String group;

    @JsonProperty("harbor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harbor = JsonField.missing();

    @JsonProperty("product")
    private PlacementProduct product;

    @JsonProperty("shared_pool")
    private Boolean sharedPool;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlacementDefaultItem() {}

    private PlacementDefaultItem(Builder builder) {
        this.displayName = builder.displayName;
        this.editable = builder.editable;
        this.effective = builder.effective;
        this.group = builder.group;
        this.harbor = builder.harbor;
        this.product = builder.product;
        this.sharedPool = builder.sharedPool;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlacementDefaultItem}.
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
        builder.displayName = displayName;
        builder.editable = editable;
        builder.effective = effective;
        builder.group = group;
        builder.harbor = harbor;
        builder.product = product;
        builder.sharedPool = sharedPool;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The group's display name; null for the shared pool or a group that no longer exists.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * False when the platform's configuration declares it: only the platform administrator changes
     * it.
     *
     * @return the value, never null
     */
    public Boolean editable() {
        return Utils.required(editable, "editable");
    }

    /**
     * False when the organization may no longer use the group (revoked, deleted): the resolver
     * skips it and the next level applies.
     *
     * @return the value, never null
     */
    public Boolean effective() {
        return Utils.required(effective, "effective");
    }

    /**
     * The group (<code>shared-pool</code> for the shared pool).
     *
     * @return the value, never null
     */
    public String group() {
        return Utils.required(group, "group");
    }

    /**
     * Harbor id; absent for the organization-level default.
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
     * The {@code shared_pool} property.
     *
     * @return the value, never null
     */
    public Boolean sharedPool() {
        return Utils.required(sharedPool, "shared_pool");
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
        PlacementDefaultItem that = (PlacementDefaultItem) o;
        return Objects.equals(displayName, that.displayName)
                && Objects.equals(editable, that.editable)
                && Objects.equals(effective, that.effective)
                && Objects.equals(group, that.group)
                && Objects.equals(harbor, that.harbor)
                && Objects.equals(product, that.product)
                && Objects.equals(sharedPool, that.sharedPool)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                displayName,
                editable,
                effective,
                group,
                harbor,
                product,
                sharedPool,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PlacementDefaultItem{"
                + "displayName="
                + displayName
                + ", editable="
                + editable
                + ", effective="
                + effective
                + ", group="
                + group
                + ", harbor="
                + harbor
                + ", product="
                + product
                + ", sharedPool="
                + sharedPool
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlacementDefaultItem}. */
    public static final class Builder {
        private JsonField<String> displayName = JsonField.missing();
        private Boolean editable;
        private Boolean effective;
        private String group;
        private JsonField<UUID> harbor = JsonField.missing();
        private PlacementProduct product;
        private Boolean sharedPool;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The group's display name; null for the shared pool or a group that no longer exists.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * False when the platform's configuration declares it: only the platform administrator
         * changes it.
         *
         * @param editable the value
         * @return this builder
         */
        public Builder editable(Boolean editable) {
            this.editable = editable;
            return this;
        }

        /**
         * False when the organization may no longer use the group (revoked, deleted): the resolver
         * skips it and the next level applies.
         *
         * @param effective the value
         * @return this builder
         */
        public Builder effective(Boolean effective) {
            this.effective = effective;
            return this;
        }

        /**
         * The group (<code>shared-pool</code> for the shared pool).
         *
         * @param group the value
         * @return this builder
         */
        public Builder group(String group) {
            this.group = group;
            return this;
        }

        /**
         * Harbor id; absent for the organization-level default.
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
         * The {@code shared_pool} property.
         *
         * @param sharedPool the value
         * @return this builder
         */
        public Builder sharedPool(Boolean sharedPool) {
            this.sharedPool = sharedPool;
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
         * The {@code PlacementDefaultItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlacementDefaultItem build() {
            Utils.checkRequired(editable, "editable");
            Utils.checkRequired(effective, "effective");
            Utils.checkRequired(group, "group");
            Utils.checkRequired(product, "product");
            Utils.checkRequired(sharedPool, "shared_pool");
            return new PlacementDefaultItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlacementDefaultItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlacementDefaultItem fromJson(String json) {
        return Utils.parse(json, PlacementDefaultItem.class);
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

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

/**
 * One placement a tenant may choose.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlacementGroupOption {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("is_default")
    private Boolean isDefault;

    @JsonProperty("machine_count")
    private Integer machineCount;

    @JsonProperty("shared_pool")
    private Boolean sharedPool;

    @JsonProperty("zone_count")
    private Integer zoneCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlacementGroupOption() {}

    private PlacementGroupOption(Builder builder) {
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.id = builder.id;
        this.isDefault = builder.isDefault;
        this.machineCount = builder.machineCount;
        this.sharedPool = builder.sharedPool;
        this.zoneCount = builder.zoneCount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlacementGroupOption}.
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
        builder.description = description;
        builder.displayName = displayName;
        builder.id = id;
        builder.isDefault = isDefault;
        builder.machineCount = machineCount;
        builder.sharedPool = sharedPool;
        builder.zoneCount = zoneCount;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Written by the platform administrator, shown as is. <code>None</code> for the shared pool.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Written by the platform administrator. <code>None</code> for the shared pool, whose name the
     * console takes from its translations.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * The id a create or an edit sends as <code>placement_group</code>; <code>shared-pool</code>
     * for the shared pool.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * What a new workload of the asked product gets when the tenant chooses nothing. Always <code>
     * false</code> without a product.
     *
     * @return the value, never null
     */
    public Boolean isDefault() {
        return Utils.required(isDefault, "is_default");
    }

    /**
     * Machines a workload placed there can land on (overlapping and closed machines left out, D2,
     * D14).
     *
     * @return the value, never null
     */
    public Integer machineCount() {
        return Utils.required(machineCount, "machine_count");
    }

    /**
     * Whether this option is the built-in shared pool (D7).
     *
     * @return the value, never null
     */
    public Boolean sharedPool() {
        return Utils.required(sharedPool, "shared_pool");
    }

    /**
     * Distinct zones among those machines.
     *
     * @return the value, never null
     */
    public Integer zoneCount() {
        return Utils.required(zoneCount, "zone_count");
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
        PlacementGroupOption that = (PlacementGroupOption) o;
        return Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(id, that.id)
                && Objects.equals(isDefault, that.isDefault)
                && Objects.equals(machineCount, that.machineCount)
                && Objects.equals(sharedPool, that.sharedPool)
                && Objects.equals(zoneCount, that.zoneCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description,
                displayName,
                id,
                isDefault,
                machineCount,
                sharedPool,
                zoneCount,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PlacementGroupOption{"
                + "description="
                + description
                + ", displayName="
                + displayName
                + ", id="
                + id
                + ", isDefault="
                + isDefault
                + ", machineCount="
                + machineCount
                + ", sharedPool="
                + sharedPool
                + ", zoneCount="
                + zoneCount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlacementGroupOption}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private String id;
        private Boolean isDefault;
        private Integer machineCount;
        private Boolean sharedPool;
        private Integer zoneCount;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Written by the platform administrator, shown as is. <code>None</code> for the shared
         * pool.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Written by the platform administrator. <code>None</code> for the shared pool, whose name
         * the console takes from its translations.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * The id a create or an edit sends as <code>placement_group</code>; <code>shared-pool
         * </code> for the shared pool.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * What a new workload of the asked product gets when the tenant chooses nothing. Always
         * <code>false</code> without a product.
         *
         * @param isDefault the value
         * @return this builder
         */
        public Builder isDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }

        /**
         * Machines a workload placed there can land on (overlapping and closed machines left out,
         * D2, D14).
         *
         * @param machineCount the value
         * @return this builder
         */
        public Builder machineCount(Integer machineCount) {
            this.machineCount = machineCount;
            return this;
        }

        /**
         * Whether this option is the built-in shared pool (D7).
         *
         * @param sharedPool the value
         * @return this builder
         */
        public Builder sharedPool(Boolean sharedPool) {
            this.sharedPool = sharedPool;
            return this;
        }

        /**
         * Distinct zones among those machines.
         *
         * @param zoneCount the value
         * @return this builder
         */
        public Builder zoneCount(Integer zoneCount) {
            this.zoneCount = zoneCount;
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
         * The {@code PlacementGroupOption}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlacementGroupOption build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(isDefault, "is_default");
            Utils.checkRequired(machineCount, "machine_count");
            Utils.checkRequired(sharedPool, "shared_pool");
            Utils.checkRequired(zoneCount, "zone_count");
            return new PlacementGroupOption(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlacementGroupOption}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlacementGroupOption fromJson(String json) {
        return Utils.parse(json, PlacementGroupOption.class);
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

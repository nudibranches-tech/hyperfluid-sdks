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
 * Usage of every virtual machine of an environment over a range.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachinesUsageResponse {
    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("range")
    private String range;

    @JsonProperty("virtual_machines")
    private List<VirtualMachineUsageDto> virtualMachines;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachinesUsageResponse() {}

    private VirtualMachinesUsageResponse(Builder builder) {
        this.harborId = builder.harborId;
        this.range = builder.range;
        this.virtualMachines = Utils.copyList(builder.virtualMachines);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachinesUsageResponse}.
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
        builder.harborId = harborId;
        builder.range = range;
        builder.virtualMachines = Utils.mutableList(virtualMachines);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * Wire form of the range (<code>"24h"</code>, …).
     *
     * @return the value, never null
     */
    public String range() {
        return Utils.required(range, "range");
    }

    /**
     * One entry per VM that ran during the range, by name. A VM stopped all along, or whose metrics
     * are not collected yet, is absent.
     *
     * @return the value, never null
     */
    public List<VirtualMachineUsageDto> virtualMachines() {
        return Utils.required(virtualMachines, "virtual_machines");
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
        VirtualMachinesUsageResponse that = (VirtualMachinesUsageResponse) o;
        return Objects.equals(harborId, that.harborId)
                && Objects.equals(range, that.range)
                && Objects.equals(virtualMachines, that.virtualMachines)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(harborId, range, virtualMachines, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachinesUsageResponse{"
                + "harborId="
                + harborId
                + ", range="
                + range
                + ", virtualMachines="
                + virtualMachines
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachinesUsageResponse}. */
    public static final class Builder {
        private UUID harborId;
        private String range;
        private List<VirtualMachineUsageDto> virtualMachines;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * Wire form of the range (<code>"24h"</code>, …).
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(String range) {
            this.range = range;
            return this;
        }

        /**
         * One entry per VM that ran during the range, by name. A VM stopped all along, or whose
         * metrics are not collected yet, is absent.
         *
         * @param virtualMachines the value
         * @return this builder
         */
        public Builder virtualMachines(List<VirtualMachineUsageDto> virtualMachines) {
            this.virtualMachines = Utils.mutableList(virtualMachines);
            return this;
        }

        /**
         * Adds an item to {@code virtual_machines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVirtualMachinesItem(VirtualMachineUsageDto item) {
            if (this.virtualMachines == null) {
                this.virtualMachines = new ArrayList<>();
            }
            this.virtualMachines.add(item);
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
         * The {@code VirtualMachinesUsageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachinesUsageResponse build() {
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(range, "range");
            Utils.checkRequired(virtualMachines, "virtual_machines");
            return new VirtualMachinesUsageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachinesUsageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachinesUsageResponse fromJson(String json) {
        return Utils.parse(json, VirtualMachinesUsageResponse.class);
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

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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What the deploy surface needs to decide whether to offer the form at all, and how big a GPU count
 * it may offer (#3710).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GpuAvailabilityResponse {
    @JsonProperty("budget")
    private Long budget;

    @JsonProperty("budget_remaining")
    private Long budgetRemaining;

    @JsonProperty("entitled")
    private Boolean entitled;

    @JsonProperty("fleet_allocatable")
    private Integer fleetAllocatable;

    @JsonProperty("fleet_free")
    private Integer fleetFree;

    @JsonProperty("fleet_schedulable_allocatable")
    private Integer fleetSchedulableAllocatable;

    @JsonProperty("held")
    private Long held;

    @JsonProperty("max_grantable")
    private Integer maxGrantable;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GpuAvailabilityResponse() {}

    private GpuAvailabilityResponse(Builder builder) {
        this.budget = builder.budget;
        this.budgetRemaining = builder.budgetRemaining;
        this.entitled = builder.entitled;
        this.fleetAllocatable = builder.fleetAllocatable;
        this.fleetFree = builder.fleetFree;
        this.fleetSchedulableAllocatable = builder.fleetSchedulableAllocatable;
        this.held = builder.held;
        this.maxGrantable = builder.maxGrantable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GpuAvailabilityResponse}.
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
        builder.budget = budget;
        builder.budgetRemaining = budgetRemaining;
        builder.entitled = entitled;
        builder.fleetAllocatable = fleetAllocatable;
        builder.fleetFree = fleetFree;
        builder.fleetSchedulableAllocatable = fleetSchedulableAllocatable;
        builder.held = held;
        builder.maxGrantable = maxGrantable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Effective <code>max_gpus</code> for the org; <code>-1</code> = unlimited.
     *
     * @return the value, never null
     */
    public Long budget() {
        return Utils.required(budget, "budget");
    }

    /**
     * <code>budget - held</code>, floored at 0; <code>-1</code> when unlimited.
     *
     * @return the value, never null
     */
    public Long budgetRemaining() {
        return Utils.required(budgetRemaining, "budget_remaining");
    }

    /**
     * <code>model_serving_enabled</code> for this org (deployment flag AND entitlement). <code>
     * false</code> → the surface explains custom models are not enabled here.
     *
     * @return the value, never null
     */
    public Boolean entitled() {
        return Utils.required(entitled, "entitled");
    }

    /**
     * Allocatable GPUs across the whole fleet, cordoned nodes included.
     *
     * @return the value, never null
     */
    public Integer fleetAllocatable() {
        return Utils.required(fleetAllocatable, "fleet_allocatable");
    }

    /**
     * Free GPUs on SCHEDULABLE cluster nodes.
     *
     * @return the value, never null
     */
    public Integer fleetFree() {
        return Utils.required(fleetFree, "fleet_free");
    }

    /**
     * Allocatable GPUs on schedulable nodes — the denominator behind "0 of 4 available".
     *
     * @return the value, never null
     */
    public Integer fleetSchedulableAllocatable() {
        return Utils.required(fleetSchedulableAllocatable, "fleet_schedulable_allocatable");
    }

    /**
     * GPUs the org currently holds across every workload kind.
     *
     * @return the value, never null
     */
    public Long held() {
        return Utils.required(held, "held");
    }

    /**
     * The largest GPU count that could be satisfied right now: <code>
     * min(budget_remaining, fleet_free)</code>. The dialog must never offer more.
     *
     * @return the value, never null
     */
    public Integer maxGrantable() {
        return Utils.required(maxGrantable, "max_grantable");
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
        GpuAvailabilityResponse that = (GpuAvailabilityResponse) o;
        return Objects.equals(budget, that.budget)
                && Objects.equals(budgetRemaining, that.budgetRemaining)
                && Objects.equals(entitled, that.entitled)
                && Objects.equals(fleetAllocatable, that.fleetAllocatable)
                && Objects.equals(fleetFree, that.fleetFree)
                && Objects.equals(fleetSchedulableAllocatable, that.fleetSchedulableAllocatable)
                && Objects.equals(held, that.held)
                && Objects.equals(maxGrantable, that.maxGrantable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                budget,
                budgetRemaining,
                entitled,
                fleetAllocatable,
                fleetFree,
                fleetSchedulableAllocatable,
                held,
                maxGrantable,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GpuAvailabilityResponse{"
                + "budget="
                + budget
                + ", budgetRemaining="
                + budgetRemaining
                + ", entitled="
                + entitled
                + ", fleetAllocatable="
                + fleetAllocatable
                + ", fleetFree="
                + fleetFree
                + ", fleetSchedulableAllocatable="
                + fleetSchedulableAllocatable
                + ", held="
                + held
                + ", maxGrantable="
                + maxGrantable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GpuAvailabilityResponse}. */
    public static final class Builder {
        private Long budget;
        private Long budgetRemaining;
        private Boolean entitled;
        private Integer fleetAllocatable;
        private Integer fleetFree;
        private Integer fleetSchedulableAllocatable;
        private Long held;
        private Integer maxGrantable;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Effective <code>max_gpus</code> for the org; <code>-1</code> = unlimited.
         *
         * @param budget the value
         * @return this builder
         */
        public Builder budget(Long budget) {
            this.budget = budget;
            return this;
        }

        /**
         * <code>budget - held</code>, floored at 0; <code>-1</code> when unlimited.
         *
         * @param budgetRemaining the value
         * @return this builder
         */
        public Builder budgetRemaining(Long budgetRemaining) {
            this.budgetRemaining = budgetRemaining;
            return this;
        }

        /**
         * <code>model_serving_enabled</code> for this org (deployment flag AND entitlement). <code>
         * false</code> → the surface explains custom models are not enabled here.
         *
         * @param entitled the value
         * @return this builder
         */
        public Builder entitled(Boolean entitled) {
            this.entitled = entitled;
            return this;
        }

        /**
         * Allocatable GPUs across the whole fleet, cordoned nodes included.
         *
         * @param fleetAllocatable the value
         * @return this builder
         */
        public Builder fleetAllocatable(Integer fleetAllocatable) {
            this.fleetAllocatable = fleetAllocatable;
            return this;
        }

        /**
         * Free GPUs on SCHEDULABLE cluster nodes.
         *
         * @param fleetFree the value
         * @return this builder
         */
        public Builder fleetFree(Integer fleetFree) {
            this.fleetFree = fleetFree;
            return this;
        }

        /**
         * Allocatable GPUs on schedulable nodes — the denominator behind "0 of 4 available".
         *
         * @param fleetSchedulableAllocatable the value
         * @return this builder
         */
        public Builder fleetSchedulableAllocatable(Integer fleetSchedulableAllocatable) {
            this.fleetSchedulableAllocatable = fleetSchedulableAllocatable;
            return this;
        }

        /**
         * GPUs the org currently holds across every workload kind.
         *
         * @param held the value
         * @return this builder
         */
        public Builder held(Long held) {
            this.held = held;
            return this;
        }

        /**
         * The largest GPU count that could be satisfied right now: <code>
         * min(budget_remaining, fleet_free)</code>. The dialog must never offer more.
         *
         * @param maxGrantable the value
         * @return this builder
         */
        public Builder maxGrantable(Integer maxGrantable) {
            this.maxGrantable = maxGrantable;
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
         * The {@code GpuAvailabilityResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GpuAvailabilityResponse build() {
            Utils.checkRequired(budget, "budget");
            Utils.checkRequired(budgetRemaining, "budget_remaining");
            Utils.checkRequired(entitled, "entitled");
            Utils.checkRequired(fleetAllocatable, "fleet_allocatable");
            Utils.checkRequired(fleetFree, "fleet_free");
            Utils.checkRequired(fleetSchedulableAllocatable, "fleet_schedulable_allocatable");
            Utils.checkRequired(held, "held");
            Utils.checkRequired(maxGrantable, "max_grantable");
            return new GpuAvailabilityResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code GpuAvailabilityResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GpuAvailabilityResponse fromJson(String json) {
        return Utils.parse(json, GpuAvailabilityResponse.class);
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

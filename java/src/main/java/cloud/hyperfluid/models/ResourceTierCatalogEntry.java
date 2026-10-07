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
 * One row of the tier catalog: everything <code>ResourceTier::to_resource_requirements</code> would
 * put on a new container app's CRD spec, plus the derived bonus, spelled out for direct display
 * rather than requiring the frontend to parse <code>"312m"</code>-style quantity strings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceTierCatalogEntry {
    @JsonProperty("bonus_cpu_millis")
    private Long bonusCpuMillis;

    @JsonProperty("cpu_limit_millis")
    private Long cpuLimitMillis;

    @JsonProperty("cpu_request_millis")
    private Long cpuRequestMillis;

    @JsonProperty("entitlement_cpu_millis")
    private Long entitlementCpuMillis;

    @JsonProperty("memory")
    private String memory;

    @JsonProperty("tier")
    private ResourceTier tier;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceTierCatalogEntry() {}

    private ResourceTierCatalogEntry(Builder builder) {
        this.bonusCpuMillis = builder.bonusCpuMillis;
        this.cpuLimitMillis = builder.cpuLimitMillis;
        this.cpuRequestMillis = builder.cpuRequestMillis;
        this.entitlementCpuMillis = builder.entitlementCpuMillis;
        this.memory = builder.memory;
        this.tier = builder.tier;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceTierCatalogEntry}.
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
        builder.bonusCpuMillis = bonusCpuMillis;
        builder.cpuLimitMillis = cpuLimitMillis;
        builder.cpuRequestMillis = cpuRequestMillis;
        builder.entitlementCpuMillis = entitlementCpuMillis;
        builder.memory = memory;
        builder.tier = tier;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The free burst given away above the sold envelope (<code>
     * cpu_limit_millis - entitlement_cpu_millis</code>).
     *
     * @return the value, never null
     */
    public Long bonusCpuMillis() {
        return Utils.required(bonusCpuMillis, "bonus_cpu_millis");
    }

    /**
     * The burst ceiling: <code>CaasTierConfig::limit_ratio</code> of <code>entitlement_cpu_millis
     * </code>, floored at <code>CaasTierConfig::limit_floor_millis</code>.
     *
     * @return the value, never null
     */
    public Long cpuLimitMillis() {
        return Utils.required(cpuLimitMillis, "cpu_limit_millis");
    }

    /**
     * What the scheduler actually reserves: <code>CaasTierConfig::reserved_ratio</code> of <code>
     * entitlement_cpu_millis</code>.
     *
     * @return the value, never null
     */
    public Long cpuRequestMillis() {
        return Utils.required(cpuRequestMillis, "cpu_request_millis");
    }

    /**
     * What the customer buys and is billed for (ADR-0012 <code>× replicas</code>).
     *
     * @return the value, never null
     */
    public Long entitlementCpuMillis() {
        return Utils.required(entitlementCpuMillis, "entitlement_cpu_millis");
    }

    /**
     * Memory request and limit (equal — RAM does not get a burst ceiling).
     *
     * @return the value, never null
     */
    public String memory() {
        return Utils.required(memory, "memory");
    }

    /**
     * The {@code tier} property.
     *
     * @return the value, never null
     */
    public ResourceTier tier() {
        return Utils.required(tier, "tier");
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
        ResourceTierCatalogEntry that = (ResourceTierCatalogEntry) o;
        return Objects.equals(bonusCpuMillis, that.bonusCpuMillis)
                && Objects.equals(cpuLimitMillis, that.cpuLimitMillis)
                && Objects.equals(cpuRequestMillis, that.cpuRequestMillis)
                && Objects.equals(entitlementCpuMillis, that.entitlementCpuMillis)
                && Objects.equals(memory, that.memory)
                && Objects.equals(tier, that.tier)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bonusCpuMillis,
                cpuLimitMillis,
                cpuRequestMillis,
                entitlementCpuMillis,
                memory,
                tier,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceTierCatalogEntry{"
                + "bonusCpuMillis="
                + bonusCpuMillis
                + ", cpuLimitMillis="
                + cpuLimitMillis
                + ", cpuRequestMillis="
                + cpuRequestMillis
                + ", entitlementCpuMillis="
                + entitlementCpuMillis
                + ", memory="
                + memory
                + ", tier="
                + tier
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceTierCatalogEntry}. */
    public static final class Builder {
        private Long bonusCpuMillis;
        private Long cpuLimitMillis;
        private Long cpuRequestMillis;
        private Long entitlementCpuMillis;
        private String memory;
        private ResourceTier tier;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The free burst given away above the sold envelope (<code>
         * cpu_limit_millis - entitlement_cpu_millis</code>).
         *
         * @param bonusCpuMillis the value
         * @return this builder
         */
        public Builder bonusCpuMillis(Long bonusCpuMillis) {
            this.bonusCpuMillis = bonusCpuMillis;
            return this;
        }

        /**
         * The burst ceiling: <code>CaasTierConfig::limit_ratio</code> of <code>
         * entitlement_cpu_millis</code>, floored at <code>CaasTierConfig::limit_floor_millis</code>
         * .
         *
         * @param cpuLimitMillis the value
         * @return this builder
         */
        public Builder cpuLimitMillis(Long cpuLimitMillis) {
            this.cpuLimitMillis = cpuLimitMillis;
            return this;
        }

        /**
         * What the scheduler actually reserves: <code>CaasTierConfig::reserved_ratio</code> of
         * <code>entitlement_cpu_millis</code>.
         *
         * @param cpuRequestMillis the value
         * @return this builder
         */
        public Builder cpuRequestMillis(Long cpuRequestMillis) {
            this.cpuRequestMillis = cpuRequestMillis;
            return this;
        }

        /**
         * What the customer buys and is billed for (ADR-0012 <code>× replicas</code>).
         *
         * @param entitlementCpuMillis the value
         * @return this builder
         */
        public Builder entitlementCpuMillis(Long entitlementCpuMillis) {
            this.entitlementCpuMillis = entitlementCpuMillis;
            return this;
        }

        /**
         * Memory request and limit (equal — RAM does not get a burst ceiling).
         *
         * @param memory the value
         * @return this builder
         */
        public Builder memory(String memory) {
            this.memory = memory;
            return this;
        }

        /**
         * The {@code tier} property.
         *
         * @param tier the value
         * @return this builder
         */
        public Builder tier(ResourceTier tier) {
            this.tier = tier;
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
         * The {@code ResourceTierCatalogEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceTierCatalogEntry build() {
            Utils.checkRequired(bonusCpuMillis, "bonus_cpu_millis");
            Utils.checkRequired(cpuLimitMillis, "cpu_limit_millis");
            Utils.checkRequired(cpuRequestMillis, "cpu_request_millis");
            Utils.checkRequired(entitlementCpuMillis, "entitlement_cpu_millis");
            Utils.checkRequired(memory, "memory");
            Utils.checkRequired(tier, "tier");
            return new ResourceTierCatalogEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceTierCatalogEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceTierCatalogEntry fromJson(String json) {
        return Utils.parse(json, ResourceTierCatalogEntry.class);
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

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
 * Explicit CPU + memory for a "custom" flavor (#4275) — the alternative to <code>resource_tier
 * </code> for a customer whose workload sits between two catalog tiers. Mutually exclusive with
 * <code>resource_tier</code> on the request body: a request setting both is rejected by [<code>
 * resolve_resource_requirements</code>].
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomResourceInput {
    @JsonProperty("cpu_millis")
    private Long cpuMillis;

    @JsonProperty("memory_mib")
    private Long memoryMib;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomResourceInput() {}

    private CustomResourceInput(Builder builder) {
        this.cpuMillis = builder.cpuMillis;
        this.memoryMib = builder.memoryMib;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomResourceInput}.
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
        builder.cpuMillis = cpuMillis;
        builder.memoryMib = memoryMib;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Sold/billed CPU entitlement, in millicores. Bounded by [<code>CUSTOM_CPU_MILLIS_MIN</code>
     * ]..=[<code>CUSTOM_CPU_MILLIS_MAX</code>] — the same span the tier catalog itself covers.
     * Request and limit are derived from this value exactly like a tier's sold number (see [<code>
     * custom_resource_requirements</code>]).
     *
     * @return the value, never null
     */
    public Long cpuMillis() {
        return Utils.required(cpuMillis, "cpu_millis");
    }

    /**
     * Memory, in MiB. Bounded by [<code>CUSTOM_MEMORY_MIB_MIN</code>]..=[<code>
     * CUSTOM_MEMORY_MIB_MAX</code>]. Request and limit are both set to this value — memory never
     * gets a burst ceiling, the same rule every tier follows.
     *
     * @return the value, never null
     */
    public Long memoryMib() {
        return Utils.required(memoryMib, "memory_mib");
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
        CustomResourceInput that = (CustomResourceInput) o;
        return Objects.equals(cpuMillis, that.cpuMillis)
                && Objects.equals(memoryMib, that.memoryMib)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpuMillis, memoryMib, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomResourceInput{"
                + "cpuMillis="
                + cpuMillis
                + ", memoryMib="
                + memoryMib
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomResourceInput}. */
    public static final class Builder {
        private Long cpuMillis;
        private Long memoryMib;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sold/billed CPU entitlement, in millicores. Bounded by [<code>CUSTOM_CPU_MILLIS_MIN
         * </code>]..=[<code>CUSTOM_CPU_MILLIS_MAX</code>] — the same span the tier catalog itself
         * covers. Request and limit are derived from this value exactly like a tier's sold number
         * (see [<code>custom_resource_requirements</code>]).
         *
         * @param cpuMillis the value
         * @return this builder
         */
        public Builder cpuMillis(Long cpuMillis) {
            this.cpuMillis = cpuMillis;
            return this;
        }

        /**
         * Memory, in MiB. Bounded by [<code>CUSTOM_MEMORY_MIB_MIN</code>]..=[<code>
         * CUSTOM_MEMORY_MIB_MAX</code>]. Request and limit are both set to this value — memory
         * never gets a burst ceiling, the same rule every tier follows.
         *
         * @param memoryMib the value
         * @return this builder
         */
        public Builder memoryMib(Long memoryMib) {
            this.memoryMib = memoryMib;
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
         * The {@code CustomResourceInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomResourceInput build() {
            Utils.checkRequired(cpuMillis, "cpu_millis");
            Utils.checkRequired(memoryMib, "memory_mib");
            return new CustomResourceInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomResourceInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomResourceInput fromJson(String json) {
        return Utils.parse(json, CustomResourceInput.class);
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

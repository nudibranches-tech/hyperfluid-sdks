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
 * Ceiling on the task namespace. <code>None</code> fields resolve to the platform defaults.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NextflowTaskQuotaRequest {
    @JsonProperty("cpu")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpu = JsonField.missing();

    @JsonProperty("max_pods")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxPods = JsonField.missing();

    @JsonProperty("memory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memory = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowTaskQuotaRequest() {}

    private NextflowTaskQuotaRequest(Builder builder) {
        this.cpu = builder.cpu;
        this.maxPods = builder.maxPods;
        this.memory = builder.memory;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowTaskQuotaRequest}.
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
        builder.cpu = cpu;
        builder.maxPods = maxPods;
        builder.memory = memory;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cpu} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpu() {
        return cpu.asOptional();
    }

    /**
     * The {@code max_pods} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxPods() {
        return maxPods.asOptional();
    }

    /**
     * The {@code memory} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memory() {
        return memory.asOptional();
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
        NextflowTaskQuotaRequest that = (NextflowTaskQuotaRequest) o;
        return Objects.equals(cpu, that.cpu)
                && Objects.equals(maxPods, that.maxPods)
                && Objects.equals(memory, that.memory)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpu, maxPods, memory, additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowTaskQuotaRequest{"
                + "cpu="
                + cpu
                + ", maxPods="
                + maxPods
                + ", memory="
                + memory
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowTaskQuotaRequest}. */
    public static final class Builder {
        private JsonField<String> cpu = JsonField.missing();
        private JsonField<Integer> maxPods = JsonField.missing();
        private JsonField<String> memory = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cpu} property.
         *
         * @param cpu the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpu(String cpu) {
            this.cpu = JsonField.ofNullable(cpu);
            return this;
        }

        /**
         * The {@code max_pods} property.
         *
         * @param maxPods the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxPods(Integer maxPods) {
            this.maxPods = JsonField.ofNullable(maxPods);
            return this;
        }

        /**
         * The {@code memory} property.
         *
         * @param memory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memory(String memory) {
            this.memory = JsonField.ofNullable(memory);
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
         * The {@code NextflowTaskQuotaRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowTaskQuotaRequest build() {
            return new NextflowTaskQuotaRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowTaskQuotaRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowTaskQuotaRequest fromJson(String json) {
        return Utils.parse(json, NextflowTaskQuotaRequest.class);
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

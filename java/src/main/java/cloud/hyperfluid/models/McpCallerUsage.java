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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpCallerUsage {
    @JsonProperty("caller")
    private McpCaller caller;

    @JsonProperty("counts")
    private McpCallCounts counts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpCallerUsage() {}

    private McpCallerUsage(Builder builder) {
        this.caller = builder.caller;
        this.counts = builder.counts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpCallerUsage}.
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
        builder.caller = caller;
        builder.counts = counts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code caller} property.
     *
     * @return the value, never null
     */
    public McpCaller caller() {
        return Utils.required(caller, "caller");
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public McpCallCounts counts() {
        return Utils.required(counts, "counts");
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
        McpCallerUsage that = (McpCallerUsage) o;
        return Objects.equals(caller, that.caller)
                && Objects.equals(counts, that.counts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(caller, counts, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpCallerUsage{"
                + "caller="
                + caller
                + ", counts="
                + counts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpCallerUsage}. */
    public static final class Builder {
        private McpCaller caller;
        private McpCallCounts counts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code caller} property.
         *
         * @param caller the value
         * @return this builder
         */
        public Builder caller(McpCaller caller) {
            this.caller = caller;
            return this;
        }

        /**
         * The {@code counts} property.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(McpCallCounts counts) {
            this.counts = counts;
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
         * The {@code McpCallerUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpCallerUsage build() {
            Utils.checkRequired(caller, "caller");
            Utils.checkRequired(counts, "counts");
            return new McpCallerUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpCallerUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpCallerUsage fromJson(String json) {
        return Utils.parse(json, McpCallerUsage.class);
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

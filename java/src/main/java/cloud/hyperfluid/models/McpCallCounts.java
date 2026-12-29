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
 * Calls by how they ended. Refusals are in <code>calls</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpCallCounts {
    @JsonProperty("calls")
    private Long calls;

    @JsonProperty("failed")
    private Long failed;

    @JsonProperty("refused")
    private Long refused;

    @JsonProperty("succeeded")
    private Long succeeded;

    @JsonProperty("unknown")
    private Long unknown;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpCallCounts() {}

    private McpCallCounts(Builder builder) {
        this.calls = builder.calls;
        this.failed = builder.failed;
        this.refused = builder.refused;
        this.succeeded = builder.succeeded;
        this.unknown = builder.unknown;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpCallCounts}.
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
        builder.calls = calls;
        builder.failed = failed;
        builder.refused = refused;
        builder.succeeded = succeeded;
        builder.unknown = unknown;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code calls} property.
     *
     * @return the value, never null
     */
    public Long calls() {
        return Utils.required(calls, "calls");
    }

    /**
     * The server returned an error, or could not be reached.
     *
     * @return the value, never null
     */
    public Long failed() {
        return Utils.required(failed, "failed");
    }

    /**
     * Stopped by the gateway.
     *
     * @return the value, never null
     */
    public Long refused() {
        return Utils.required(refused, "refused");
    }

    /**
     * The {@code succeeded} property.
     *
     * @return the value, never null
     */
    public Long succeeded() {
        return Utils.required(succeeded, "succeeded");
    }

    /**
     * The tool may have run.
     *
     * @return the value, never null
     */
    public Long unknown() {
        return Utils.required(unknown, "unknown");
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
        McpCallCounts that = (McpCallCounts) o;
        return Objects.equals(calls, that.calls)
                && Objects.equals(failed, that.failed)
                && Objects.equals(refused, that.refused)
                && Objects.equals(succeeded, that.succeeded)
                && Objects.equals(unknown, that.unknown)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(calls, failed, refused, succeeded, unknown, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpCallCounts{"
                + "calls="
                + calls
                + ", failed="
                + failed
                + ", refused="
                + refused
                + ", succeeded="
                + succeeded
                + ", unknown="
                + unknown
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpCallCounts}. */
    public static final class Builder {
        private Long calls;
        private Long failed;
        private Long refused;
        private Long succeeded;
        private Long unknown;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code calls} property.
         *
         * @param calls the value
         * @return this builder
         */
        public Builder calls(Long calls) {
            this.calls = calls;
            return this;
        }

        /**
         * The server returned an error, or could not be reached.
         *
         * @param failed the value
         * @return this builder
         */
        public Builder failed(Long failed) {
            this.failed = failed;
            return this;
        }

        /**
         * Stopped by the gateway.
         *
         * @param refused the value
         * @return this builder
         */
        public Builder refused(Long refused) {
            this.refused = refused;
            return this;
        }

        /**
         * The {@code succeeded} property.
         *
         * @param succeeded the value
         * @return this builder
         */
        public Builder succeeded(Long succeeded) {
            this.succeeded = succeeded;
            return this;
        }

        /**
         * The tool may have run.
         *
         * @param unknown the value
         * @return this builder
         */
        public Builder unknown(Long unknown) {
            this.unknown = unknown;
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
         * The {@code McpCallCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpCallCounts build() {
            Utils.checkRequired(calls, "calls");
            Utils.checkRequired(failed, "failed");
            Utils.checkRequired(refused, "refused");
            Utils.checkRequired(succeeded, "succeeded");
            Utils.checkRequired(unknown, "unknown");
            return new McpCallCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpCallCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpCallCounts fromJson(String json) {
        return Utils.parse(json, McpCallCounts.class);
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

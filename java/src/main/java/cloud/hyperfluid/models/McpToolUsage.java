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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpToolUsage {
    @JsonProperty("counts")
    private McpCallCounts counts;

    @JsonProperty("server")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> server = JsonField.missing();

    @JsonProperty("tool")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tool = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpToolUsage() {}

    private McpToolUsage(Builder builder) {
        this.counts = builder.counts;
        this.server = builder.server;
        this.tool = builder.tool;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpToolUsage}.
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
        builder.counts = counts;
        builder.server = server;
        builder.tool = tool;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code server} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> server() {
        return server.asOptional();
    }

    /**
     * Absent for the calls refused before the tool was found among the approved ones.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tool() {
        return tool.asOptional();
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
        McpToolUsage that = (McpToolUsage) o;
        return Objects.equals(counts, that.counts)
                && Objects.equals(server, that.server)
                && Objects.equals(tool, that.tool)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(counts, server, tool, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpToolUsage{"
                + "counts="
                + counts
                + ", server="
                + server
                + ", tool="
                + tool
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpToolUsage}. */
    public static final class Builder {
        private McpCallCounts counts;
        private JsonField<String> server = JsonField.missing();
        private JsonField<String> tool = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code server} property.
         *
         * @param server the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder server(String server) {
            this.server = JsonField.ofNullable(server);
            return this;
        }

        /**
         * Absent for the calls refused before the tool was found among the approved ones.
         *
         * @param tool the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tool(String tool) {
            this.tool = JsonField.ofNullable(tool);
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
         * The {@code McpToolUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpToolUsage build() {
            Utils.checkRequired(counts, "counts");
            return new McpToolUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpToolUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpToolUsage fromJson(String json) {
        return Utils.parse(json, McpToolUsage.class);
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

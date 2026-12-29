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
public final class McpServerUsage {
    @JsonProperty("counts")
    private McpCallCounts counts;

    @JsonProperty("server")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> server = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServerUsage() {}

    private McpServerUsage(Builder builder) {
        this.counts = builder.counts;
        this.server = builder.server;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServerUsage}.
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
     * Absent for the calls refused before the server was known.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> server() {
        return server.asOptional();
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
        McpServerUsage that = (McpServerUsage) o;
        return Objects.equals(counts, that.counts)
                && Objects.equals(server, that.server)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(counts, server, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServerUsage{"
                + "counts="
                + counts
                + ", server="
                + server
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServerUsage}. */
    public static final class Builder {
        private McpCallCounts counts;
        private JsonField<String> server = JsonField.missing();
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
         * Absent for the calls refused before the server was known.
         *
         * @param server the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder server(String server) {
            this.server = JsonField.ofNullable(server);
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
         * The {@code McpServerUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServerUsage build() {
            Utils.checkRequired(counts, "counts");
            return new McpServerUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServerUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServerUsage fromJson(String json) {
        return Utils.parse(json, McpServerUsage.class);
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

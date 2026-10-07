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
import java.util.Optional;

/**
 * Whether this agent has its conversation memory, as the POD reports it.
 *
 * <p>Deliberately not read from <code>AiAgent.status.sessions</code>, which the operator publishes:
 * that says what the platform provisioned and mounted, this says whether the pod can use it, and
 * the two have been measured disagreeing in both directions — a Ready database and role no pod
 * could reach, and unreadable credentials on pods that were connected and remembering fine. The
 * console asks the pod, because the pod is the only one that knows. <code>Default</code> is "no
 * memory reported", which is what an agent pod from before this block existed means — see <code>
 * RuntimeStats::sessions</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentMemoryResponse {
    @JsonProperty("configured")
    private Boolean configured;

    @JsonProperty("connected")
    private Boolean connected;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentMemoryResponse() {}

    private AiAgentMemoryResponse(Builder builder) {
        this.configured = builder.configured;
        this.connected = builder.connected;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentMemoryResponse}.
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
        builder.configured = configured;
        builder.connected = connected;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether a conversation database was configured for this agent at all.
     *
     * <p>Separate from <code>connected</code> so the console can tell "this harbour has no
     * conversation database, as configured" from "it has one and this agent cannot reach it". With
     * one flag, an agent that was never given a database would read as broken forever. <code>
     * serde(default)</code> so a console talking to an agent from before this field existed —
     * mid-rollout — reads false instead of failing the whole response.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> configured() {
        return Optional.ofNullable(configured);
    }

    /**
     * Whether it is connected right now. <code>true</code> means this agent remembers the
     * conversation it is in.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> connected() {
        return Optional.ofNullable(connected);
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
        AiAgentMemoryResponse that = (AiAgentMemoryResponse) o;
        return Objects.equals(configured, that.configured)
                && Objects.equals(connected, that.connected)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(configured, connected, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentMemoryResponse{"
                + "configured="
                + configured
                + ", connected="
                + connected
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentMemoryResponse}. */
    public static final class Builder {
        private Boolean configured;
        private Boolean connected;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether a conversation database was configured for this agent at all.
         *
         * <p>Separate from <code>connected</code> so the console can tell "this harbour has no
         * conversation database, as configured" from "it has one and this agent cannot reach it".
         * With one flag, an agent that was never given a database would read as broken forever.
         * <code>serde(default)</code> so a console talking to an agent from before this field
         * existed — mid-rollout — reads false instead of failing the whole response.
         *
         * @param configured the value
         * @return this builder
         */
        public Builder configured(Boolean configured) {
            this.configured = configured;
            return this;
        }

        /**
         * Whether it is connected right now. <code>true</code> means this agent remembers the
         * conversation it is in.
         *
         * @param connected the value
         * @return this builder
         */
        public Builder connected(Boolean connected) {
            this.connected = connected;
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
         * The {@code AiAgentMemoryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentMemoryResponse build() {
            return new AiAgentMemoryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentMemoryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentMemoryResponse fromJson(String json) {
        return Utils.parse(json, AiAgentMemoryResponse.class);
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

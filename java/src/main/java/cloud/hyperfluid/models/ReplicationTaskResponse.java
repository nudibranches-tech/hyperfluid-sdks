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
 * One task of a MirrorMaker 2 connector.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReplicationTaskResponse {
    @JsonProperty("id")
    private Integer id;

    @JsonProperty("state")
    private String state;

    @JsonProperty("trace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trace = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReplicationTaskResponse() {}

    private ReplicationTaskResponse(Builder builder) {
        this.id = builder.id;
        this.state = builder.state;
        this.trace = builder.trace;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReplicationTaskResponse}.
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
        builder.id = id;
        builder.state = state;
        builder.trace = trace;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public Integer id() {
        return Utils.required(id, "id");
    }

    /**
     * The Connect state (<code>RUNNING</code>, <code>FAILED</code>, <code>PAUSED</code>, <code>
     * UNASSIGNED</code>).
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * The failure trace, redacted by the platform. Null unless the caller holds <code>
     * kafka_hf_replication:update</code>, and always null in a list.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trace() {
        return trace.asOptional();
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
        ReplicationTaskResponse that = (ReplicationTaskResponse) o;
        return Objects.equals(id, that.id)
                && Objects.equals(state, that.state)
                && Objects.equals(trace, that.trace)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, state, trace, additionalProperties);
    }

    @Override
    public String toString() {
        return "ReplicationTaskResponse{"
                + "id="
                + id
                + ", state="
                + state
                + ", trace="
                + trace
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReplicationTaskResponse}. */
    public static final class Builder {
        private Integer id;
        private String state;
        private JsonField<String> trace = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        /**
         * The Connect state (<code>RUNNING</code>, <code>FAILED</code>, <code>PAUSED</code>, <code>
         * UNASSIGNED</code>).
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * The failure trace, redacted by the platform. Null unless the caller holds <code>
         * kafka_hf_replication:update</code>, and always null in a list.
         *
         * @param trace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trace(String trace) {
            this.trace = JsonField.ofNullable(trace);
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
         * The {@code ReplicationTaskResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReplicationTaskResponse build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(state, "state");
            return new ReplicationTaskResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReplicationTaskResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ReplicationTaskResponse fromJson(String json) {
        return Utils.parse(json, ReplicationTaskResponse.class);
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

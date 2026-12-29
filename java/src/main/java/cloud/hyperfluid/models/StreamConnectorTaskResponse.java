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
public final class StreamConnectorTaskResponse {
    @JsonProperty("id")
    private Integer id;

    @JsonProperty("state")
    private String state;

    @JsonProperty("trace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trace = JsonField.missing();

    @JsonProperty("worker_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> workerId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StreamConnectorTaskResponse() {}

    private StreamConnectorTaskResponse(Builder builder) {
        this.id = builder.id;
        this.state = builder.state;
        this.trace = builder.trace;
        this.workerId = builder.workerId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StreamConnectorTaskResponse}.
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
        builder.workerId = workerId;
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
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * The failure trace, redacted by the platform. Null unless the caller holds <code>
     * stream_connector:operate</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trace() {
        return trace.asOptional();
    }

    /**
     * The {@code worker_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> workerId() {
        return workerId.asOptional();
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
        StreamConnectorTaskResponse that = (StreamConnectorTaskResponse) o;
        return Objects.equals(id, that.id)
                && Objects.equals(state, that.state)
                && Objects.equals(trace, that.trace)
                && Objects.equals(workerId, that.workerId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, state, trace, workerId, additionalProperties);
    }

    @Override
    public String toString() {
        return "StreamConnectorTaskResponse{"
                + "id="
                + id
                + ", state="
                + state
                + ", trace="
                + trace
                + ", workerId="
                + workerId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StreamConnectorTaskResponse}. */
    public static final class Builder {
        private Integer id;
        private String state;
        private JsonField<String> trace = JsonField.missing();
        private JsonField<String> workerId = JsonField.missing();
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
         * The {@code state} property.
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
         * stream_connector:operate</code>.
         *
         * @param trace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trace(String trace) {
            this.trace = JsonField.ofNullable(trace);
            return this;
        }

        /**
         * The {@code worker_id} property.
         *
         * @param workerId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workerId(String workerId) {
            this.workerId = JsonField.ofNullable(workerId);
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
         * The {@code StreamConnectorTaskResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StreamConnectorTaskResponse build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(state, "state");
            return new StreamConnectorTaskResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code StreamConnectorTaskResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StreamConnectorTaskResponse fromJson(String json) {
        return Utils.parse(json, StreamConnectorTaskResponse.class);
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

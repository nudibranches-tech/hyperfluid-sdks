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
import java.util.UUID;

/**
 * One record of a call with a federation peer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FederationPeerCallLog {
    @JsonProperty("call")
    private PeerCallReport call;

    @JsonProperty("call_id")
    private UUID callId;

    @JsonProperty("phase")
    private AuditPhase phase;

    @JsonProperty("record_id")
    private UUID recordId;

    @JsonProperty("repeated")
    private Integer repeated;

    @JsonProperty("resource_id")
    private String resourceId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FederationPeerCallLog() {}

    private FederationPeerCallLog(Builder builder) {
        this.call = builder.call;
        this.callId = builder.callId;
        this.phase = builder.phase;
        this.recordId = builder.recordId;
        this.repeated = builder.repeated;
        this.resourceId = builder.resourceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FederationPeerCallLog}.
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
        builder.call = call;
        builder.callId = callId;
        builder.phase = phase;
        builder.recordId = recordId;
        builder.repeated = repeated;
        builder.resourceId = resourceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code call} property.
     *
     * @return the value, never null
     */
    public PeerCallReport call() {
        return Utils.required(call, "call");
    }

    /**
     * The {@code call_id} property.
     *
     * @return the value, never null
     */
    public UUID callId() {
        return Utils.required(callId, "call_id");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public AuditPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * Derived from the call and the phase: writing the same moment of the same call twice leaves
     * one record.
     *
     * @return the value, never null
     */
    public UUID recordId() {
        return Utils.required(recordId, "record_id");
    }

    /**
     * How many refusals the record stands for; 1 otherwise.
     *
     * @return the value, never null
     */
    public Integer repeated() {
        return Utils.required(repeated, "repeated");
    }

    /**
     * The peer's federation id, <code>unknown</code> when no signature vouched for it.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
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
        FederationPeerCallLog that = (FederationPeerCallLog) o;
        return Objects.equals(call, that.call)
                && Objects.equals(callId, that.callId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(recordId, that.recordId)
                && Objects.equals(repeated, that.repeated)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                call, callId, phase, recordId, repeated, resourceId, additionalProperties);
    }

    @Override
    public String toString() {
        return "FederationPeerCallLog{"
                + "call="
                + call
                + ", callId="
                + callId
                + ", phase="
                + phase
                + ", recordId="
                + recordId
                + ", repeated="
                + repeated
                + ", resourceId="
                + resourceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FederationPeerCallLog}. */
    public static final class Builder {
        private PeerCallReport call;
        private UUID callId;
        private AuditPhase phase;
        private UUID recordId;
        private Integer repeated;
        private String resourceId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code call} property.
         *
         * @param call the value
         * @return this builder
         */
        public Builder call(PeerCallReport call) {
            this.call = call;
            return this;
        }

        /**
         * The {@code call_id} property.
         *
         * @param callId the value
         * @return this builder
         */
        public Builder callId(UUID callId) {
            this.callId = callId;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(AuditPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * Derived from the call and the phase: writing the same moment of the same call twice
         * leaves one record.
         *
         * @param recordId the value
         * @return this builder
         */
        public Builder recordId(UUID recordId) {
            this.recordId = recordId;
            return this;
        }

        /**
         * How many refusals the record stands for; 1 otherwise.
         *
         * @param repeated the value
         * @return this builder
         */
        public Builder repeated(Integer repeated) {
            this.repeated = repeated;
            return this;
        }

        /**
         * The peer's federation id, <code>unknown</code> when no signature vouched for it.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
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
         * The {@code FederationPeerCallLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FederationPeerCallLog build() {
            Utils.checkRequired(call, "call");
            Utils.checkRequired(callId, "call_id");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(recordId, "record_id");
            Utils.checkRequired(repeated, "repeated");
            Utils.checkRequired(resourceId, "resource_id");
            return new FederationPeerCallLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code FederationPeerCallLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FederationPeerCallLog fromJson(String json) {
        return Utils.parse(json, FederationPeerCallLog.class);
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

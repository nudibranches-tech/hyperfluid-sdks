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
 * One on-demand DAG refresh. <code>requested_at</code> is the stamp of the request this verdict
 * answers.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DagsRefreshResponse {
    @JsonProperty("completed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> completedAt = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("requested_at")
    private String requestedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DagsRefreshResponse() {}

    private DagsRefreshResponse(Builder builder) {
        this.completedAt = builder.completedAt;
        this.message = builder.message;
        this.phase = builder.phase;
        this.requestedAt = builder.requestedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DagsRefreshResponse}.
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
        builder.completedAt = completedAt;
        builder.message = message;
        builder.phase = phase;
        builder.requestedAt = requestedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When the run ended (RFC 3339); absent while it runs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> completedAt() {
        return completedAt.asOptional();
    }

    /**
     * What the run did, or why it failed (a trimmed tail of the error output).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * <code>Running</code> | <code>Succeeded</code> | <code>Failed</code>.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code requested_at} property.
     *
     * @return the value, never null
     */
    public String requestedAt() {
        return Utils.required(requestedAt, "requested_at");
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
        DagsRefreshResponse that = (DagsRefreshResponse) o;
        return Objects.equals(completedAt, that.completedAt)
                && Objects.equals(message, that.message)
                && Objects.equals(phase, that.phase)
                && Objects.equals(requestedAt, that.requestedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(completedAt, message, phase, requestedAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "DagsRefreshResponse{"
                + "completedAt="
                + completedAt
                + ", message="
                + message
                + ", phase="
                + phase
                + ", requestedAt="
                + requestedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DagsRefreshResponse}. */
    public static final class Builder {
        private JsonField<String> completedAt = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String phase;
        private String requestedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When the run ended (RFC 3339); absent while it runs.
         *
         * @param completedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completedAt(String completedAt) {
            this.completedAt = JsonField.ofNullable(completedAt);
            return this;
        }

        /**
         * What the run did, or why it failed (a trimmed tail of the error output).
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * <code>Running</code> | <code>Succeeded</code> | <code>Failed</code>.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code requested_at} property.
         *
         * @param requestedAt the value
         * @return this builder
         */
        public Builder requestedAt(String requestedAt) {
            this.requestedAt = requestedAt;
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
         * The {@code DagsRefreshResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DagsRefreshResponse build() {
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(requestedAt, "requested_at");
            return new DagsRefreshResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DagsRefreshResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DagsRefreshResponse fromJson(String json) {
        return Utils.parse(json, DagsRefreshResponse.class);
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

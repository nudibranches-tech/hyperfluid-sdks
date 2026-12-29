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
 * The migration of a cluster's brokers off the legacy <code>brokers</code> node pool.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaNodePoolMigrationResponse {
    @JsonProperty("from_pool")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fromPool = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("to_pool")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> toPool = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaNodePoolMigrationResponse() {}

    private KafkaNodePoolMigrationResponse(Builder builder) {
        this.fromPool = builder.fromPool;
        this.message = builder.message;
        this.phase = builder.phase;
        this.toPool = builder.toPool;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaNodePoolMigrationResponse}.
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
        builder.fromPool = fromPool;
        builder.message = message;
        builder.phase = phase;
        builder.toPool = toPool;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The legacy pool the brokers leave.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> fromPool() {
        return fromPool.asOptional();
    }

    /**
     * Why the migration failed or was refused, or what the current step waits for.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Step of the migration: <code>requested</code>, <code>pending</code> (the new pool is being
     * created), <code>newPoolReady</code>, <code>rebalancing</code> (the partitions move), <code>
     * demotingOldPool</code> (the legacy pool becomes a controller pool), <code>done</code>, or
     * <code>failed</code> (see <code>message</code>).
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The pool the brokers move to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> toPool() {
        return toPool.asOptional();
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
        KafkaNodePoolMigrationResponse that = (KafkaNodePoolMigrationResponse) o;
        return Objects.equals(fromPool, that.fromPool)
                && Objects.equals(message, that.message)
                && Objects.equals(phase, that.phase)
                && Objects.equals(toPool, that.toPool)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fromPool, message, phase, toPool, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaNodePoolMigrationResponse{"
                + "fromPool="
                + fromPool
                + ", message="
                + message
                + ", phase="
                + phase
                + ", toPool="
                + toPool
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaNodePoolMigrationResponse}. */
    public static final class Builder {
        private JsonField<String> fromPool = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String phase;
        private JsonField<String> toPool = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The legacy pool the brokers leave.
         *
         * @param fromPool the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromPool(String fromPool) {
            this.fromPool = JsonField.ofNullable(fromPool);
            return this;
        }

        /**
         * Why the migration failed or was refused, or what the current step waits for.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Step of the migration: <code>requested</code>, <code>pending</code> (the new pool is
         * being created), <code>newPoolReady</code>, <code>rebalancing</code> (the partitions
         * move), <code>demotingOldPool</code> (the legacy pool becomes a controller pool), <code>
         * done</code>, or <code>failed</code> (see <code>message</code>).
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The pool the brokers move to.
         *
         * @param toPool the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder toPool(String toPool) {
            this.toPool = JsonField.ofNullable(toPool);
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
         * The {@code KafkaNodePoolMigrationResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaNodePoolMigrationResponse build() {
            Utils.checkRequired(phase, "phase");
            return new KafkaNodePoolMigrationResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaNodePoolMigrationResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaNodePoolMigrationResponse fromJson(String json) {
        return Utils.parse(json, KafkaNodePoolMigrationResponse.class);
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

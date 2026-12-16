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
import java.util.UUID;

/**
 * How many resources of one kind, in one environment, are in each state.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KindCount {
    @JsonProperty("failing")
    private Long failing;

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("in_progress")
    private Long inProgress;

    @JsonProperty("kind")
    private InventoryKind kind;

    @JsonProperty("running")
    private Long running;

    @JsonProperty("stopped")
    private Long stopped;

    @JsonProperty("unknown")
    private Long unknown;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KindCount() {}

    private KindCount(Builder builder) {
        this.failing = builder.failing;
        this.harborId = builder.harborId;
        this.inProgress = builder.inProgress;
        this.kind = builder.kind;
        this.running = builder.running;
        this.stopped = builder.stopped;
        this.unknown = builder.unknown;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KindCount}.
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
        builder.failing = failing;
        builder.harborId = harborId;
        builder.inProgress = inProgress;
        builder.kind = kind;
        builder.running = running;
        builder.stopped = stopped;
        builder.unknown = unknown;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code failing} property.
     *
     * @return the value, never null
     */
    public Long failing() {
        return Utils.required(failing, "failing");
    }

    /**
     * <code>null</code> for a kind that belongs to no environment.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The {@code in_progress} property.
     *
     * @return the value, never null
     */
    public Long inProgress() {
        return Utils.required(inProgress, "in_progress");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public InventoryKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code running} property.
     *
     * @return the value, never null
     */
    public Long running() {
        return Utils.required(running, "running");
    }

    /**
     * The {@code stopped} property.
     *
     * @return the value, never null
     */
    public Long stopped() {
        return Utils.required(stopped, "stopped");
    }

    /**
     * The {@code unknown} property.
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
        KindCount that = (KindCount) o;
        return Objects.equals(failing, that.failing)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(inProgress, that.inProgress)
                && Objects.equals(kind, that.kind)
                && Objects.equals(running, that.running)
                && Objects.equals(stopped, that.stopped)
                && Objects.equals(unknown, that.unknown)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                failing,
                harborId,
                inProgress,
                kind,
                running,
                stopped,
                unknown,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KindCount{"
                + "failing="
                + failing
                + ", harborId="
                + harborId
                + ", inProgress="
                + inProgress
                + ", kind="
                + kind
                + ", running="
                + running
                + ", stopped="
                + stopped
                + ", unknown="
                + unknown
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KindCount}. */
    public static final class Builder {
        private Long failing;
        private JsonField<UUID> harborId = JsonField.missing();
        private Long inProgress;
        private InventoryKind kind;
        private Long running;
        private Long stopped;
        private Long unknown;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code failing} property.
         *
         * @param failing the value
         * @return this builder
         */
        public Builder failing(Long failing) {
            this.failing = failing;
            return this;
        }

        /**
         * <code>null</code> for a kind that belongs to no environment.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * The {@code in_progress} property.
         *
         * @param inProgress the value
         * @return this builder
         */
        public Builder inProgress(Long inProgress) {
            this.inProgress = inProgress;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(InventoryKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code running} property.
         *
         * @param running the value
         * @return this builder
         */
        public Builder running(Long running) {
            this.running = running;
            return this;
        }

        /**
         * The {@code stopped} property.
         *
         * @param stopped the value
         * @return this builder
         */
        public Builder stopped(Long stopped) {
            this.stopped = stopped;
            return this;
        }

        /**
         * The {@code unknown} property.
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
         * The {@code KindCount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KindCount build() {
            Utils.checkRequired(failing, "failing");
            Utils.checkRequired(inProgress, "in_progress");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(running, "running");
            Utils.checkRequired(stopped, "stopped");
            Utils.checkRequired(unknown, "unknown");
            return new KindCount(this);
        }
    }

    /**
     * Parse {@code json} as {@code KindCount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KindCount fromJson(String json) {
        return Utils.parse(json, KindCount.class);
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

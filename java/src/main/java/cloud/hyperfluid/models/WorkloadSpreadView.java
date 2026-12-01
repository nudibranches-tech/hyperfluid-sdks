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
 * How the instances of a workload are spread over the machines of its placement (ADR-0070 D12), as
 * the operator observed it. Never names a machine.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkloadSpreadView {
    @JsonProperty("instances")
    private Integer instances;

    @JsonProperty("level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SpreadLevel> level = JsonField.missing();

    @JsonProperty("machines")
    private Integer machines;

    @JsonProperty("pending_level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SpreadLevel> pendingLevel = JsonField.missing();

    @JsonProperty("share_machine")
    private Boolean shareMachine;

    @JsonProperty("waiting")
    private Integer waiting;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkloadSpreadView() {}

    private WorkloadSpreadView(Builder builder) {
        this.instances = builder.instances;
        this.level = builder.level;
        this.machines = builder.machines;
        this.pendingLevel = builder.pendingLevel;
        this.shareMachine = builder.shareMachine;
        this.waiting = builder.waiting;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkloadSpreadView}.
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
        builder.instances = instances;
        builder.level = level;
        builder.machines = machines;
        builder.pendingLevel = pendingLevel;
        builder.shareMachine = shareMachine;
        builder.waiting = waiting;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Instances running on a machine.
     *
     * @return the value, never null
     */
    public Integer instances() {
        return Utils.required(instances, "instances");
    }

    /**
     * The {@code level} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SpreadLevel> level() {
        return level.asOptional();
    }

    /**
     * Distinct machines they run on.
     *
     * @return the value, never null
     */
    public Integer machines() {
        return Utils.required(machines, "machines");
    }

    /**
     * The {@code pending_level} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SpreadLevel> pendingLevel() {
        return pendingLevel.asOptional();
    }

    /**
     * Two instances or more share a machine: "both instances run on the same machine".
     *
     * @return the value, never null
     */
    public Boolean shareMachine() {
        return Utils.required(shareMachine, "share_machine");
    }

    /**
     * Instances waiting for a machine of their own (the required level).
     *
     * @return the value, never null
     */
    public Integer waiting() {
        return Utils.required(waiting, "waiting");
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
        WorkloadSpreadView that = (WorkloadSpreadView) o;
        return Objects.equals(instances, that.instances)
                && Objects.equals(level, that.level)
                && Objects.equals(machines, that.machines)
                && Objects.equals(pendingLevel, that.pendingLevel)
                && Objects.equals(shareMachine, that.shareMachine)
                && Objects.equals(waiting, that.waiting)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                instances,
                level,
                machines,
                pendingLevel,
                shareMachine,
                waiting,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkloadSpreadView{"
                + "instances="
                + instances
                + ", level="
                + level
                + ", machines="
                + machines
                + ", pendingLevel="
                + pendingLevel
                + ", shareMachine="
                + shareMachine
                + ", waiting="
                + waiting
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkloadSpreadView}. */
    public static final class Builder {
        private Integer instances;
        private JsonField<SpreadLevel> level = JsonField.missing();
        private Integer machines;
        private JsonField<SpreadLevel> pendingLevel = JsonField.missing();
        private Boolean shareMachine;
        private Integer waiting;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Instances running on a machine.
         *
         * @param instances the value
         * @return this builder
         */
        public Builder instances(Integer instances) {
            this.instances = instances;
            return this;
        }

        /**
         * The {@code level} property.
         *
         * @param level the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder level(SpreadLevel level) {
            this.level = JsonField.ofNullable(level);
            return this;
        }

        /**
         * Distinct machines they run on.
         *
         * @param machines the value
         * @return this builder
         */
        public Builder machines(Integer machines) {
            this.machines = machines;
            return this;
        }

        /**
         * The {@code pending_level} property.
         *
         * @param pendingLevel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pendingLevel(SpreadLevel pendingLevel) {
            this.pendingLevel = JsonField.ofNullable(pendingLevel);
            return this;
        }

        /**
         * Two instances or more share a machine: "both instances run on the same machine".
         *
         * @param shareMachine the value
         * @return this builder
         */
        public Builder shareMachine(Boolean shareMachine) {
            this.shareMachine = shareMachine;
            return this;
        }

        /**
         * Instances waiting for a machine of their own (the required level).
         *
         * @param waiting the value
         * @return this builder
         */
        public Builder waiting(Integer waiting) {
            this.waiting = waiting;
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
         * The {@code WorkloadSpreadView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkloadSpreadView build() {
            Utils.checkRequired(instances, "instances");
            Utils.checkRequired(machines, "machines");
            Utils.checkRequired(shareMachine, "share_machine");
            Utils.checkRequired(waiting, "waiting");
            return new WorkloadSpreadView(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkloadSpreadView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkloadSpreadView fromJson(String json) {
        return Utils.parse(json, WorkloadSpreadView.class);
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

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
 * The placement of a workload.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkloadPlacementView {
    @JsonProperty("current")
    private WorkloadPlacementGroupRef current;

    @JsonProperty("pending")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadPlacementGroupRef> pending = JsonField.missing();

    @JsonProperty("revoked")
    private Boolean revoked;

    @JsonProperty("spread")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadSpreadView> spread = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkloadPlacementView() {}

    private WorkloadPlacementView(Builder builder) {
        this.current = builder.current;
        this.pending = builder.pending;
        this.revoked = builder.revoked;
        this.spread = builder.spread;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkloadPlacementView}.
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
        builder.current = current;
        builder.pending = pending;
        builder.revoked = revoked;
        builder.spread = spread;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code current} property.
     *
     * @return the value, never null
     */
    public WorkloadPlacementGroupRef current() {
        return Utils.required(current, "current");
    }

    /**
     * The {@code pending} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadPlacementGroupRef> pending() {
        return pending.asOptional();
    }

    /**
     * The organization may no longer aim at the current group (its grant was revoked, D4). The
     * workload keeps running and healing; a new workload cannot be placed there.
     *
     * @return the value, never null
     */
    public Boolean revoked() {
        return Utils.required(revoked, "revoked");
    }

    /**
     * The {@code spread} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadSpreadView> spread() {
        return spread.asOptional();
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
        WorkloadPlacementView that = (WorkloadPlacementView) o;
        return Objects.equals(current, that.current)
                && Objects.equals(pending, that.pending)
                && Objects.equals(revoked, that.revoked)
                && Objects.equals(spread, that.spread)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(current, pending, revoked, spread, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkloadPlacementView{"
                + "current="
                + current
                + ", pending="
                + pending
                + ", revoked="
                + revoked
                + ", spread="
                + spread
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkloadPlacementView}. */
    public static final class Builder {
        private WorkloadPlacementGroupRef current;
        private JsonField<WorkloadPlacementGroupRef> pending = JsonField.missing();
        private Boolean revoked;
        private JsonField<WorkloadSpreadView> spread = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code current} property.
         *
         * @param current the value
         * @return this builder
         */
        public Builder current(WorkloadPlacementGroupRef current) {
            this.current = current;
            return this;
        }

        /**
         * The {@code pending} property.
         *
         * @param pending the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pending(WorkloadPlacementGroupRef pending) {
            this.pending = JsonField.ofNullable(pending);
            return this;
        }

        /**
         * The organization may no longer aim at the current group (its grant was revoked, D4). The
         * workload keeps running and healing; a new workload cannot be placed there.
         *
         * @param revoked the value
         * @return this builder
         */
        public Builder revoked(Boolean revoked) {
            this.revoked = revoked;
            return this;
        }

        /**
         * The {@code spread} property.
         *
         * @param spread the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder spread(WorkloadSpreadView spread) {
            this.spread = JsonField.ofNullable(spread);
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
         * The {@code WorkloadPlacementView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkloadPlacementView build() {
            Utils.checkRequired(current, "current");
            Utils.checkRequired(revoked, "revoked");
            return new WorkloadPlacementView(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkloadPlacementView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkloadPlacementView fromJson(String json) {
        return Utils.parse(json, WorkloadPlacementView.class);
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

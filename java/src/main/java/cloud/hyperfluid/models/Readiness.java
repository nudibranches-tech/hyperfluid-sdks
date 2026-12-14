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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Whether a Change can be put in use now, and why not.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Readiness {
    @JsonProperty("blockers")
    private List<String> blockers;

    @JsonProperty("can_put_in_use")
    private Boolean canPutInUse;

    @JsonProperty("checks")
    private Coverage checks;

    @JsonProperty("evaluation")
    private RulesEvaluation evaluation;

    @JsonProperty("gate")
    private RuleGate gate;

    @JsonProperty("needs")
    private List<String> needs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Readiness() {}

    private Readiness(Builder builder) {
        this.blockers = Utils.copyList(builder.blockers);
        this.canPutInUse = builder.canPutInUse;
        this.checks = builder.checks;
        this.evaluation = builder.evaluation;
        this.gate = builder.gate;
        this.needs = Utils.copyList(builder.needs);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Readiness}.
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
        builder.blockers = Utils.mutableList(blockers);
        builder.canPutInUse = canPutInUse;
        builder.checks = checks;
        builder.evaluation = evaluation;
        builder.gate = gate;
        builder.needs = Utils.mutableList(needs);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What stops it: <code>not_in_review</code>, <code>approvals_pending</code>, <code>
     * build_missing</code>, a failing invariant...
     *
     * @return the value, never null
     */
    public List<String> blockers() {
        return Utils.required(blockers, "blockers");
    }

    /**
     * Apply (or Ship) would be accepted now.
     *
     * @return the value, never null
     */
    public Boolean canPutInUse() {
        return Utils.required(canPutInUse, "can_put_in_use");
    }

    /**
     * The {@code checks} property.
     *
     * @return the value, never null
     */
    public Coverage checks() {
        return Utils.required(checks, "checks");
    }

    /**
     * The {@code evaluation} property.
     *
     * @return the value, never null
     */
    public RulesEvaluation evaluation() {
        return Utils.required(evaluation, "evaluation");
    }

    /**
     * The {@code gate} property.
     *
     * @return the value, never null
     */
    public RuleGate gate() {
        return Utils.required(gate, "gate");
    }

    /**
     * The approvals still missing, as the requester reads them ("Needs the administrators: Apps
     * reachable from outside the organization are checked by the administrators.").
     *
     * @return the value, never null
     */
    public List<String> needs() {
        return Utils.required(needs, "needs");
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
        Readiness that = (Readiness) o;
        return Objects.equals(blockers, that.blockers)
                && Objects.equals(canPutInUse, that.canPutInUse)
                && Objects.equals(checks, that.checks)
                && Objects.equals(evaluation, that.evaluation)
                && Objects.equals(gate, that.gate)
                && Objects.equals(needs, that.needs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                blockers, canPutInUse, checks, evaluation, gate, needs, additionalProperties);
    }

    @Override
    public String toString() {
        return "Readiness{"
                + "blockers="
                + blockers
                + ", canPutInUse="
                + canPutInUse
                + ", checks="
                + checks
                + ", evaluation="
                + evaluation
                + ", gate="
                + gate
                + ", needs="
                + needs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Readiness}. */
    public static final class Builder {
        private List<String> blockers;
        private Boolean canPutInUse;
        private Coverage checks;
        private RulesEvaluation evaluation;
        private RuleGate gate;
        private List<String> needs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What stops it: <code>not_in_review</code>, <code>approvals_pending</code>, <code>
         * build_missing</code>, a failing invariant...
         *
         * @param blockers the value
         * @return this builder
         */
        public Builder blockers(List<String> blockers) {
            this.blockers = Utils.mutableList(blockers);
            return this;
        }

        /**
         * Adds an item to {@code blockers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBlockersItem(String item) {
            if (this.blockers == null) {
                this.blockers = new ArrayList<>();
            }
            this.blockers.add(item);
            return this;
        }

        /**
         * Apply (or Ship) would be accepted now.
         *
         * @param canPutInUse the value
         * @return this builder
         */
        public Builder canPutInUse(Boolean canPutInUse) {
            this.canPutInUse = canPutInUse;
            return this;
        }

        /**
         * The {@code checks} property.
         *
         * @param checks the value
         * @return this builder
         */
        public Builder checks(Coverage checks) {
            this.checks = checks;
            return this;
        }

        /**
         * The {@code evaluation} property.
         *
         * @param evaluation the value
         * @return this builder
         */
        public Builder evaluation(RulesEvaluation evaluation) {
            this.evaluation = evaluation;
            return this;
        }

        /**
         * The {@code gate} property.
         *
         * @param gate the value
         * @return this builder
         */
        public Builder gate(RuleGate gate) {
            this.gate = gate;
            return this;
        }

        /**
         * The approvals still missing, as the requester reads them ("Needs the administrators: Apps
         * reachable from outside the organization are checked by the administrators.").
         *
         * @param needs the value
         * @return this builder
         */
        public Builder needs(List<String> needs) {
            this.needs = Utils.mutableList(needs);
            return this;
        }

        /**
         * Adds an item to {@code needs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNeedsItem(String item) {
            if (this.needs == null) {
                this.needs = new ArrayList<>();
            }
            this.needs.add(item);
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
         * The {@code Readiness}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Readiness build() {
            Utils.checkRequired(blockers, "blockers");
            Utils.checkRequired(canPutInUse, "can_put_in_use");
            Utils.checkRequired(checks, "checks");
            Utils.checkRequired(evaluation, "evaluation");
            Utils.checkRequired(gate, "gate");
            Utils.checkRequired(needs, "needs");
            return new Readiness(this);
        }
    }

    /**
     * Parse {@code json} as {@code Readiness}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Readiness fromJson(String json) {
        return Utils.parse(json, Readiness.class);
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

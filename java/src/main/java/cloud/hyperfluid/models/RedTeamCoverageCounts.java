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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamCoverageCounts {
    @JsonProperty("blocked")
    private Integer blocked;

    @JsonProperty("candidate")
    private Integer candidate;

    @JsonProperty("covered")
    private Integer covered;

    @JsonProperty("deferred")
    private Integer deferred;

    @JsonProperty("in_progress")
    private Integer inProgress;

    @JsonProperty("not_applicable")
    private Integer notApplicable;

    @JsonProperty("out_of_scope")
    private Integer outOfScope;

    @JsonProperty("planned")
    private Integer planned;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamCoverageCounts() {}

    private RedTeamCoverageCounts(Builder builder) {
        this.blocked = builder.blocked;
        this.candidate = builder.candidate;
        this.covered = builder.covered;
        this.deferred = builder.deferred;
        this.inProgress = builder.inProgress;
        this.notApplicable = builder.notApplicable;
        this.outOfScope = builder.outOfScope;
        this.planned = builder.planned;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamCoverageCounts}.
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
        builder.blocked = blocked;
        builder.candidate = candidate;
        builder.covered = covered;
        builder.deferred = deferred;
        builder.inProgress = inProgress;
        builder.notApplicable = notApplicable;
        builder.outOfScope = outOfScope;
        builder.planned = planned;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code blocked} property.
     *
     * @return the value, never null
     */
    public Integer blocked() {
        return Utils.required(blocked, "blocked");
    }

    /**
     * The {@code candidate} property.
     *
     * @return the value, never null
     */
    public Integer candidate() {
        return Utils.required(candidate, "candidate");
    }

    /**
     * The {@code covered} property.
     *
     * @return the value, never null
     */
    public Integer covered() {
        return Utils.required(covered, "covered");
    }

    /**
     * The {@code deferred} property.
     *
     * @return the value, never null
     */
    public Integer deferred() {
        return Utils.required(deferred, "deferred");
    }

    /**
     * The {@code in_progress} property.
     *
     * @return the value, never null
     */
    public Integer inProgress() {
        return Utils.required(inProgress, "in_progress");
    }

    /**
     * The {@code not_applicable} property.
     *
     * @return the value, never null
     */
    public Integer notApplicable() {
        return Utils.required(notApplicable, "not_applicable");
    }

    /**
     * The {@code out_of_scope} property.
     *
     * @return the value, never null
     */
    public Integer outOfScope() {
        return Utils.required(outOfScope, "out_of_scope");
    }

    /**
     * The {@code planned} property.
     *
     * @return the value, never null
     */
    public Integer planned() {
        return Utils.required(planned, "planned");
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
        RedTeamCoverageCounts that = (RedTeamCoverageCounts) o;
        return Objects.equals(blocked, that.blocked)
                && Objects.equals(candidate, that.candidate)
                && Objects.equals(covered, that.covered)
                && Objects.equals(deferred, that.deferred)
                && Objects.equals(inProgress, that.inProgress)
                && Objects.equals(notApplicable, that.notApplicable)
                && Objects.equals(outOfScope, that.outOfScope)
                && Objects.equals(planned, that.planned)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                blocked,
                candidate,
                covered,
                deferred,
                inProgress,
                notApplicable,
                outOfScope,
                planned,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamCoverageCounts{"
                + "blocked="
                + blocked
                + ", candidate="
                + candidate
                + ", covered="
                + covered
                + ", deferred="
                + deferred
                + ", inProgress="
                + inProgress
                + ", notApplicable="
                + notApplicable
                + ", outOfScope="
                + outOfScope
                + ", planned="
                + planned
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamCoverageCounts}. */
    public static final class Builder {
        private Integer blocked;
        private Integer candidate;
        private Integer covered;
        private Integer deferred;
        private Integer inProgress;
        private Integer notApplicable;
        private Integer outOfScope;
        private Integer planned;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code blocked} property.
         *
         * @param blocked the value
         * @return this builder
         */
        public Builder blocked(Integer blocked) {
            this.blocked = blocked;
            return this;
        }

        /**
         * The {@code candidate} property.
         *
         * @param candidate the value
         * @return this builder
         */
        public Builder candidate(Integer candidate) {
            this.candidate = candidate;
            return this;
        }

        /**
         * The {@code covered} property.
         *
         * @param covered the value
         * @return this builder
         */
        public Builder covered(Integer covered) {
            this.covered = covered;
            return this;
        }

        /**
         * The {@code deferred} property.
         *
         * @param deferred the value
         * @return this builder
         */
        public Builder deferred(Integer deferred) {
            this.deferred = deferred;
            return this;
        }

        /**
         * The {@code in_progress} property.
         *
         * @param inProgress the value
         * @return this builder
         */
        public Builder inProgress(Integer inProgress) {
            this.inProgress = inProgress;
            return this;
        }

        /**
         * The {@code not_applicable} property.
         *
         * @param notApplicable the value
         * @return this builder
         */
        public Builder notApplicable(Integer notApplicable) {
            this.notApplicable = notApplicable;
            return this;
        }

        /**
         * The {@code out_of_scope} property.
         *
         * @param outOfScope the value
         * @return this builder
         */
        public Builder outOfScope(Integer outOfScope) {
            this.outOfScope = outOfScope;
            return this;
        }

        /**
         * The {@code planned} property.
         *
         * @param planned the value
         * @return this builder
         */
        public Builder planned(Integer planned) {
            this.planned = planned;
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
         * The {@code RedTeamCoverageCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamCoverageCounts build() {
            Utils.checkRequired(blocked, "blocked");
            Utils.checkRequired(candidate, "candidate");
            Utils.checkRequired(covered, "covered");
            Utils.checkRequired(deferred, "deferred");
            Utils.checkRequired(inProgress, "in_progress");
            Utils.checkRequired(notApplicable, "not_applicable");
            Utils.checkRequired(outOfScope, "out_of_scope");
            Utils.checkRequired(planned, "planned");
            return new RedTeamCoverageCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamCoverageCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamCoverageCounts fromJson(String json) {
        return Utils.parse(json, RedTeamCoverageCounts.class);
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

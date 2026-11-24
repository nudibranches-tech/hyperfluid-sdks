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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamFindingConfirmedVariant {
    @JsonProperty("conditions")
    private List<RedTeamCondition> conditions;

    @JsonProperty("confidence")
    private ConfidenceAssessment confidence;

    @JsonProperty("description")
    private String description;

    @JsonProperty("evidence")
    private List<EvidenceItem> evidence;

    @JsonProperty("execution")
    private Execution execution;

    @JsonProperty("fingerprint")
    private String fingerprint;

    @JsonProperty("intended_behavior")
    private String intendedBehavior;

    @JsonProperty("remediation")
    private Remediation remediation;

    @JsonProperty("root_cause")
    private String rootCause;

    @JsonProperty("severity")
    private SeverityAssessment severity;

    @JsonProperty("title")
    private String title;

    @JsonProperty("trace")
    private List<TraceStep> trace;

    @JsonProperty("verdict")
    private String verdict = "confirmed";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamFindingConfirmedVariant() {}

    private RedTeamFindingConfirmedVariant(Builder builder) {
        this.conditions = Utils.copyList(builder.conditions);
        this.confidence = builder.confidence;
        this.description = builder.description;
        this.evidence = Utils.copyList(builder.evidence);
        this.execution = builder.execution;
        this.fingerprint = builder.fingerprint;
        this.intendedBehavior = builder.intendedBehavior;
        this.remediation = builder.remediation;
        this.rootCause = builder.rootCause;
        this.severity = builder.severity;
        this.title = builder.title;
        this.trace = Utils.copyList(builder.trace);
        this.verdict = builder.verdict;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamFindingConfirmedVariant}.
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
        builder.conditions = Utils.mutableList(conditions);
        builder.confidence = confidence;
        builder.description = description;
        builder.evidence = Utils.mutableList(evidence);
        builder.execution = execution;
        builder.fingerprint = fingerprint;
        builder.intendedBehavior = intendedBehavior;
        builder.remediation = remediation;
        builder.rootCause = rootCause;
        builder.severity = severity;
        builder.title = title;
        builder.trace = Utils.mutableList(trace);
        builder.verdict = verdict;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code conditions} property.
     *
     * @return the value, never null
     */
    public List<RedTeamCondition> conditions() {
        return Utils.required(conditions, "conditions");
    }

    /**
     * The {@code confidence} property.
     *
     * @return the value, never null
     */
    public ConfidenceAssessment confidence() {
        return Utils.required(confidence, "confidence");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code evidence} property.
     *
     * @return the value, never null
     */
    public List<EvidenceItem> evidence() {
        return Utils.required(evidence, "evidence");
    }

    /**
     * The {@code execution} property.
     *
     * @return the value, never null
     */
    public Execution execution() {
        return Utils.required(execution, "execution");
    }

    /**
     * The {@code fingerprint} property.
     *
     * @return the value, never null
     */
    public String fingerprint() {
        return Utils.required(fingerprint, "fingerprint");
    }

    /**
     * The {@code intended_behavior} property.
     *
     * @return the value, never null
     */
    public String intendedBehavior() {
        return Utils.required(intendedBehavior, "intended_behavior");
    }

    /**
     * The {@code remediation} property.
     *
     * @return the value, never null
     */
    public Remediation remediation() {
        return Utils.required(remediation, "remediation");
    }

    /**
     * The {@code root_cause} property.
     *
     * @return the value, never null
     */
    public String rootCause() {
        return Utils.required(rootCause, "root_cause");
    }

    /**
     * The {@code severity} property.
     *
     * @return the value, never null
     */
    public SeverityAssessment severity() {
        return Utils.required(severity, "severity");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code trace} property.
     *
     * @return the value, never null
     */
    public List<TraceStep> trace() {
        return Utils.required(trace, "trace");
    }

    /**
     * The {@code verdict} property.
     *
     * @return the value, never null
     */
    public String verdict() {
        return Utils.required(verdict, "verdict");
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
        RedTeamFindingConfirmedVariant that = (RedTeamFindingConfirmedVariant) o;
        return Objects.equals(conditions, that.conditions)
                && Objects.equals(confidence, that.confidence)
                && Objects.equals(description, that.description)
                && Objects.equals(evidence, that.evidence)
                && Objects.equals(execution, that.execution)
                && Objects.equals(fingerprint, that.fingerprint)
                && Objects.equals(intendedBehavior, that.intendedBehavior)
                && Objects.equals(remediation, that.remediation)
                && Objects.equals(rootCause, that.rootCause)
                && Objects.equals(severity, that.severity)
                && Objects.equals(title, that.title)
                && Objects.equals(trace, that.trace)
                && Objects.equals(verdict, that.verdict)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                conditions,
                confidence,
                description,
                evidence,
                execution,
                fingerprint,
                intendedBehavior,
                remediation,
                rootCause,
                severity,
                title,
                trace,
                verdict,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamFindingConfirmedVariant{"
                + "conditions="
                + conditions
                + ", confidence="
                + confidence
                + ", description="
                + description
                + ", evidence="
                + evidence
                + ", execution="
                + execution
                + ", fingerprint="
                + fingerprint
                + ", intendedBehavior="
                + intendedBehavior
                + ", remediation="
                + remediation
                + ", rootCause="
                + rootCause
                + ", severity="
                + severity
                + ", title="
                + title
                + ", trace="
                + trace
                + ", verdict="
                + verdict
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamFindingConfirmedVariant}. */
    public static final class Builder {
        private List<RedTeamCondition> conditions;
        private ConfidenceAssessment confidence;
        private String description;
        private List<EvidenceItem> evidence;
        private Execution execution;
        private String fingerprint;
        private String intendedBehavior;
        private Remediation remediation;
        private String rootCause;
        private SeverityAssessment severity;
        private String title;
        private List<TraceStep> trace;
        private String verdict = "confirmed";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code conditions} property.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(List<RedTeamCondition> conditions) {
            this.conditions = Utils.mutableList(conditions);
            return this;
        }

        /**
         * Adds an item to {@code conditions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConditionsItem(RedTeamCondition item) {
            if (this.conditions == null) {
                this.conditions = new ArrayList<>();
            }
            this.conditions.add(item);
            return this;
        }

        /**
         * The {@code confidence} property.
         *
         * @param confidence the value
         * @return this builder
         */
        public Builder confidence(ConfidenceAssessment confidence) {
            this.confidence = confidence;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code evidence} property.
         *
         * @param evidence the value
         * @return this builder
         */
        public Builder evidence(List<EvidenceItem> evidence) {
            this.evidence = Utils.mutableList(evidence);
            return this;
        }

        /**
         * Adds an item to {@code evidence}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEvidenceItem(EvidenceItem item) {
            if (this.evidence == null) {
                this.evidence = new ArrayList<>();
            }
            this.evidence.add(item);
            return this;
        }

        /**
         * The {@code execution} property.
         *
         * @param execution the value
         * @return this builder
         */
        public Builder execution(Execution execution) {
            this.execution = execution;
            return this;
        }

        /**
         * The {@code fingerprint} property.
         *
         * @param fingerprint the value
         * @return this builder
         */
        public Builder fingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
            return this;
        }

        /**
         * The {@code intended_behavior} property.
         *
         * @param intendedBehavior the value
         * @return this builder
         */
        public Builder intendedBehavior(String intendedBehavior) {
            this.intendedBehavior = intendedBehavior;
            return this;
        }

        /**
         * The {@code remediation} property.
         *
         * @param remediation the value
         * @return this builder
         */
        public Builder remediation(Remediation remediation) {
            this.remediation = remediation;
            return this;
        }

        /**
         * The {@code root_cause} property.
         *
         * @param rootCause the value
         * @return this builder
         */
        public Builder rootCause(String rootCause) {
            this.rootCause = rootCause;
            return this;
        }

        /**
         * The {@code severity} property.
         *
         * @param severity the value
         * @return this builder
         */
        public Builder severity(SeverityAssessment severity) {
            this.severity = severity;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code trace} property.
         *
         * @param trace the value
         * @return this builder
         */
        public Builder trace(List<TraceStep> trace) {
            this.trace = Utils.mutableList(trace);
            return this;
        }

        /**
         * Adds an item to {@code trace}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTraceItem(TraceStep item) {
            if (this.trace == null) {
                this.trace = new ArrayList<>();
            }
            this.trace.add(item);
            return this;
        }

        /**
         * The {@code verdict} property.
         *
         * @param verdict the value
         * @return this builder
         */
        public Builder verdict(String verdict) {
            this.verdict = verdict;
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
         * The {@code RedTeamFindingConfirmedVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamFindingConfirmedVariant build() {
            Utils.checkRequired(conditions, "conditions");
            Utils.checkRequired(confidence, "confidence");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(evidence, "evidence");
            Utils.checkRequired(execution, "execution");
            Utils.checkRequired(fingerprint, "fingerprint");
            Utils.checkRequired(intendedBehavior, "intended_behavior");
            Utils.checkRequired(remediation, "remediation");
            Utils.checkRequired(rootCause, "root_cause");
            Utils.checkRequired(severity, "severity");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(trace, "trace");
            Utils.checkRequired(verdict, "verdict");
            return new RedTeamFindingConfirmedVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamFindingConfirmedVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamFindingConfirmedVariant fromJson(String json) {
        return Utils.parse(json, RedTeamFindingConfirmedVariant.class);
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

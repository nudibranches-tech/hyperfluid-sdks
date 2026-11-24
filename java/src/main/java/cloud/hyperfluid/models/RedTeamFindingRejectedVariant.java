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
public final class RedTeamFindingRejectedVariant {
    @JsonProperty("claimed_root_cause")
    private String claimedRootCause;

    @JsonProperty("description")
    private String description;

    @JsonProperty("evidence")
    private List<EvidenceItem> evidence;

    @JsonProperty("fingerprint")
    private String fingerprint;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("title")
    private String title;

    @JsonProperty("trace")
    private List<TraceStep> trace;

    @JsonProperty("verdict")
    private String verdict = "rejected";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamFindingRejectedVariant() {}

    private RedTeamFindingRejectedVariant(Builder builder) {
        this.claimedRootCause = builder.claimedRootCause;
        this.description = builder.description;
        this.evidence = Utils.copyList(builder.evidence);
        this.fingerprint = builder.fingerprint;
        this.reason = builder.reason;
        this.title = builder.title;
        this.trace = Utils.copyList(builder.trace);
        this.verdict = builder.verdict;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamFindingRejectedVariant}.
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
        builder.claimedRootCause = claimedRootCause;
        builder.description = description;
        builder.evidence = Utils.mutableList(evidence);
        builder.fingerprint = fingerprint;
        builder.reason = reason;
        builder.title = title;
        builder.trace = Utils.mutableList(trace);
        builder.verdict = verdict;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code claimed_root_cause} property.
     *
     * @return the value, never null
     */
    public String claimedRootCause() {
        return Utils.required(claimedRootCause, "claimed_root_cause");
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
     * The {@code fingerprint} property.
     *
     * @return the value, never null
     */
    public String fingerprint() {
        return Utils.required(fingerprint, "fingerprint");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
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
        RedTeamFindingRejectedVariant that = (RedTeamFindingRejectedVariant) o;
        return Objects.equals(claimedRootCause, that.claimedRootCause)
                && Objects.equals(description, that.description)
                && Objects.equals(evidence, that.evidence)
                && Objects.equals(fingerprint, that.fingerprint)
                && Objects.equals(reason, that.reason)
                && Objects.equals(title, that.title)
                && Objects.equals(trace, that.trace)
                && Objects.equals(verdict, that.verdict)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                claimedRootCause,
                description,
                evidence,
                fingerprint,
                reason,
                title,
                trace,
                verdict,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamFindingRejectedVariant{"
                + "claimedRootCause="
                + claimedRootCause
                + ", description="
                + description
                + ", evidence="
                + evidence
                + ", fingerprint="
                + fingerprint
                + ", reason="
                + reason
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

    /** Builds {@link RedTeamFindingRejectedVariant}. */
    public static final class Builder {
        private String claimedRootCause;
        private String description;
        private List<EvidenceItem> evidence;
        private String fingerprint;
        private String reason;
        private String title;
        private List<TraceStep> trace;
        private String verdict = "rejected";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code claimed_root_cause} property.
         *
         * @param claimedRootCause the value
         * @return this builder
         */
        public Builder claimedRootCause(String claimedRootCause) {
            this.claimedRootCause = claimedRootCause;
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
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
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
         * The {@code RedTeamFindingRejectedVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamFindingRejectedVariant build() {
            Utils.checkRequired(claimedRootCause, "claimed_root_cause");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(evidence, "evidence");
            Utils.checkRequired(fingerprint, "fingerprint");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(trace, "trace");
            Utils.checkRequired(verdict, "verdict");
            return new RedTeamFindingRejectedVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamFindingRejectedVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamFindingRejectedVariant fromJson(String json) {
        return Utils.parse(json, RedTeamFindingRejectedVariant.class);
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

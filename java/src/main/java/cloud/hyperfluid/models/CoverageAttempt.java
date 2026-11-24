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
public final class CoverageAttempt {
    @JsonProperty("agent_id")
    private String agentId;

    @JsonProperty("local_checks")
    private List<LocalCheck> localChecks;

    @JsonProperty("reassignment_reason")
    private String reassignmentReason;

    @JsonProperty("result_fingerprints")
    private List<String> resultFingerprints;

    @JsonProperty("reviewed_paths")
    private List<String> reviewedPaths;

    @JsonProperty("status")
    private AttemptStatus status;

    @JsonProperty("unresolved")
    private List<String> unresolved;

    @JsonProperty("wave")
    private Integer wave;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CoverageAttempt() {}

    private CoverageAttempt(Builder builder) {
        this.agentId = builder.agentId;
        this.localChecks = Utils.copyList(builder.localChecks);
        this.reassignmentReason = builder.reassignmentReason;
        this.resultFingerprints = Utils.copyList(builder.resultFingerprints);
        this.reviewedPaths = Utils.copyList(builder.reviewedPaths);
        this.status = builder.status;
        this.unresolved = Utils.copyList(builder.unresolved);
        this.wave = builder.wave;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CoverageAttempt}.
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
        builder.agentId = agentId;
        builder.localChecks = Utils.mutableList(localChecks);
        builder.reassignmentReason = reassignmentReason;
        builder.resultFingerprints = Utils.mutableList(resultFingerprints);
        builder.reviewedPaths = Utils.mutableList(reviewedPaths);
        builder.status = status;
        builder.unresolved = Utils.mutableList(unresolved);
        builder.wave = wave;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code agent_id} property.
     *
     * @return the value, never null
     */
    public String agentId() {
        return Utils.required(agentId, "agent_id");
    }

    /**
     * The {@code local_checks} property.
     *
     * @return the value, never null
     */
    public List<LocalCheck> localChecks() {
        return Utils.required(localChecks, "local_checks");
    }

    /**
     * The {@code reassignment_reason} property.
     *
     * @return the value, never null
     */
    public String reassignmentReason() {
        return Utils.required(reassignmentReason, "reassignment_reason");
    }

    /**
     * The {@code result_fingerprints} property.
     *
     * @return the value, never null
     */
    public List<String> resultFingerprints() {
        return Utils.required(resultFingerprints, "result_fingerprints");
    }

    /**
     * The {@code reviewed_paths} property.
     *
     * @return the value, never null
     */
    public List<String> reviewedPaths() {
        return Utils.required(reviewedPaths, "reviewed_paths");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public AttemptStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code unresolved} property.
     *
     * @return the value, never null
     */
    public List<String> unresolved() {
        return Utils.required(unresolved, "unresolved");
    }

    /**
     * The {@code wave} property.
     *
     * @return the value, never null
     */
    public Integer wave() {
        return Utils.required(wave, "wave");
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
        CoverageAttempt that = (CoverageAttempt) o;
        return Objects.equals(agentId, that.agentId)
                && Objects.equals(localChecks, that.localChecks)
                && Objects.equals(reassignmentReason, that.reassignmentReason)
                && Objects.equals(resultFingerprints, that.resultFingerprints)
                && Objects.equals(reviewedPaths, that.reviewedPaths)
                && Objects.equals(status, that.status)
                && Objects.equals(unresolved, that.unresolved)
                && Objects.equals(wave, that.wave)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agentId,
                localChecks,
                reassignmentReason,
                resultFingerprints,
                reviewedPaths,
                status,
                unresolved,
                wave,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CoverageAttempt{"
                + "agentId="
                + agentId
                + ", localChecks="
                + localChecks
                + ", reassignmentReason="
                + reassignmentReason
                + ", resultFingerprints="
                + resultFingerprints
                + ", reviewedPaths="
                + reviewedPaths
                + ", status="
                + status
                + ", unresolved="
                + unresolved
                + ", wave="
                + wave
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CoverageAttempt}. */
    public static final class Builder {
        private String agentId;
        private List<LocalCheck> localChecks;
        private String reassignmentReason;
        private List<String> resultFingerprints;
        private List<String> reviewedPaths;
        private AttemptStatus status;
        private List<String> unresolved;
        private Integer wave;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code agent_id} property.
         *
         * @param agentId the value
         * @return this builder
         */
        public Builder agentId(String agentId) {
            this.agentId = agentId;
            return this;
        }

        /**
         * The {@code local_checks} property.
         *
         * @param localChecks the value
         * @return this builder
         */
        public Builder localChecks(List<LocalCheck> localChecks) {
            this.localChecks = Utils.mutableList(localChecks);
            return this;
        }

        /**
         * Adds an item to {@code local_checks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLocalChecksItem(LocalCheck item) {
            if (this.localChecks == null) {
                this.localChecks = new ArrayList<>();
            }
            this.localChecks.add(item);
            return this;
        }

        /**
         * The {@code reassignment_reason} property.
         *
         * @param reassignmentReason the value
         * @return this builder
         */
        public Builder reassignmentReason(String reassignmentReason) {
            this.reassignmentReason = reassignmentReason;
            return this;
        }

        /**
         * The {@code result_fingerprints} property.
         *
         * @param resultFingerprints the value
         * @return this builder
         */
        public Builder resultFingerprints(List<String> resultFingerprints) {
            this.resultFingerprints = Utils.mutableList(resultFingerprints);
            return this;
        }

        /**
         * Adds an item to {@code result_fingerprints}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResultFingerprintsItem(String item) {
            if (this.resultFingerprints == null) {
                this.resultFingerprints = new ArrayList<>();
            }
            this.resultFingerprints.add(item);
            return this;
        }

        /**
         * The {@code reviewed_paths} property.
         *
         * @param reviewedPaths the value
         * @return this builder
         */
        public Builder reviewedPaths(List<String> reviewedPaths) {
            this.reviewedPaths = Utils.mutableList(reviewedPaths);
            return this;
        }

        /**
         * Adds an item to {@code reviewed_paths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addReviewedPathsItem(String item) {
            if (this.reviewedPaths == null) {
                this.reviewedPaths = new ArrayList<>();
            }
            this.reviewedPaths.add(item);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(AttemptStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code unresolved} property.
         *
         * @param unresolved the value
         * @return this builder
         */
        public Builder unresolved(List<String> unresolved) {
            this.unresolved = Utils.mutableList(unresolved);
            return this;
        }

        /**
         * Adds an item to {@code unresolved}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUnresolvedItem(String item) {
            if (this.unresolved == null) {
                this.unresolved = new ArrayList<>();
            }
            this.unresolved.add(item);
            return this;
        }

        /**
         * The {@code wave} property.
         *
         * @param wave the value
         * @return this builder
         */
        public Builder wave(Integer wave) {
            this.wave = wave;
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
         * The {@code CoverageAttempt}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CoverageAttempt build() {
            Utils.checkRequired(agentId, "agent_id");
            Utils.checkRequired(localChecks, "local_checks");
            Utils.checkRequired(reassignmentReason, "reassignment_reason");
            Utils.checkRequired(resultFingerprints, "result_fingerprints");
            Utils.checkRequired(reviewedPaths, "reviewed_paths");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(unresolved, "unresolved");
            Utils.checkRequired(wave, "wave");
            return new CoverageAttempt(this);
        }
    }

    /**
     * Parse {@code json} as {@code CoverageAttempt}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CoverageAttempt fromJson(String json) {
        return Utils.parse(json, CoverageAttempt.class);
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

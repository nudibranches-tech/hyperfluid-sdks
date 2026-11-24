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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CoverageUnit {
    @JsonProperty("agent_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> agentId = JsonField.missing();

    @JsonProperty("attack_class")
    private String attackClass;

    @JsonProperty("attempts")
    private List<CoverageAttempt> attempts;

    @JsonProperty("boundary")
    private String boundary;

    @JsonProperty("canonical_refs")
    private CanonicalRefs canonicalRefs;

    @JsonProperty("coverage_id")
    private String coverageId;

    @JsonProperty("excluded_blocks")
    private List<ExcludedBlock> excludedBlocks;

    @JsonProperty("hardening")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> hardening = JsonField.missing();

    @JsonProperty("lifecycle")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lifecycle = JsonField.missing();

    @JsonProperty("local_checks")
    private List<LocalCheck> localChecks;

    @JsonProperty("ordinary_attack_class_block")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ordinaryAttackClassBlock = JsonField.missing();

    @JsonProperty("prior_status")
    private PriorStatus priorStatus;

    @JsonProperty("result_fingerprints")
    private List<String> resultFingerprints;

    @JsonProperty("reviewed_paths")
    private List<String> reviewedPaths;

    @JsonProperty("selected_companion_blocks")
    private List<String> selectedCompanionBlocks;

    @JsonProperty("starting_paths")
    private List<String> startingPaths;

    @JsonProperty("status")
    private CoverageStatus status;

    @JsonProperty("subsystem")
    private String subsystem;

    @JsonProperty("surface")
    private String surface;

    @JsonProperty("unresolved")
    private List<String> unresolved;

    @JsonProperty("wave")
    private Integer wave;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CoverageUnit() {}

    private CoverageUnit(Builder builder) {
        this.agentId = builder.agentId;
        this.attackClass = builder.attackClass;
        this.attempts = Utils.copyList(builder.attempts);
        this.boundary = builder.boundary;
        this.canonicalRefs = builder.canonicalRefs;
        this.coverageId = builder.coverageId;
        this.excludedBlocks = Utils.copyList(builder.excludedBlocks);
        this.hardening = builder.hardening.map(Utils::copyList);
        this.lifecycle = builder.lifecycle;
        this.localChecks = Utils.copyList(builder.localChecks);
        this.ordinaryAttackClassBlock = builder.ordinaryAttackClassBlock;
        this.priorStatus = builder.priorStatus;
        this.resultFingerprints = Utils.copyList(builder.resultFingerprints);
        this.reviewedPaths = Utils.copyList(builder.reviewedPaths);
        this.selectedCompanionBlocks = Utils.copyList(builder.selectedCompanionBlocks);
        this.startingPaths = Utils.copyList(builder.startingPaths);
        this.status = builder.status;
        this.subsystem = builder.subsystem;
        this.surface = builder.surface;
        this.unresolved = Utils.copyList(builder.unresolved);
        this.wave = builder.wave;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CoverageUnit}.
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
        builder.attackClass = attackClass;
        builder.attempts = Utils.mutableList(attempts);
        builder.boundary = boundary;
        builder.canonicalRefs = canonicalRefs;
        builder.coverageId = coverageId;
        builder.excludedBlocks = Utils.mutableList(excludedBlocks);
        builder.hardening = hardening.map(Utils::mutableList);
        builder.lifecycle = lifecycle;
        builder.localChecks = Utils.mutableList(localChecks);
        builder.ordinaryAttackClassBlock = ordinaryAttackClassBlock;
        builder.priorStatus = priorStatus;
        builder.resultFingerprints = Utils.mutableList(resultFingerprints);
        builder.reviewedPaths = Utils.mutableList(reviewedPaths);
        builder.selectedCompanionBlocks = Utils.mutableList(selectedCompanionBlocks);
        builder.startingPaths = Utils.mutableList(startingPaths);
        builder.status = status;
        builder.subsystem = subsystem;
        builder.surface = surface;
        builder.unresolved = Utils.mutableList(unresolved);
        builder.wave = wave;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Required, <code>null</code> when unassigned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> agentId() {
        return agentId.asOptional();
    }

    /**
     * The {@code attack_class} property.
     *
     * @return the value, never null
     */
    public String attackClass() {
        return Utils.required(attackClass, "attack_class");
    }

    /**
     * The {@code attempts} property.
     *
     * @return the value, never null
     */
    public List<CoverageAttempt> attempts() {
        return Utils.required(attempts, "attempts");
    }

    /**
     * The {@code boundary} property.
     *
     * @return the value, never null
     */
    public String boundary() {
        return Utils.required(boundary, "boundary");
    }

    /**
     * The {@code canonical_refs} property.
     *
     * @return the value, never null
     */
    public CanonicalRefs canonicalRefs() {
        return Utils.required(canonicalRefs, "canonical_refs");
    }

    /**
     * The {@code coverage_id} property.
     *
     * @return the value, never null
     */
    public String coverageId() {
        return Utils.required(coverageId, "coverage_id");
    }

    /**
     * The {@code excluded_blocks} property.
     *
     * @return the value, never null
     */
    public List<ExcludedBlock> excludedBlocks() {
        return Utils.required(excludedBlocks, "excluded_blocks");
    }

    /**
     * The parent's bookkeeping of hunter hardening notes (<code>HUNTING.md</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> hardening() {
        return hardening.asOptional();
    }

    /**
     * The {@code lifecycle} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lifecycle() {
        return lifecycle.asOptional();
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
     * Required, <code>null</code> when no ordinary block applies.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ordinaryAttackClassBlock() {
        return ordinaryAttackClassBlock.asOptional();
    }

    /**
     * The {@code prior_status} property.
     *
     * @return the value, never null
     */
    public PriorStatus priorStatus() {
        return Utils.required(priorStatus, "prior_status");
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
     * The {@code selected_companion_blocks} property.
     *
     * @return the value, never null
     */
    public List<String> selectedCompanionBlocks() {
        return Utils.required(selectedCompanionBlocks, "selected_companion_blocks");
    }

    /**
     * The {@code starting_paths} property.
     *
     * @return the value, never null
     */
    public List<String> startingPaths() {
        return Utils.required(startingPaths, "starting_paths");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public CoverageStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code subsystem} property.
     *
     * @return the value, never null
     */
    public String subsystem() {
        return Utils.required(subsystem, "subsystem");
    }

    /**
     * The {@code surface} property.
     *
     * @return the value, never null
     */
    public String surface() {
        return Utils.required(surface, "surface");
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
        CoverageUnit that = (CoverageUnit) o;
        return Objects.equals(agentId, that.agentId)
                && Objects.equals(attackClass, that.attackClass)
                && Objects.equals(attempts, that.attempts)
                && Objects.equals(boundary, that.boundary)
                && Objects.equals(canonicalRefs, that.canonicalRefs)
                && Objects.equals(coverageId, that.coverageId)
                && Objects.equals(excludedBlocks, that.excludedBlocks)
                && Objects.equals(hardening, that.hardening)
                && Objects.equals(lifecycle, that.lifecycle)
                && Objects.equals(localChecks, that.localChecks)
                && Objects.equals(ordinaryAttackClassBlock, that.ordinaryAttackClassBlock)
                && Objects.equals(priorStatus, that.priorStatus)
                && Objects.equals(resultFingerprints, that.resultFingerprints)
                && Objects.equals(reviewedPaths, that.reviewedPaths)
                && Objects.equals(selectedCompanionBlocks, that.selectedCompanionBlocks)
                && Objects.equals(startingPaths, that.startingPaths)
                && Objects.equals(status, that.status)
                && Objects.equals(subsystem, that.subsystem)
                && Objects.equals(surface, that.surface)
                && Objects.equals(unresolved, that.unresolved)
                && Objects.equals(wave, that.wave)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agentId,
                attackClass,
                attempts,
                boundary,
                canonicalRefs,
                coverageId,
                excludedBlocks,
                hardening,
                lifecycle,
                localChecks,
                ordinaryAttackClassBlock,
                priorStatus,
                resultFingerprints,
                reviewedPaths,
                selectedCompanionBlocks,
                startingPaths,
                status,
                subsystem,
                surface,
                unresolved,
                wave,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CoverageUnit{"
                + "agentId="
                + agentId
                + ", attackClass="
                + attackClass
                + ", attempts="
                + attempts
                + ", boundary="
                + boundary
                + ", canonicalRefs="
                + canonicalRefs
                + ", coverageId="
                + coverageId
                + ", excludedBlocks="
                + excludedBlocks
                + ", hardening="
                + hardening
                + ", lifecycle="
                + lifecycle
                + ", localChecks="
                + localChecks
                + ", ordinaryAttackClassBlock="
                + ordinaryAttackClassBlock
                + ", priorStatus="
                + priorStatus
                + ", resultFingerprints="
                + resultFingerprints
                + ", reviewedPaths="
                + reviewedPaths
                + ", selectedCompanionBlocks="
                + selectedCompanionBlocks
                + ", startingPaths="
                + startingPaths
                + ", status="
                + status
                + ", subsystem="
                + subsystem
                + ", surface="
                + surface
                + ", unresolved="
                + unresolved
                + ", wave="
                + wave
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CoverageUnit}. */
    public static final class Builder {
        private JsonField<String> agentId = JsonField.missing();
        private String attackClass;
        private List<CoverageAttempt> attempts;
        private String boundary;
        private CanonicalRefs canonicalRefs;
        private String coverageId;
        private List<ExcludedBlock> excludedBlocks;
        private JsonField<List<String>> hardening = JsonField.missing();
        private JsonField<String> lifecycle = JsonField.missing();
        private List<LocalCheck> localChecks;
        private JsonField<String> ordinaryAttackClassBlock = JsonField.missing();
        private PriorStatus priorStatus;
        private List<String> resultFingerprints;
        private List<String> reviewedPaths;
        private List<String> selectedCompanionBlocks;
        private List<String> startingPaths;
        private CoverageStatus status;
        private String subsystem;
        private String surface;
        private List<String> unresolved;
        private Integer wave;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Required, <code>null</code> when unassigned.
         *
         * @param agentId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agentId(String agentId) {
            this.agentId = JsonField.ofNullable(agentId);
            return this;
        }

        /**
         * The {@code attack_class} property.
         *
         * @param attackClass the value
         * @return this builder
         */
        public Builder attackClass(String attackClass) {
            this.attackClass = attackClass;
            return this;
        }

        /**
         * The {@code attempts} property.
         *
         * @param attempts the value
         * @return this builder
         */
        public Builder attempts(List<CoverageAttempt> attempts) {
            this.attempts = Utils.mutableList(attempts);
            return this;
        }

        /**
         * Adds an item to {@code attempts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttemptsItem(CoverageAttempt item) {
            if (this.attempts == null) {
                this.attempts = new ArrayList<>();
            }
            this.attempts.add(item);
            return this;
        }

        /**
         * The {@code boundary} property.
         *
         * @param boundary the value
         * @return this builder
         */
        public Builder boundary(String boundary) {
            this.boundary = boundary;
            return this;
        }

        /**
         * The {@code canonical_refs} property.
         *
         * @param canonicalRefs the value
         * @return this builder
         */
        public Builder canonicalRefs(CanonicalRefs canonicalRefs) {
            this.canonicalRefs = canonicalRefs;
            return this;
        }

        /**
         * The {@code coverage_id} property.
         *
         * @param coverageId the value
         * @return this builder
         */
        public Builder coverageId(String coverageId) {
            this.coverageId = coverageId;
            return this;
        }

        /**
         * The {@code excluded_blocks} property.
         *
         * @param excludedBlocks the value
         * @return this builder
         */
        public Builder excludedBlocks(List<ExcludedBlock> excludedBlocks) {
            this.excludedBlocks = Utils.mutableList(excludedBlocks);
            return this;
        }

        /**
         * Adds an item to {@code excluded_blocks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExcludedBlocksItem(ExcludedBlock item) {
            if (this.excludedBlocks == null) {
                this.excludedBlocks = new ArrayList<>();
            }
            this.excludedBlocks.add(item);
            return this;
        }

        /**
         * The parent's bookkeeping of hunter hardening notes (<code>HUNTING.md</code>).
         *
         * @param hardening the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hardening(List<String> hardening) {
            this.hardening = JsonField.ofNullable(Utils.mutableList(hardening));
            return this;
        }

        /**
         * Adds an item to {@code hardening}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHardeningItem(String item) {
            List<String> items = this.hardening.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.hardening = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code lifecycle} property.
         *
         * @param lifecycle the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lifecycle(String lifecycle) {
            this.lifecycle = JsonField.ofNullable(lifecycle);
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
         * Required, <code>null</code> when no ordinary block applies.
         *
         * @param ordinaryAttackClassBlock the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ordinaryAttackClassBlock(String ordinaryAttackClassBlock) {
            this.ordinaryAttackClassBlock = JsonField.ofNullable(ordinaryAttackClassBlock);
            return this;
        }

        /**
         * The {@code prior_status} property.
         *
         * @param priorStatus the value
         * @return this builder
         */
        public Builder priorStatus(PriorStatus priorStatus) {
            this.priorStatus = priorStatus;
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
         * The {@code selected_companion_blocks} property.
         *
         * @param selectedCompanionBlocks the value
         * @return this builder
         */
        public Builder selectedCompanionBlocks(List<String> selectedCompanionBlocks) {
            this.selectedCompanionBlocks = Utils.mutableList(selectedCompanionBlocks);
            return this;
        }

        /**
         * Adds an item to {@code selected_companion_blocks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSelectedCompanionBlocksItem(String item) {
            if (this.selectedCompanionBlocks == null) {
                this.selectedCompanionBlocks = new ArrayList<>();
            }
            this.selectedCompanionBlocks.add(item);
            return this;
        }

        /**
         * The {@code starting_paths} property.
         *
         * @param startingPaths the value
         * @return this builder
         */
        public Builder startingPaths(List<String> startingPaths) {
            this.startingPaths = Utils.mutableList(startingPaths);
            return this;
        }

        /**
         * Adds an item to {@code starting_paths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStartingPathsItem(String item) {
            if (this.startingPaths == null) {
                this.startingPaths = new ArrayList<>();
            }
            this.startingPaths.add(item);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(CoverageStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code subsystem} property.
         *
         * @param subsystem the value
         * @return this builder
         */
        public Builder subsystem(String subsystem) {
            this.subsystem = subsystem;
            return this;
        }

        /**
         * The {@code surface} property.
         *
         * @param surface the value
         * @return this builder
         */
        public Builder surface(String surface) {
            this.surface = surface;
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
         * The {@code CoverageUnit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CoverageUnit build() {
            Utils.checkRequired(attackClass, "attack_class");
            Utils.checkRequired(attempts, "attempts");
            Utils.checkRequired(boundary, "boundary");
            Utils.checkRequired(canonicalRefs, "canonical_refs");
            Utils.checkRequired(coverageId, "coverage_id");
            Utils.checkRequired(excludedBlocks, "excluded_blocks");
            Utils.checkRequired(localChecks, "local_checks");
            Utils.checkRequired(priorStatus, "prior_status");
            Utils.checkRequired(resultFingerprints, "result_fingerprints");
            Utils.checkRequired(reviewedPaths, "reviewed_paths");
            Utils.checkRequired(selectedCompanionBlocks, "selected_companion_blocks");
            Utils.checkRequired(startingPaths, "starting_paths");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(subsystem, "subsystem");
            Utils.checkRequired(surface, "surface");
            Utils.checkRequired(unresolved, "unresolved");
            Utils.checkRequired(wave, "wave");
            return new CoverageUnit(this);
        }
    }

    /**
     * Parse {@code json} as {@code CoverageUnit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CoverageUnit fromJson(String json) {
        return Utils.parse(json, CoverageUnit.class);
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

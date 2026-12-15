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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReleaseView {
    @JsonProperty("build_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> buildId = JsonField.missing();

    @JsonProperty("changes")
    private List<CarriedChange> changes;

    @JsonProperty("check_plans")
    private List<CheckPlan> checkPlans;

    @JsonProperty("checks")
    private List<GeneratedFile> checks;

    @JsonProperty("contributors")
    private List<UUID> contributors;

    @JsonProperty("digests")
    private Map<String, String> digests;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("examples")
    private List<String> examples;

    @JsonProperty("infra_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> infraHash = JsonField.missing();

    @JsonProperty("next")
    private YggNextAction next;

    @JsonProperty("notes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseNotes> notes = JsonField.missing();

    @JsonProperty("pins")
    private List<PinLedgerRow> pins;

    @JsonProperty("release")
    private ReleaseSummary release;

    @JsonProperty("runtime")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Runtime> runtime = JsonField.missing();

    @JsonProperty("runtimes")
    private Map<String, Runtime> runtimes;

    @JsonProperty("sign_off")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SignOffView> signOff = JsonField.missing();

    @JsonProperty("unreviewed_commits")
    private List<CommitRange> unreviewedCommits;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReleaseView() {}

    private ReleaseView(Builder builder) {
        this.buildId = builder.buildId;
        this.changes = Utils.copyList(builder.changes);
        this.checkPlans = Utils.copyList(builder.checkPlans);
        this.checks = Utils.copyList(builder.checks);
        this.contributors = Utils.copyList(builder.contributors);
        this.digests = Utils.copyMap(builder.digests);
        this.error = builder.error;
        this.examples = Utils.copyList(builder.examples);
        this.infraHash = builder.infraHash;
        this.next = builder.next;
        this.notes = builder.notes;
        this.pins = Utils.copyList(builder.pins);
        this.release = builder.release;
        this.runtime = builder.runtime;
        this.runtimes = Utils.copyMap(builder.runtimes);
        this.signOff = builder.signOff;
        this.unreviewedCommits = Utils.copyList(builder.unreviewedCommits);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReleaseView}.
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
        builder.buildId = buildId;
        builder.changes = Utils.mutableList(changes);
        builder.checkPlans = Utils.mutableList(checkPlans);
        builder.checks = Utils.mutableList(checks);
        builder.contributors = Utils.mutableList(contributors);
        builder.digests = Utils.mutableMap(digests);
        builder.error = error;
        builder.examples = Utils.mutableList(examples);
        builder.infraHash = infraHash;
        builder.next = next;
        builder.notes = notes;
        builder.pins = Utils.mutableList(pins);
        builder.release = release;
        builder.runtime = runtime;
        builder.runtimes = Utils.mutableMap(runtimes);
        builder.signOff = signOff;
        builder.unreviewedCommits = Utils.mutableList(unreviewedCommits);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> buildId() {
        return buildId.asOptional();
    }

    /**
     * The {@code changes} property.
     *
     * @return the value, never null
     */
    public List<CarriedChange> changes() {
        return Utils.required(changes, "changes");
    }

    /**
     * The check the release carries for each of <code>examples</code>: written from the Example at
     * release time, or why it could not be.
     *
     * @return the value, never null
     */
    public List<CheckPlan> checkPlans() {
        return Utils.required(checkPlans, "check_plans");
    }

    /**
     * The {@code checks} property.
     *
     * @return the value, never null
     */
    public List<GeneratedFile> checks() {
        return Utils.required(checks, "checks");
    }

    /**
     * The person who made the release, and everyone who wrote a Change it carries.
     *
     * @return the value, never null
     */
    public List<UUID> contributors() {
        return Utils.required(contributors, "contributors");
    }

    /**
     * The {@code digests} property.
     *
     * @return the value, never null
     */
    public Map<String, String> digests() {
        return Utils.required(digests, "digests");
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The Examples of the Spec version the release is made of, by id: what its checks and its
     * sign-off answer for.
     *
     * @return the value, never null
     */
    public List<String> examples() {
        return Utils.required(examples, "examples");
    }

    /**
     * The hash of the Production infrastructure plan.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> infraHash() {
        return infraHash.asOptional();
    }

    /**
     * The {@code next} property.
     *
     * @return the value, never null
     */
    public YggNextAction next() {
        return Utils.required(next, "next");
    }

    /**
     * The {@code notes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseNotes> notes() {
        return notes.asOptional();
    }

    /**
     * Every pin that put the release on an environment or took it off one, the oldest first.
     *
     * @return the value, never null
     */
    public List<PinLedgerRow> pins() {
        return Utils.required(pins, "pins");
    }

    /**
     * The {@code release} property.
     *
     * @return the value, never null
     */
    public ReleaseSummary release() {
        return Utils.required(release, "release");
    }

    /**
     * The {@code runtime} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Runtime> runtime() {
        return runtime.asOptional();
    }

    /**
     * One runtime per part.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Runtime>> runtimes() {
        return Optional.ofNullable(runtimes);
    }

    /**
     * The {@code sign_off} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SignOffView> signOff() {
        return signOff.asOptional();
    }

    /**
     * Stretches of <code>main</code> no Change carried: listed at the Production pin, refused under
     * Organisation (<code>unreviewed_commits</code>), recorded under Solo.
     *
     * @return the value, never null
     */
    public List<CommitRange> unreviewedCommits() {
        return Utils.required(unreviewedCommits, "unreviewed_commits");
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
        ReleaseView that = (ReleaseView) o;
        return Objects.equals(buildId, that.buildId)
                && Objects.equals(changes, that.changes)
                && Objects.equals(checkPlans, that.checkPlans)
                && Objects.equals(checks, that.checks)
                && Objects.equals(contributors, that.contributors)
                && Objects.equals(digests, that.digests)
                && Objects.equals(error, that.error)
                && Objects.equals(examples, that.examples)
                && Objects.equals(infraHash, that.infraHash)
                && Objects.equals(next, that.next)
                && Objects.equals(notes, that.notes)
                && Objects.equals(pins, that.pins)
                && Objects.equals(release, that.release)
                && Objects.equals(runtime, that.runtime)
                && Objects.equals(runtimes, that.runtimes)
                && Objects.equals(signOff, that.signOff)
                && Objects.equals(unreviewedCommits, that.unreviewedCommits)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                buildId,
                changes,
                checkPlans,
                checks,
                contributors,
                digests,
                error,
                examples,
                infraHash,
                next,
                notes,
                pins,
                release,
                runtime,
                runtimes,
                signOff,
                unreviewedCommits,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ReleaseView{"
                + "buildId="
                + buildId
                + ", changes="
                + changes
                + ", checkPlans="
                + checkPlans
                + ", checks="
                + checks
                + ", contributors="
                + contributors
                + ", digests="
                + digests
                + ", error="
                + error
                + ", examples="
                + examples
                + ", infraHash="
                + infraHash
                + ", next="
                + next
                + ", notes="
                + notes
                + ", pins="
                + pins
                + ", release="
                + release
                + ", runtime="
                + runtime
                + ", runtimes="
                + runtimes
                + ", signOff="
                + signOff
                + ", unreviewedCommits="
                + unreviewedCommits
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReleaseView}. */
    public static final class Builder {
        private JsonField<UUID> buildId = JsonField.missing();
        private List<CarriedChange> changes;
        private List<CheckPlan> checkPlans;
        private List<GeneratedFile> checks;
        private List<UUID> contributors;
        private Map<String, String> digests;
        private JsonField<String> error = JsonField.missing();
        private List<String> examples;
        private JsonField<String> infraHash = JsonField.missing();
        private YggNextAction next;
        private JsonField<ReleaseNotes> notes = JsonField.missing();
        private List<PinLedgerRow> pins;
        private ReleaseSummary release;
        private JsonField<Runtime> runtime = JsonField.missing();
        private Map<String, Runtime> runtimes;
        private JsonField<SignOffView> signOff = JsonField.missing();
        private List<CommitRange> unreviewedCommits;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build_id} property.
         *
         * @param buildId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder buildId(UUID buildId) {
            this.buildId = JsonField.ofNullable(buildId);
            return this;
        }

        /**
         * The {@code changes} property.
         *
         * @param changes the value
         * @return this builder
         */
        public Builder changes(List<CarriedChange> changes) {
            this.changes = Utils.mutableList(changes);
            return this;
        }

        /**
         * Adds an item to {@code changes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChangesItem(CarriedChange item) {
            if (this.changes == null) {
                this.changes = new ArrayList<>();
            }
            this.changes.add(item);
            return this;
        }

        /**
         * The check the release carries for each of <code>examples</code>: written from the Example
         * at release time, or why it could not be.
         *
         * @param checkPlans the value
         * @return this builder
         */
        public Builder checkPlans(List<CheckPlan> checkPlans) {
            this.checkPlans = Utils.mutableList(checkPlans);
            return this;
        }

        /**
         * Adds an item to {@code check_plans}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCheckPlansItem(CheckPlan item) {
            if (this.checkPlans == null) {
                this.checkPlans = new ArrayList<>();
            }
            this.checkPlans.add(item);
            return this;
        }

        /**
         * The {@code checks} property.
         *
         * @param checks the value
         * @return this builder
         */
        public Builder checks(List<GeneratedFile> checks) {
            this.checks = Utils.mutableList(checks);
            return this;
        }

        /**
         * Adds an item to {@code checks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChecksItem(GeneratedFile item) {
            if (this.checks == null) {
                this.checks = new ArrayList<>();
            }
            this.checks.add(item);
            return this;
        }

        /**
         * The person who made the release, and everyone who wrote a Change it carries.
         *
         * @param contributors the value
         * @return this builder
         */
        public Builder contributors(List<UUID> contributors) {
            this.contributors = Utils.mutableList(contributors);
            return this;
        }

        /**
         * Adds an item to {@code contributors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContributorsItem(UUID item) {
            if (this.contributors == null) {
                this.contributors = new ArrayList<>();
            }
            this.contributors.add(item);
            return this;
        }

        /**
         * The {@code digests} property.
         *
         * @param digests the value
         * @return this builder
         */
        public Builder digests(Map<String, String> digests) {
            this.digests = Utils.mutableMap(digests);
            return this;
        }

        /**
         * Puts an entry in {@code digests}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDigestsItem(String key, String item) {
            if (this.digests == null) {
                this.digests = new LinkedHashMap<>();
            }
            this.digests.put(key, item);
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The Examples of the Spec version the release is made of, by id: what its checks and its
         * sign-off answer for.
         *
         * @param examples the value
         * @return this builder
         */
        public Builder examples(List<String> examples) {
            this.examples = Utils.mutableList(examples);
            return this;
        }

        /**
         * Adds an item to {@code examples}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExamplesItem(String item) {
            if (this.examples == null) {
                this.examples = new ArrayList<>();
            }
            this.examples.add(item);
            return this;
        }

        /**
         * The hash of the Production infrastructure plan.
         *
         * @param infraHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder infraHash(String infraHash) {
            this.infraHash = JsonField.ofNullable(infraHash);
            return this;
        }

        /**
         * The {@code next} property.
         *
         * @param next the value
         * @return this builder
         */
        public Builder next(YggNextAction next) {
            this.next = next;
            return this;
        }

        /**
         * The {@code notes} property.
         *
         * @param notes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notes(ReleaseNotes notes) {
            this.notes = JsonField.ofNullable(notes);
            return this;
        }

        /**
         * Every pin that put the release on an environment or took it off one, the oldest first.
         *
         * @param pins the value
         * @return this builder
         */
        public Builder pins(List<PinLedgerRow> pins) {
            this.pins = Utils.mutableList(pins);
            return this;
        }

        /**
         * Adds an item to {@code pins}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPinsItem(PinLedgerRow item) {
            if (this.pins == null) {
                this.pins = new ArrayList<>();
            }
            this.pins.add(item);
            return this;
        }

        /**
         * The {@code release} property.
         *
         * @param release the value
         * @return this builder
         */
        public Builder release(ReleaseSummary release) {
            this.release = release;
            return this;
        }

        /**
         * The {@code runtime} property.
         *
         * @param runtime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runtime(Runtime runtime) {
            this.runtime = JsonField.ofNullable(runtime);
            return this;
        }

        /**
         * One runtime per part.
         *
         * @param runtimes the value
         * @return this builder
         */
        public Builder runtimes(Map<String, Runtime> runtimes) {
            this.runtimes = Utils.mutableMap(runtimes);
            return this;
        }

        /**
         * Puts an entry in {@code runtimes}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putRuntimesItem(String key, Runtime item) {
            if (this.runtimes == null) {
                this.runtimes = new LinkedHashMap<>();
            }
            this.runtimes.put(key, item);
            return this;
        }

        /**
         * The {@code sign_off} property.
         *
         * @param signOff the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder signOff(SignOffView signOff) {
            this.signOff = JsonField.ofNullable(signOff);
            return this;
        }

        /**
         * Stretches of <code>main</code> no Change carried: listed at the Production pin, refused
         * under Organisation (<code>unreviewed_commits</code>), recorded under Solo.
         *
         * @param unreviewedCommits the value
         * @return this builder
         */
        public Builder unreviewedCommits(List<CommitRange> unreviewedCommits) {
            this.unreviewedCommits = Utils.mutableList(unreviewedCommits);
            return this;
        }

        /**
         * Adds an item to {@code unreviewed_commits}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUnreviewedCommitsItem(CommitRange item) {
            if (this.unreviewedCommits == null) {
                this.unreviewedCommits = new ArrayList<>();
            }
            this.unreviewedCommits.add(item);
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
         * The {@code ReleaseView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReleaseView build() {
            Utils.checkRequired(changes, "changes");
            Utils.checkRequired(checkPlans, "check_plans");
            Utils.checkRequired(checks, "checks");
            Utils.checkRequired(contributors, "contributors");
            Utils.checkRequired(digests, "digests");
            Utils.checkRequired(examples, "examples");
            Utils.checkRequired(next, "next");
            Utils.checkRequired(pins, "pins");
            Utils.checkRequired(release, "release");
            Utils.checkRequired(unreviewedCommits, "unreviewed_commits");
            return new ReleaseView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReleaseView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ReleaseView fromJson(String json) {
        return Utils.parse(json, ReleaseView.class);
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

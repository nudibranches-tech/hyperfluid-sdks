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
public final class ChangeView {
    @JsonProperty("also")
    private List<YggNextAction> also;

    @JsonProperty("apply")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ApplyView> apply = JsonField.missing();

    @JsonProperty("approvals")
    private List<YggApprovalView> approvals;

    @JsonProperty("behind")
    private Boolean behind;

    @JsonProperty("blockers")
    private List<String> blockers;

    @JsonProperty("build")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BuildView> build_ = JsonField.missing();

    @JsonProperty("can_approve")
    private List<Approvable> canApprove;

    @JsonProperty("can_merge")
    private Boolean canMerge;

    @JsonProperty("change")
    private Change change;

    @JsonProperty("code_fingerprint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> codeFingerprint = JsonField.missing();

    @JsonProperty("deltas")
    private List<ItemDelta> deltas;

    @JsonProperty("events")
    private List<ChangeEventView> events;

    @JsonProperty("files")
    private List<SpecFile> files;

    @JsonProperty("issues")
    private List<String> issues;

    @JsonProperty("live_in")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseRef> liveIn = JsonField.missing();

    @JsonProperty("next")
    private YggNextAction next;

    @JsonProperty("plan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlanView> plan = JsonField.missing();

    @JsonProperty("pr_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prUrl = JsonField.missing();

    @JsonProperty("preview")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PreviewView> preview = JsonField.missing();

    @JsonProperty("proposal")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ProposalView> proposal = JsonField.missing();

    @JsonProperty("release")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseSummary> release = JsonField.missing();

    @JsonProperty("runs")
    private List<RunView> runs;

    @JsonProperty("scope")
    private PlanScope scope;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangeView() {}

    private ChangeView(Builder builder) {
        this.also = Utils.copyList(builder.also);
        this.apply = builder.apply;
        this.approvals = Utils.copyList(builder.approvals);
        this.behind = builder.behind;
        this.blockers = Utils.copyList(builder.blockers);
        this.build_ = builder.build_;
        this.canApprove = Utils.copyList(builder.canApprove);
        this.canMerge = builder.canMerge;
        this.change = builder.change;
        this.codeFingerprint = builder.codeFingerprint;
        this.deltas = Utils.copyList(builder.deltas);
        this.events = Utils.copyList(builder.events);
        this.files = Utils.copyList(builder.files);
        this.issues = Utils.copyList(builder.issues);
        this.liveIn = builder.liveIn;
        this.next = builder.next;
        this.plan = builder.plan;
        this.prUrl = builder.prUrl;
        this.preview = builder.preview;
        this.proposal = builder.proposal;
        this.release = builder.release;
        this.runs = Utils.copyList(builder.runs);
        this.scope = builder.scope;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangeView}.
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
        builder.also = Utils.mutableList(also);
        builder.apply = apply;
        builder.approvals = Utils.mutableList(approvals);
        builder.behind = behind;
        builder.blockers = Utils.mutableList(blockers);
        builder.build_ = build_;
        builder.canApprove = Utils.mutableList(canApprove);
        builder.canMerge = canMerge;
        builder.change = change;
        builder.codeFingerprint = codeFingerprint;
        builder.deltas = Utils.mutableList(deltas);
        builder.events = Utils.mutableList(events);
        builder.files = Utils.mutableList(files);
        builder.issues = Utils.mutableList(issues);
        builder.liveIn = liveIn;
        builder.next = next;
        builder.plan = plan;
        builder.prUrl = prUrl;
        builder.preview = preview;
        builder.proposal = proposal;
        builder.release = release;
        builder.runs = Utils.mutableList(runs);
        builder.scope = scope;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Other roles' open work that can go on in parallel (S5).
     *
     * @return the value, never null
     */
    public List<YggNextAction> also() {
        return Utils.required(also, "also");
    }

    /**
     * The {@code apply} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ApplyView> apply() {
        return apply.asOptional();
    }

    /**
     * The {@code approvals} property.
     *
     * @return the value, never null
     */
    public List<YggApprovalView> approvals() {
        return Utils.required(approvals, "approvals");
    }

    /**
     * <code>main</code> has commits the branch lacks: bring the Change up to date before it merges.
     *
     * @return the value, never null
     */
    public Boolean behind() {
        return Utils.required(behind, "behind");
    }

    /**
     * What stops putting the version in use now, as <code>GET …/readiness</code> lists it: <code>
     * not_in_review</code>, <code>approvals_pending</code> and who must agree, <code>build_missing
     * </code>, <code>invariant_failed: I3</code>… Empty once Apply (or Ship) would be accepted, and
     * for an applied or closed Change.
     *
     * @return the value, never null
     */
    public List<String> blockers() {
        return Utils.required(blockers, "blockers");
    }

    /**
     * The {@code build} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BuildView> build_() {
        return build_.asOptional();
    }

    /**
     * The {@code can_approve} property.
     *
     * @return the value, never null
     */
    public List<Approvable> canApprove() {
        return Utils.required(canApprove, "can_approve");
    }

    /**
     * What the Change itself holds for Apply to be offered: its Plan, its Spec and its invariants
     * (the approvals among them), whatever its Build.
     *
     * @return the value, never null
     */
    public Boolean canMerge() {
        return Utils.required(canMerge, "can_merge");
    }

    /**
     * The {@code change} property.
     *
     * @return the value, never null
     */
    public Change change() {
        return Utils.required(change, "change");
    }

    /**
     * The Change's code fingerprint (ADR-0060 D13.4), part of what a rule approval binds to; <code>
     * None</code> once the Change is applied or closed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> codeFingerprint() {
        return codeFingerprint.asOptional();
    }

    /**
     * What the Change adds, modifies and removes in the Spec, by item.
     *
     * @return the value, never null
     */
    public List<ItemDelta> deltas() {
        return Utils.required(deltas, "deltas");
    }

    /**
     * What happened to the Change, the oldest first (its activity, read-only): who did what, the
     * platform's steps and the AI's on behalf of a person.
     *
     * @return the value, never null
     */
    public List<ChangeEventView> events() {
        return Utils.required(events, "events");
    }

    /**
     * The Spec files at the head of the branch.
     *
     * @return the value, never null
     */
    public List<SpecFile> files() {
        return Utils.required(files, "files");
    }

    /**
     * Everything wrong in the Spec files of the branch.
     *
     * @return the value, never null
     */
    public List<String> issues() {
        return Utils.required(issues, "issues");
    }

    /**
     * The {@code live_in} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseRef> liveIn() {
        return liveIn.asOptional();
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
     * The {@code plan} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlanView> plan() {
        return plan.asOptional();
    }

    /**
     * The forge's page for the Change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prUrl() {
        return prUrl.asOptional();
    }

    /**
     * The {@code preview} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PreviewView> preview() {
        return preview.asOptional();
    }

    /**
     * The {@code proposal} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ProposalView> proposal() {
        return proposal.asOptional();
    }

    /**
     * The {@code release} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseSummary> release() {
        return release.asOptional();
    }

    /**
     * The Builder's runs, the newest first.
     *
     * @return the value, never null
     */
    public List<RunView> runs() {
        return Utils.required(runs, "runs");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public PlanScope scope() {
        return Utils.required(scope, "scope");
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
        ChangeView that = (ChangeView) o;
        return Objects.equals(also, that.also)
                && Objects.equals(apply, that.apply)
                && Objects.equals(approvals, that.approvals)
                && Objects.equals(behind, that.behind)
                && Objects.equals(blockers, that.blockers)
                && Objects.equals(build_, that.build_)
                && Objects.equals(canApprove, that.canApprove)
                && Objects.equals(canMerge, that.canMerge)
                && Objects.equals(change, that.change)
                && Objects.equals(codeFingerprint, that.codeFingerprint)
                && Objects.equals(deltas, that.deltas)
                && Objects.equals(events, that.events)
                && Objects.equals(files, that.files)
                && Objects.equals(issues, that.issues)
                && Objects.equals(liveIn, that.liveIn)
                && Objects.equals(next, that.next)
                && Objects.equals(plan, that.plan)
                && Objects.equals(prUrl, that.prUrl)
                && Objects.equals(preview, that.preview)
                && Objects.equals(proposal, that.proposal)
                && Objects.equals(release, that.release)
                && Objects.equals(runs, that.runs)
                && Objects.equals(scope, that.scope)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                also,
                apply,
                approvals,
                behind,
                blockers,
                build_,
                canApprove,
                canMerge,
                change,
                codeFingerprint,
                deltas,
                events,
                files,
                issues,
                liveIn,
                next,
                plan,
                prUrl,
                preview,
                proposal,
                release,
                runs,
                scope,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangeView{"
                + "also="
                + also
                + ", apply="
                + apply
                + ", approvals="
                + approvals
                + ", behind="
                + behind
                + ", blockers="
                + blockers
                + ", build_="
                + build_
                + ", canApprove="
                + canApprove
                + ", canMerge="
                + canMerge
                + ", change="
                + change
                + ", codeFingerprint="
                + codeFingerprint
                + ", deltas="
                + deltas
                + ", events="
                + events
                + ", files="
                + files
                + ", issues="
                + issues
                + ", liveIn="
                + liveIn
                + ", next="
                + next
                + ", plan="
                + plan
                + ", prUrl="
                + prUrl
                + ", preview="
                + preview
                + ", proposal="
                + proposal
                + ", release="
                + release
                + ", runs="
                + runs
                + ", scope="
                + scope
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangeView}. */
    public static final class Builder {
        private List<YggNextAction> also;
        private JsonField<ApplyView> apply = JsonField.missing();
        private List<YggApprovalView> approvals;
        private Boolean behind;
        private List<String> blockers;
        private JsonField<BuildView> build_ = JsonField.missing();
        private List<Approvable> canApprove;
        private Boolean canMerge;
        private Change change;
        private JsonField<String> codeFingerprint = JsonField.missing();
        private List<ItemDelta> deltas;
        private List<ChangeEventView> events;
        private List<SpecFile> files;
        private List<String> issues;
        private JsonField<ReleaseRef> liveIn = JsonField.missing();
        private YggNextAction next;
        private JsonField<PlanView> plan = JsonField.missing();
        private JsonField<String> prUrl = JsonField.missing();
        private JsonField<PreviewView> preview = JsonField.missing();
        private JsonField<ProposalView> proposal = JsonField.missing();
        private JsonField<ReleaseSummary> release = JsonField.missing();
        private List<RunView> runs;
        private PlanScope scope;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Other roles' open work that can go on in parallel (S5).
         *
         * @param also the value
         * @return this builder
         */
        public Builder also(List<YggNextAction> also) {
            this.also = Utils.mutableList(also);
            return this;
        }

        /**
         * Adds an item to {@code also}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAlsoItem(YggNextAction item) {
            if (this.also == null) {
                this.also = new ArrayList<>();
            }
            this.also.add(item);
            return this;
        }

        /**
         * The {@code apply} property.
         *
         * @param apply the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apply(ApplyView apply) {
            this.apply = JsonField.ofNullable(apply);
            return this;
        }

        /**
         * The {@code approvals} property.
         *
         * @param approvals the value
         * @return this builder
         */
        public Builder approvals(List<YggApprovalView> approvals) {
            this.approvals = Utils.mutableList(approvals);
            return this;
        }

        /**
         * Adds an item to {@code approvals}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addApprovalsItem(YggApprovalView item) {
            if (this.approvals == null) {
                this.approvals = new ArrayList<>();
            }
            this.approvals.add(item);
            return this;
        }

        /**
         * <code>main</code> has commits the branch lacks: bring the Change up to date before it
         * merges.
         *
         * @param behind the value
         * @return this builder
         */
        public Builder behind(Boolean behind) {
            this.behind = behind;
            return this;
        }

        /**
         * What stops putting the version in use now, as <code>GET …/readiness</code> lists it:
         * <code>not_in_review</code>, <code>approvals_pending</code> and who must agree, <code>
         * build_missing</code>, <code>invariant_failed: I3</code>… Empty once Apply (or Ship) would
         * be accepted, and for an applied or closed Change.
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
         * The {@code build} property.
         *
         * @param build_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder build_(BuildView build_) {
            this.build_ = JsonField.ofNullable(build_);
            return this;
        }

        /**
         * The {@code can_approve} property.
         *
         * @param canApprove the value
         * @return this builder
         */
        public Builder canApprove(List<Approvable> canApprove) {
            this.canApprove = Utils.mutableList(canApprove);
            return this;
        }

        /**
         * Adds an item to {@code can_approve}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCanApproveItem(Approvable item) {
            if (this.canApprove == null) {
                this.canApprove = new ArrayList<>();
            }
            this.canApprove.add(item);
            return this;
        }

        /**
         * What the Change itself holds for Apply to be offered: its Plan, its Spec and its
         * invariants (the approvals among them), whatever its Build.
         *
         * @param canMerge the value
         * @return this builder
         */
        public Builder canMerge(Boolean canMerge) {
            this.canMerge = canMerge;
            return this;
        }

        /**
         * The {@code change} property.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(Change change) {
            this.change = change;
            return this;
        }

        /**
         * The Change's code fingerprint (ADR-0060 D13.4), part of what a rule approval binds to;
         * <code>None</code> once the Change is applied or closed.
         *
         * @param codeFingerprint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder codeFingerprint(String codeFingerprint) {
            this.codeFingerprint = JsonField.ofNullable(codeFingerprint);
            return this;
        }

        /**
         * What the Change adds, modifies and removes in the Spec, by item.
         *
         * @param deltas the value
         * @return this builder
         */
        public Builder deltas(List<ItemDelta> deltas) {
            this.deltas = Utils.mutableList(deltas);
            return this;
        }

        /**
         * Adds an item to {@code deltas}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDeltasItem(ItemDelta item) {
            if (this.deltas == null) {
                this.deltas = new ArrayList<>();
            }
            this.deltas.add(item);
            return this;
        }

        /**
         * What happened to the Change, the oldest first (its activity, read-only): who did what,
         * the platform's steps and the AI's on behalf of a person.
         *
         * @param events the value
         * @return this builder
         */
        public Builder events(List<ChangeEventView> events) {
            this.events = Utils.mutableList(events);
            return this;
        }

        /**
         * Adds an item to {@code events}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEventsItem(ChangeEventView item) {
            if (this.events == null) {
                this.events = new ArrayList<>();
            }
            this.events.add(item);
            return this;
        }

        /**
         * The Spec files at the head of the branch.
         *
         * @param files the value
         * @return this builder
         */
        public Builder files(List<SpecFile> files) {
            this.files = Utils.mutableList(files);
            return this;
        }

        /**
         * Adds an item to {@code files}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFilesItem(SpecFile item) {
            if (this.files == null) {
                this.files = new ArrayList<>();
            }
            this.files.add(item);
            return this;
        }

        /**
         * Everything wrong in the Spec files of the branch.
         *
         * @param issues the value
         * @return this builder
         */
        public Builder issues(List<String> issues) {
            this.issues = Utils.mutableList(issues);
            return this;
        }

        /**
         * Adds an item to {@code issues}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIssuesItem(String item) {
            if (this.issues == null) {
                this.issues = new ArrayList<>();
            }
            this.issues.add(item);
            return this;
        }

        /**
         * The {@code live_in} property.
         *
         * @param liveIn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder liveIn(ReleaseRef liveIn) {
            this.liveIn = JsonField.ofNullable(liveIn);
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
         * The {@code plan} property.
         *
         * @param plan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plan(PlanView plan) {
            this.plan = JsonField.ofNullable(plan);
            return this;
        }

        /**
         * The forge's page for the Change.
         *
         * @param prUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prUrl(String prUrl) {
            this.prUrl = JsonField.ofNullable(prUrl);
            return this;
        }

        /**
         * The {@code preview} property.
         *
         * @param preview the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder preview(PreviewView preview) {
            this.preview = JsonField.ofNullable(preview);
            return this;
        }

        /**
         * The {@code proposal} property.
         *
         * @param proposal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder proposal(ProposalView proposal) {
            this.proposal = JsonField.ofNullable(proposal);
            return this;
        }

        /**
         * The {@code release} property.
         *
         * @param release the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder release(ReleaseSummary release) {
            this.release = JsonField.ofNullable(release);
            return this;
        }

        /**
         * The Builder's runs, the newest first.
         *
         * @param runs the value
         * @return this builder
         */
        public Builder runs(List<RunView> runs) {
            this.runs = Utils.mutableList(runs);
            return this;
        }

        /**
         * Adds an item to {@code runs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRunsItem(RunView item) {
            if (this.runs == null) {
                this.runs = new ArrayList<>();
            }
            this.runs.add(item);
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(PlanScope scope) {
            this.scope = scope;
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
         * The {@code ChangeView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangeView build() {
            Utils.checkRequired(also, "also");
            Utils.checkRequired(approvals, "approvals");
            Utils.checkRequired(behind, "behind");
            Utils.checkRequired(blockers, "blockers");
            Utils.checkRequired(canApprove, "can_approve");
            Utils.checkRequired(canMerge, "can_merge");
            Utils.checkRequired(change, "change");
            Utils.checkRequired(deltas, "deltas");
            Utils.checkRequired(events, "events");
            Utils.checkRequired(files, "files");
            Utils.checkRequired(issues, "issues");
            Utils.checkRequired(next, "next");
            Utils.checkRequired(runs, "runs");
            Utils.checkRequired(scope, "scope");
            return new ChangeView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangeView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChangeView fromJson(String json) {
        return Utils.parse(json, ChangeView.class);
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

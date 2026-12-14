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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The proposal of a Change, as the person reads it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProposalView {
    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("edits")
    private List<ProposedEditView> edits;

    @JsonProperty("from_run")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> fromRun = JsonField.missing();

    @JsonProperty("instruction")
    private String instruction;

    @JsonProperty("issues")
    private List<String> issues;

    @JsonProperty("kind")
    private ProposalKind kind;

    @JsonProperty("needs_choice")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NeedsChoice> needsChoice = JsonField.missing();

    @JsonProperty("on_behalf_of")
    private UUID onBehalfOf;

    @JsonProperty("summary")
    private String summary;

    @JsonProperty("upgrade")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UpgradeEdit> upgrade = JsonField.missing();

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProposalView() {}

    private ProposalView(Builder builder) {
        this.at = builder.at;
        this.edits = Utils.copyList(builder.edits);
        this.fromRun = builder.fromRun;
        this.instruction = builder.instruction;
        this.issues = Utils.copyList(builder.issues);
        this.kind = builder.kind;
        this.needsChoice = builder.needsChoice;
        this.onBehalfOf = builder.onBehalfOf;
        this.summary = builder.summary;
        this.upgrade = builder.upgrade;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProposalView}.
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
        builder.at = at;
        builder.edits = Utils.mutableList(edits);
        builder.fromRun = fromRun;
        builder.instruction = instruction;
        builder.issues = Utils.mutableList(issues);
        builder.kind = kind;
        builder.needsChoice = needsChoice;
        builder.onBehalfOf = onBehalfOf;
        builder.summary = summary;
        builder.upgrade = upgrade;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code edits} property.
     *
     * @return the value, never null
     */
    public List<ProposedEditView> edits() {
        return Utils.required(edits, "edits");
    }

    /**
     * The run whose gaps it proposes: no person asked for it, the Builder found what the Spec
     * lacked for that run's Tasks. Absent for an instruction's proposal.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> fromRun() {
        return fromRun.asOptional();
    }

    /**
     * The {@code instruction} property.
     *
     * @return the value, never null
     */
    public String instruction() {
        return Utils.required(instruction, "instruction");
    }

    /**
     * Why some edits no longer apply to the branch (it moved since they were drafted).
     *
     * @return the value, never null
     */
    public List<String> issues() {
        return Utils.required(issues, "issues");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ProposalKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code needs_choice} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NeedsChoice> needsChoice() {
        return needsChoice.asOptional();
    }

    /**
     * Drafted by the Builder on behalf of this person.
     *
     * @return the value, never null
     */
    public UUID onBehalfOf() {
        return Utils.required(onBehalfOf, "on_behalf_of");
    }

    /**
     * The Builder's sentence about its edits ("I propose…").
     *
     * @return the value, never null
     */
    public String summary() {
        return Utils.required(summary, "summary");
    }

    /**
     * The {@code upgrade} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UpgradeEdit> upgrade() {
        return upgrade.asOptional();
    }

    /**
     * Its edits and upgrade, in a word: sent back as <code>version</code> to keep the whole
     * proposal.
     *
     * @return the value, never null
     */
    public String version() {
        return Utils.required(version, "version");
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
        ProposalView that = (ProposalView) o;
        return Objects.equals(at, that.at)
                && Objects.equals(edits, that.edits)
                && Objects.equals(fromRun, that.fromRun)
                && Objects.equals(instruction, that.instruction)
                && Objects.equals(issues, that.issues)
                && Objects.equals(kind, that.kind)
                && Objects.equals(needsChoice, that.needsChoice)
                && Objects.equals(onBehalfOf, that.onBehalfOf)
                && Objects.equals(summary, that.summary)
                && Objects.equals(upgrade, that.upgrade)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                at,
                edits,
                fromRun,
                instruction,
                issues,
                kind,
                needsChoice,
                onBehalfOf,
                summary,
                upgrade,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ProposalView{"
                + "at="
                + at
                + ", edits="
                + edits
                + ", fromRun="
                + fromRun
                + ", instruction="
                + instruction
                + ", issues="
                + issues
                + ", kind="
                + kind
                + ", needsChoice="
                + needsChoice
                + ", onBehalfOf="
                + onBehalfOf
                + ", summary="
                + summary
                + ", upgrade="
                + upgrade
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProposalView}. */
    public static final class Builder {
        private OffsetDateTime at;
        private List<ProposedEditView> edits;
        private JsonField<UUID> fromRun = JsonField.missing();
        private String instruction;
        private List<String> issues;
        private ProposalKind kind;
        private JsonField<NeedsChoice> needsChoice = JsonField.missing();
        private UUID onBehalfOf;
        private String summary;
        private JsonField<UpgradeEdit> upgrade = JsonField.missing();
        private String version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code edits} property.
         *
         * @param edits the value
         * @return this builder
         */
        public Builder edits(List<ProposedEditView> edits) {
            this.edits = Utils.mutableList(edits);
            return this;
        }

        /**
         * Adds an item to {@code edits}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEditsItem(ProposedEditView item) {
            if (this.edits == null) {
                this.edits = new ArrayList<>();
            }
            this.edits.add(item);
            return this;
        }

        /**
         * The run whose gaps it proposes: no person asked for it, the Builder found what the Spec
         * lacked for that run's Tasks. Absent for an instruction's proposal.
         *
         * @param fromRun the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromRun(UUID fromRun) {
            this.fromRun = JsonField.ofNullable(fromRun);
            return this;
        }

        /**
         * The {@code instruction} property.
         *
         * @param instruction the value
         * @return this builder
         */
        public Builder instruction(String instruction) {
            this.instruction = instruction;
            return this;
        }

        /**
         * Why some edits no longer apply to the branch (it moved since they were drafted).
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ProposalKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code needs_choice} property.
         *
         * @param needsChoice the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder needsChoice(NeedsChoice needsChoice) {
            this.needsChoice = JsonField.ofNullable(needsChoice);
            return this;
        }

        /**
         * Drafted by the Builder on behalf of this person.
         *
         * @param onBehalfOf the value
         * @return this builder
         */
        public Builder onBehalfOf(UUID onBehalfOf) {
            this.onBehalfOf = onBehalfOf;
            return this;
        }

        /**
         * The Builder's sentence about its edits ("I propose…").
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * The {@code upgrade} property.
         *
         * @param upgrade the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder upgrade(UpgradeEdit upgrade) {
            this.upgrade = JsonField.ofNullable(upgrade);
            return this;
        }

        /**
         * Its edits and upgrade, in a word: sent back as <code>version</code> to keep the whole
         * proposal.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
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
         * The {@code ProposalView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProposalView build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(edits, "edits");
            Utils.checkRequired(instruction, "instruction");
            Utils.checkRequired(issues, "issues");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(onBehalfOf, "on_behalf_of");
            Utils.checkRequired(summary, "summary");
            Utils.checkRequired(version, "version");
            return new ProposalView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProposalView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProposalView fromJson(String json) {
        return Utils.parse(json, ProposalView.class);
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

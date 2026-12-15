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
 * The current Plan of a Change, with what the machine says about it now.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlanView {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> createdBy = JsonField.missing();

    @JsonProperty("doc")
    private PlanDoc doc;

    @JsonProperty("hash")
    private String hash;

    @JsonProperty("invariants")
    private List<InvariantResult> invariants;

    @JsonProperty("notes")
    private List<ReviewNote> notes;

    @JsonProperty("plan_id")
    private UUID planId;

    @JsonProperty("revision")
    private Integer revision;

    @JsonProperty("scope")
    private PlanScope scope;

    @JsonProperty("source")
    private PlanSource source;

    @JsonProperty("stale")
    private Boolean stale;

    @JsonProperty("tasks")
    private List<PlanTask> tasks;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlanView() {}

    private PlanView(Builder builder) {
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.doc = builder.doc;
        this.hash = builder.hash;
        this.invariants = Utils.copyList(builder.invariants);
        this.notes = Utils.copyList(builder.notes);
        this.planId = builder.planId;
        this.revision = builder.revision;
        this.scope = builder.scope;
        this.source = builder.source;
        this.stale = builder.stale;
        this.tasks = Utils.copyList(builder.tasks);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlanView}.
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
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.doc = doc;
        builder.hash = hash;
        builder.invariants = Utils.mutableList(invariants);
        builder.notes = Utils.mutableList(notes);
        builder.planId = planId;
        builder.revision = revision;
        builder.scope = scope;
        builder.source = source;
        builder.stale = stale;
        builder.tasks = Utils.mutableList(tasks);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code created_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> createdBy() {
        return createdBy.asOptional();
    }

    /**
     * The {@code doc} property.
     *
     * @return the value, never null
     */
    public PlanDoc doc() {
        return Utils.required(doc, "doc");
    }

    /**
     * The {@code hash} property.
     *
     * @return the value, never null
     */
    public String hash() {
        return Utils.required(hash, "hash");
    }

    /**
     * I1 to I9 as they stand now: approvals, the Spec and the Tree move after a Plan is made.
     *
     * @return the value, never null
     */
    public List<InvariantResult> invariants() {
        return Utils.required(invariants, "invariants");
    }

    /**
     * The {@code notes} property.
     *
     * @return the value, never null
     */
    public List<ReviewNote> notes() {
        return Utils.required(notes, "notes");
    }

    /**
     * The {@code plan_id} property.
     *
     * @return the value, never null
     */
    public UUID planId() {
        return Utils.required(planId, "plan_id");
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, never null
     */
    public Integer revision() {
        return Utils.required(revision, "revision");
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
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public PlanSource source() {
        return Utils.required(source, "source");
    }

    /**
     * What the Change and the Tree say no longer equals the Plan's derived parts: edit or generate
     * it again before it is approved.
     *
     * @return the value, never null
     */
    public Boolean stale() {
        return Utils.required(stale, "stale");
    }

    /**
     * The {@code tasks} property.
     *
     * @return the value, never null
     */
    public List<PlanTask> tasks() {
        return Utils.required(tasks, "tasks");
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
        PlanView that = (PlanView) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(doc, that.doc)
                && Objects.equals(hash, that.hash)
                && Objects.equals(invariants, that.invariants)
                && Objects.equals(notes, that.notes)
                && Objects.equals(planId, that.planId)
                && Objects.equals(revision, that.revision)
                && Objects.equals(scope, that.scope)
                && Objects.equals(source, that.source)
                && Objects.equals(stale, that.stale)
                && Objects.equals(tasks, that.tasks)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                createdBy,
                doc,
                hash,
                invariants,
                notes,
                planId,
                revision,
                scope,
                source,
                stale,
                tasks,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PlanView{"
                + "createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", doc="
                + doc
                + ", hash="
                + hash
                + ", invariants="
                + invariants
                + ", notes="
                + notes
                + ", planId="
                + planId
                + ", revision="
                + revision
                + ", scope="
                + scope
                + ", source="
                + source
                + ", stale="
                + stale
                + ", tasks="
                + tasks
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlanView}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<UUID> createdBy = JsonField.missing();
        private PlanDoc doc;
        private String hash;
        private List<InvariantResult> invariants;
        private List<ReviewNote> notes;
        private UUID planId;
        private Integer revision;
        private PlanScope scope;
        private PlanSource source;
        private Boolean stale;
        private List<PlanTask> tasks;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code created_by} property.
         *
         * @param createdBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdBy(UUID createdBy) {
            this.createdBy = JsonField.ofNullable(createdBy);
            return this;
        }

        /**
         * The {@code doc} property.
         *
         * @param doc the value
         * @return this builder
         */
        public Builder doc(PlanDoc doc) {
            this.doc = doc;
            return this;
        }

        /**
         * The {@code hash} property.
         *
         * @param hash the value
         * @return this builder
         */
        public Builder hash(String hash) {
            this.hash = hash;
            return this;
        }

        /**
         * I1 to I9 as they stand now: approvals, the Spec and the Tree move after a Plan is made.
         *
         * @param invariants the value
         * @return this builder
         */
        public Builder invariants(List<InvariantResult> invariants) {
            this.invariants = Utils.mutableList(invariants);
            return this;
        }

        /**
         * Adds an item to {@code invariants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInvariantsItem(InvariantResult item) {
            if (this.invariants == null) {
                this.invariants = new ArrayList<>();
            }
            this.invariants.add(item);
            return this;
        }

        /**
         * The {@code notes} property.
         *
         * @param notes the value
         * @return this builder
         */
        public Builder notes(List<ReviewNote> notes) {
            this.notes = Utils.mutableList(notes);
            return this;
        }

        /**
         * Adds an item to {@code notes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNotesItem(ReviewNote item) {
            if (this.notes == null) {
                this.notes = new ArrayList<>();
            }
            this.notes.add(item);
            return this;
        }

        /**
         * The {@code plan_id} property.
         *
         * @param planId the value
         * @return this builder
         */
        public Builder planId(UUID planId) {
            this.planId = planId;
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Integer revision) {
            this.revision = revision;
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
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(PlanSource source) {
            this.source = source;
            return this;
        }

        /**
         * What the Change and the Tree say no longer equals the Plan's derived parts: edit or
         * generate it again before it is approved.
         *
         * @param stale the value
         * @return this builder
         */
        public Builder stale(Boolean stale) {
            this.stale = stale;
            return this;
        }

        /**
         * The {@code tasks} property.
         *
         * @param tasks the value
         * @return this builder
         */
        public Builder tasks(List<PlanTask> tasks) {
            this.tasks = Utils.mutableList(tasks);
            return this;
        }

        /**
         * Adds an item to {@code tasks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTasksItem(PlanTask item) {
            if (this.tasks == null) {
                this.tasks = new ArrayList<>();
            }
            this.tasks.add(item);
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
         * The {@code PlanView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlanView build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(doc, "doc");
            Utils.checkRequired(hash, "hash");
            Utils.checkRequired(invariants, "invariants");
            Utils.checkRequired(notes, "notes");
            Utils.checkRequired(planId, "plan_id");
            Utils.checkRequired(revision, "revision");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(stale, "stale");
            Utils.checkRequired(tasks, "tasks");
            return new PlanView(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlanView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlanView fromJson(String json) {
        return Utils.parse(json, PlanView.class);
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

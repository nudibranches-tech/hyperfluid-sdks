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
 * The run an instruction started, as its reply shows it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstructionRun {
    @JsonProperty("build")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InstructionBuild> build_ = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunError> error = JsonField.missing();

    @JsonProperty("files")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<InstructionFile>> files = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("head_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> headAfter = JsonField.missing();

    @JsonProperty("head_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> headBefore = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("nothing_to_change")
    private Boolean nothingToChange;

    @JsonProperty("number")
    private Integer number;

    @JsonProperty("status")
    private YggRunStatus status;

    @JsonProperty("summary")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> summary = JsonField.missing();

    @JsonProperty("tasks")
    private List<String> tasks;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstructionRun() {}

    private InstructionRun(Builder builder) {
        this.build_ = builder.build_;
        this.createdAt = builder.createdAt;
        this.error = builder.error;
        this.files = builder.files.map(Utils::copyList);
        this.finishedAt = builder.finishedAt;
        this.headAfter = builder.headAfter;
        this.headBefore = builder.headBefore;
        this.id = builder.id;
        this.nothingToChange = builder.nothingToChange;
        this.number = builder.number;
        this.status = builder.status;
        this.summary = builder.summary;
        this.tasks = Utils.copyList(builder.tasks);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstructionRun}.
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
        builder.build_ = build_;
        builder.createdAt = createdAt;
        builder.error = error;
        builder.files = files.map(Utils::mutableList);
        builder.finishedAt = finishedAt;
        builder.headAfter = headAfter;
        builder.headBefore = headBefore;
        builder.id = id;
        builder.nothingToChange = nothingToChange;
        builder.number = number;
        builder.status = status;
        builder.summary = summary;
        builder.tasks = Utils.mutableList(tasks);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InstructionBuild> build_() {
        return build_.asOptional();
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
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunError> error() {
        return error.asOptional();
    }

    /**
     * The files it changed; absent when not known (no push yet, or the forge did not say).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<InstructionFile>> files() {
        return files.asOptional();
    }

    /**
     * The {@code finished_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> finishedAt() {
        return finishedAt.asOptional();
    }

    /**
     * The {@code head_after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> headAfter() {
        return headAfter.asOptional();
    }

    /**
     * The {@code head_before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> headBefore() {
        return headBefore.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code nothing_to_change} property.
     *
     * @return the value, never null
     */
    public Boolean nothingToChange() {
        return Utils.required(nothingToChange, "nothing_to_change");
    }

    /**
     * Its number in the Change, the first run being 1: "Run 3".
     *
     * @return the value, never null
     */
    public Integer number() {
        return Utils.required(number, "number");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public YggRunStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * What the Builder says it did, and the assumptions it made.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> summary() {
        return summary.asOptional();
    }

    /**
     * The Tasks it carries, by key (<code>t1</code>); absent when it carries none the current Plan
     * names.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tasks() {
        return Optional.ofNullable(tasks);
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
        InstructionRun that = (InstructionRun) o;
        return Objects.equals(build_, that.build_)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(error, that.error)
                && Objects.equals(files, that.files)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(headAfter, that.headAfter)
                && Objects.equals(headBefore, that.headBefore)
                && Objects.equals(id, that.id)
                && Objects.equals(nothingToChange, that.nothingToChange)
                && Objects.equals(number, that.number)
                && Objects.equals(status, that.status)
                && Objects.equals(summary, that.summary)
                && Objects.equals(tasks, that.tasks)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                build_,
                createdAt,
                error,
                files,
                finishedAt,
                headAfter,
                headBefore,
                id,
                nothingToChange,
                number,
                status,
                summary,
                tasks,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InstructionRun{"
                + "build_="
                + build_
                + ", createdAt="
                + createdAt
                + ", error="
                + error
                + ", files="
                + files
                + ", finishedAt="
                + finishedAt
                + ", headAfter="
                + headAfter
                + ", headBefore="
                + headBefore
                + ", id="
                + id
                + ", nothingToChange="
                + nothingToChange
                + ", number="
                + number
                + ", status="
                + status
                + ", summary="
                + summary
                + ", tasks="
                + tasks
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstructionRun}. */
    public static final class Builder {
        private JsonField<InstructionBuild> build_ = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<RunError> error = JsonField.missing();
        private JsonField<List<InstructionFile>> files = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private JsonField<String> headAfter = JsonField.missing();
        private JsonField<String> headBefore = JsonField.missing();
        private UUID id;
        private Boolean nothingToChange;
        private Integer number;
        private YggRunStatus status;
        private JsonField<String> summary = JsonField.missing();
        private List<String> tasks;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build} property.
         *
         * @param build_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder build_(InstructionBuild build_) {
            this.build_ = JsonField.ofNullable(build_);
            return this;
        }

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
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(RunError error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The files it changed; absent when not known (no push yet, or the forge did not say).
         *
         * @param files the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder files(List<InstructionFile> files) {
            this.files = JsonField.ofNullable(Utils.mutableList(files));
            return this;
        }

        /**
         * Adds an item to {@code files}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFilesItem(InstructionFile item) {
            List<InstructionFile> items = this.files.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.files = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code finished_at} property.
         *
         * @param finishedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finishedAt(OffsetDateTime finishedAt) {
            this.finishedAt = JsonField.ofNullable(finishedAt);
            return this;
        }

        /**
         * The {@code head_after} property.
         *
         * @param headAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder headAfter(String headAfter) {
            this.headAfter = JsonField.ofNullable(headAfter);
            return this;
        }

        /**
         * The {@code head_before} property.
         *
         * @param headBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder headBefore(String headBefore) {
            this.headBefore = JsonField.ofNullable(headBefore);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code nothing_to_change} property.
         *
         * @param nothingToChange the value
         * @return this builder
         */
        public Builder nothingToChange(Boolean nothingToChange) {
            this.nothingToChange = nothingToChange;
            return this;
        }

        /**
         * Its number in the Change, the first run being 1: "Run 3".
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(Integer number) {
            this.number = number;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(YggRunStatus status) {
            this.status = status;
            return this;
        }

        /**
         * What the Builder says it did, and the assumptions it made.
         *
         * @param summary the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = JsonField.ofNullable(summary);
            return this;
        }

        /**
         * The Tasks it carries, by key (<code>t1</code>); absent when it carries none the current
         * Plan names.
         *
         * @param tasks the value
         * @return this builder
         */
        public Builder tasks(List<String> tasks) {
            this.tasks = Utils.mutableList(tasks);
            return this;
        }

        /**
         * Adds an item to {@code tasks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTasksItem(String item) {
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
         * The {@code InstructionRun}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstructionRun build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(nothingToChange, "nothing_to_change");
            Utils.checkRequired(number, "number");
            Utils.checkRequired(status, "status");
            return new InstructionRun(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstructionRun}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstructionRun fromJson(String json) {
        return Utils.parse(json, InstructionRun.class);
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

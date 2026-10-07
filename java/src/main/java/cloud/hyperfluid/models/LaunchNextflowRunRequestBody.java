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
public final class LaunchNextflowRunRequestBody {
    @JsonProperty("cleanup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> cleanup = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("params")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> params = JsonField.missing();

    @JsonProperty("pipeline")
    private String pipeline;

    @JsonProperty("profiles")
    private List<String> profiles;

    @JsonProperty("resume_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resumeFrom = JsonField.missing();

    @JsonProperty("revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> revision = JsonField.missing();

    @JsonProperty("timeout_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> timeoutMinutes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LaunchNextflowRunRequestBody() {}

    private LaunchNextflowRunRequestBody(Builder builder) {
        this.cleanup = builder.cleanup;
        this.name = builder.name;
        this.params = builder.params;
        this.pipeline = builder.pipeline;
        this.profiles = Utils.copyList(builder.profiles);
        this.resumeFrom = builder.resumeFrom;
        this.revision = builder.revision;
        this.timeoutMinutes = builder.timeoutMinutes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LaunchNextflowRunRequestBody}.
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
        builder.cleanup = cleanup;
        builder.name = name;
        builder.params = params;
        builder.pipeline = pipeline;
        builder.profiles = Utils.mutableList(profiles);
        builder.resumeFrom = resumeFrom;
        builder.revision = revision;
        builder.timeoutMinutes = timeoutMinutes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Delete intermediate work files when the run succeeds.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> cleanup() {
        return cleanup.asOptional();
    }

    /**
     * The run's name (also the <code>NextflowRun</code> CR name). When omitted, one is generated
     * from the pipeline's repository slug plus a short random suffix.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Pipeline parameters as a JSON object, passed with <code>-params-file</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> params() {
        return params.asOptional();
    }

    /**
     * A hosted-project shorthand (<code>nf-core/rnaseq</code>) or an <code>https://</code>
     * repository URL.
     *
     * @return the value, never null
     */
    public String pipeline() {
        return Utils.required(pipeline, "pipeline");
    }

    /**
     * Config profiles (<code>-profile</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> profiles() {
        return Optional.ofNullable(profiles);
    }

    /**
     * A finished run of the same environment to resume (<code>-resume</code>). Must name a run in a
     * terminal phase with a session id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resumeFrom() {
        return resumeFrom.asOptional();
    }

    /**
     * Branch, tag or commit (<code>-r</code>). Omitted runs the default branch.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> revision() {
        return revision.asOptional();
    }

    /**
     * Wall-clock ceiling of the head, in minutes. Omitted resolves to the platform default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> timeoutMinutes() {
        return timeoutMinutes.asOptional();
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
        LaunchNextflowRunRequestBody that = (LaunchNextflowRunRequestBody) o;
        return Objects.equals(cleanup, that.cleanup)
                && Objects.equals(name, that.name)
                && Objects.equals(params, that.params)
                && Objects.equals(pipeline, that.pipeline)
                && Objects.equals(profiles, that.profiles)
                && Objects.equals(resumeFrom, that.resumeFrom)
                && Objects.equals(revision, that.revision)
                && Objects.equals(timeoutMinutes, that.timeoutMinutes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cleanup,
                name,
                params,
                pipeline,
                profiles,
                resumeFrom,
                revision,
                timeoutMinutes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LaunchNextflowRunRequestBody{"
                + "cleanup="
                + cleanup
                + ", name="
                + name
                + ", params="
                + params
                + ", pipeline="
                + pipeline
                + ", profiles="
                + profiles
                + ", resumeFrom="
                + resumeFrom
                + ", revision="
                + revision
                + ", timeoutMinutes="
                + timeoutMinutes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LaunchNextflowRunRequestBody}. */
    public static final class Builder {
        private JsonField<Boolean> cleanup = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<String> params = JsonField.missing();
        private String pipeline;
        private List<String> profiles;
        private JsonField<String> resumeFrom = JsonField.missing();
        private JsonField<String> revision = JsonField.missing();
        private JsonField<Integer> timeoutMinutes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Delete intermediate work files when the run succeeds.
         *
         * @param cleanup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cleanup(Boolean cleanup) {
            this.cleanup = JsonField.ofNullable(cleanup);
            return this;
        }

        /**
         * The run's name (also the <code>NextflowRun</code> CR name). When omitted, one is
         * generated from the pipeline's repository slug plus a short random suffix.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Pipeline parameters as a JSON object, passed with <code>-params-file</code>.
         *
         * @param params the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder params(String params) {
            this.params = JsonField.ofNullable(params);
            return this;
        }

        /**
         * A hosted-project shorthand (<code>nf-core/rnaseq</code>) or an <code>https://</code>
         * repository URL.
         *
         * @param pipeline the value
         * @return this builder
         */
        public Builder pipeline(String pipeline) {
            this.pipeline = pipeline;
            return this;
        }

        /**
         * Config profiles (<code>-profile</code>).
         *
         * @param profiles the value
         * @return this builder
         */
        public Builder profiles(List<String> profiles) {
            this.profiles = Utils.mutableList(profiles);
            return this;
        }

        /**
         * Adds an item to {@code profiles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProfilesItem(String item) {
            if (this.profiles == null) {
                this.profiles = new ArrayList<>();
            }
            this.profiles.add(item);
            return this;
        }

        /**
         * A finished run of the same environment to resume (<code>-resume</code>). Must name a run
         * in a terminal phase with a session id.
         *
         * @param resumeFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resumeFrom(String resumeFrom) {
            this.resumeFrom = JsonField.ofNullable(resumeFrom);
            return this;
        }

        /**
         * Branch, tag or commit (<code>-r</code>). Omitted runs the default branch.
         *
         * @param revision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revision(String revision) {
            this.revision = JsonField.ofNullable(revision);
            return this;
        }

        /**
         * Wall-clock ceiling of the head, in minutes. Omitted resolves to the platform default.
         *
         * @param timeoutMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder timeoutMinutes(Integer timeoutMinutes) {
            this.timeoutMinutes = JsonField.ofNullable(timeoutMinutes);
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
         * The {@code LaunchNextflowRunRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LaunchNextflowRunRequestBody build() {
            Utils.checkRequired(pipeline, "pipeline");
            return new LaunchNextflowRunRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code LaunchNextflowRunRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LaunchNextflowRunRequestBody fromJson(String json) {
        return Utils.parse(json, LaunchNextflowRunRequestBody.class);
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

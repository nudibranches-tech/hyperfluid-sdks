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

import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class SessionWorkspaceRequest {
    @JsonProperty("branch")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> branch = JsonField.missing();

    @JsonProperty("create_worktree")
    private Boolean createWorktree;

    @JsonProperty("mode")
    private WorkspaceMode mode;

    @JsonProperty("repo")
    private String repo;

    @JsonProperty("worktree")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> worktree = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SessionWorkspaceRequest() {}

    private SessionWorkspaceRequest(Builder builder) {
        this.branch = builder.branch;
        this.createWorktree = builder.createWorktree;
        this.mode = builder.mode;
        this.repo = builder.repo;
        this.worktree = builder.worktree;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SessionWorkspaceRequest}.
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
        builder.branch = branch;
        builder.createWorktree = createWorktree;
        builder.mode = mode;
        builder.repo = repo;
        builder.worktree = worktree;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code branch} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> branch() {
        return branch.asOptional();
    }

    /**
     * The {@code create_worktree} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> createWorktree() {
        return Optional.ofNullable(createWorktree);
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public WorkspaceMode mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * The {@code repo} property.
     *
     * @return the value, never null
     */
    public String repo() {
        return Utils.required(repo, "repo");
    }

    /**
     * The {@code worktree} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> worktree() {
        return worktree.asOptional();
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
        SessionWorkspaceRequest that = (SessionWorkspaceRequest) o;
        return Objects.equals(branch, that.branch)
                && Objects.equals(createWorktree, that.createWorktree)
                && Objects.equals(mode, that.mode)
                && Objects.equals(repo, that.repo)
                && Objects.equals(worktree, that.worktree)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(branch, createWorktree, mode, repo, worktree, additionalProperties);
    }

    @Override
    public String toString() {
        return "SessionWorkspaceRequest{"
                + "branch="
                + branch
                + ", createWorktree="
                + createWorktree
                + ", mode="
                + mode
                + ", repo="
                + repo
                + ", worktree="
                + worktree
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SessionWorkspaceRequest}. */
    public static final class Builder {
        private JsonField<String> branch = JsonField.missing();
        private Boolean createWorktree;
        private WorkspaceMode mode;
        private String repo;
        private JsonField<String> worktree = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code branch} property.
         *
         * @param branch the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = JsonField.ofNullable(branch);
            return this;
        }

        /**
         * The {@code create_worktree} property.
         *
         * @param createWorktree the value
         * @return this builder
         */
        public Builder createWorktree(Boolean createWorktree) {
            this.createWorktree = createWorktree;
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(WorkspaceMode mode) {
            this.mode = mode;
            return this;
        }

        /**
         * The {@code repo} property.
         *
         * @param repo the value
         * @return this builder
         */
        public Builder repo(String repo) {
            this.repo = repo;
            return this;
        }

        /**
         * The {@code worktree} property.
         *
         * @param worktree the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder worktree(String worktree) {
            this.worktree = JsonField.ofNullable(worktree);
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
         * The {@code SessionWorkspaceRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SessionWorkspaceRequest build() {
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(repo, "repo");
            return new SessionWorkspaceRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SessionWorkspaceRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SessionWorkspaceRequest fromJson(String json) {
        return Utils.parse(json, SessionWorkspaceRequest.class);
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

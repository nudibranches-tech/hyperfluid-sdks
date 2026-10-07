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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SessionWorkspace {
    @JsonProperty("branch")
    private String branch;

    @JsonProperty("directory")
    private String directory;

    @JsonProperty("repo")
    private String repo;

    @JsonProperty("worktree")
    private Boolean worktree;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SessionWorkspace() {}

    private SessionWorkspace(Builder builder) {
        this.branch = builder.branch;
        this.directory = builder.directory;
        this.repo = builder.repo;
        this.worktree = builder.worktree;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SessionWorkspace}.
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
        builder.directory = directory;
        builder.repo = repo;
        builder.worktree = worktree;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code branch} property.
     *
     * @return the value, never null
     */
    public String branch() {
        return Utils.required(branch, "branch");
    }

    /**
     * The {@code directory} property.
     *
     * @return the value, never null
     */
    public String directory() {
        return Utils.required(directory, "directory");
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
     * @return the value, never null
     */
    public Boolean worktree() {
        return Utils.required(worktree, "worktree");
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
        SessionWorkspace that = (SessionWorkspace) o;
        return Objects.equals(branch, that.branch)
                && Objects.equals(directory, that.directory)
                && Objects.equals(repo, that.repo)
                && Objects.equals(worktree, that.worktree)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(branch, directory, repo, worktree, additionalProperties);
    }

    @Override
    public String toString() {
        return "SessionWorkspace{"
                + "branch="
                + branch
                + ", directory="
                + directory
                + ", repo="
                + repo
                + ", worktree="
                + worktree
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SessionWorkspace}. */
    public static final class Builder {
        private String branch;
        private String directory;
        private String repo;
        private Boolean worktree;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code branch} property.
         *
         * @param branch the value
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = branch;
            return this;
        }

        /**
         * The {@code directory} property.
         *
         * @param directory the value
         * @return this builder
         */
        public Builder directory(String directory) {
            this.directory = directory;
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
         * @param worktree the value
         * @return this builder
         */
        public Builder worktree(Boolean worktree) {
            this.worktree = worktree;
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
         * The {@code SessionWorkspace}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SessionWorkspace build() {
            Utils.checkRequired(branch, "branch");
            Utils.checkRequired(directory, "directory");
            Utils.checkRequired(repo, "repo");
            Utils.checkRequired(worktree, "worktree");
            return new SessionWorkspace(this);
        }
    }

    /**
     * Parse {@code json} as {@code SessionWorkspace}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SessionWorkspace fromJson(String json) {
        return Utils.parse(json, SessionWorkspace.class);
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

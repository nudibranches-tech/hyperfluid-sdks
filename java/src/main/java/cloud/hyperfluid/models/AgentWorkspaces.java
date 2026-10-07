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
public final class AgentWorkspaces {
    @JsonProperty("branches")
    private List<String> branches;

    @JsonProperty("current_branch")
    private String currentBranch;

    @JsonProperty("worktrees")
    private List<AgentWorktree> worktrees;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AgentWorkspaces() {}

    private AgentWorkspaces(Builder builder) {
        this.branches = Utils.copyList(builder.branches);
        this.currentBranch = builder.currentBranch;
        this.worktrees = Utils.copyList(builder.worktrees);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AgentWorkspaces}.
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
        builder.branches = Utils.mutableList(branches);
        builder.currentBranch = currentBranch;
        builder.worktrees = Utils.mutableList(worktrees);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code branches} property.
     *
     * @return the value, never null
     */
    public List<String> branches() {
        return Utils.required(branches, "branches");
    }

    /**
     * The {@code current_branch} property.
     *
     * @return the value, never null
     */
    public String currentBranch() {
        return Utils.required(currentBranch, "current_branch");
    }

    /**
     * The {@code worktrees} property.
     *
     * @return the value, never null
     */
    public List<AgentWorktree> worktrees() {
        return Utils.required(worktrees, "worktrees");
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
        AgentWorkspaces that = (AgentWorkspaces) o;
        return Objects.equals(branches, that.branches)
                && Objects.equals(currentBranch, that.currentBranch)
                && Objects.equals(worktrees, that.worktrees)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(branches, currentBranch, worktrees, additionalProperties);
    }

    @Override
    public String toString() {
        return "AgentWorkspaces{"
                + "branches="
                + branches
                + ", currentBranch="
                + currentBranch
                + ", worktrees="
                + worktrees
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AgentWorkspaces}. */
    public static final class Builder {
        private List<String> branches;
        private String currentBranch;
        private List<AgentWorktree> worktrees;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code branches} property.
         *
         * @param branches the value
         * @return this builder
         */
        public Builder branches(List<String> branches) {
            this.branches = Utils.mutableList(branches);
            return this;
        }

        /**
         * Adds an item to {@code branches}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBranchesItem(String item) {
            if (this.branches == null) {
                this.branches = new ArrayList<>();
            }
            this.branches.add(item);
            return this;
        }

        /**
         * The {@code current_branch} property.
         *
         * @param currentBranch the value
         * @return this builder
         */
        public Builder currentBranch(String currentBranch) {
            this.currentBranch = currentBranch;
            return this;
        }

        /**
         * The {@code worktrees} property.
         *
         * @param worktrees the value
         * @return this builder
         */
        public Builder worktrees(List<AgentWorktree> worktrees) {
            this.worktrees = Utils.mutableList(worktrees);
            return this;
        }

        /**
         * Adds an item to {@code worktrees}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWorktreesItem(AgentWorktree item) {
            if (this.worktrees == null) {
                this.worktrees = new ArrayList<>();
            }
            this.worktrees.add(item);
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
         * The {@code AgentWorkspaces}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AgentWorkspaces build() {
            Utils.checkRequired(branches, "branches");
            Utils.checkRequired(currentBranch, "current_branch");
            Utils.checkRequired(worktrees, "worktrees");
            return new AgentWorkspaces(this);
        }
    }

    /**
     * Parse {@code json} as {@code AgentWorkspaces}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AgentWorkspaces fromJson(String json) {
        return Utils.parse(json, AgentWorkspaces.class);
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

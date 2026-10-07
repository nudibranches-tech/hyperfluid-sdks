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
public final class GitDiff {
    @JsonProperty("clean")
    private Boolean clean;

    @JsonProperty("diff")
    private String diff;

    @JsonProperty("files")
    private List<GitFileStatus> files;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GitDiff() {}

    private GitDiff(Builder builder) {
        this.clean = builder.clean;
        this.diff = builder.diff;
        this.files = Utils.copyList(builder.files);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GitDiff}.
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
        builder.clean = clean;
        builder.diff = diff;
        builder.files = Utils.mutableList(files);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * True when the working tree has no changes.
     *
     * @return the value, never null
     */
    public Boolean clean() {
        return Utils.required(clean, "clean");
    }

    /**
     * Full <code>git diff</code> (unstaged working-tree changes), capped.
     *
     * @return the value, never null
     */
    public String diff() {
        return Utils.required(diff, "diff");
    }

    /**
     * The {@code files} property.
     *
     * @return the value, never null
     */
    public List<GitFileStatus> files() {
        return Utils.required(files, "files");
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
        GitDiff that = (GitDiff) o;
        return Objects.equals(clean, that.clean)
                && Objects.equals(diff, that.diff)
                && Objects.equals(files, that.files)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clean, diff, files, additionalProperties);
    }

    @Override
    public String toString() {
        return "GitDiff{"
                + "clean="
                + clean
                + ", diff="
                + diff
                + ", files="
                + files
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GitDiff}. */
    public static final class Builder {
        private Boolean clean;
        private String diff;
        private List<GitFileStatus> files;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * True when the working tree has no changes.
         *
         * @param clean the value
         * @return this builder
         */
        public Builder clean(Boolean clean) {
            this.clean = clean;
            return this;
        }

        /**
         * Full <code>git diff</code> (unstaged working-tree changes), capped.
         *
         * @param diff the value
         * @return this builder
         */
        public Builder diff(String diff) {
            this.diff = diff;
            return this;
        }

        /**
         * The {@code files} property.
         *
         * @param files the value
         * @return this builder
         */
        public Builder files(List<GitFileStatus> files) {
            this.files = Utils.mutableList(files);
            return this;
        }

        /**
         * Adds an item to {@code files}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFilesItem(GitFileStatus item) {
            if (this.files == null) {
                this.files = new ArrayList<>();
            }
            this.files.add(item);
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
         * The {@code GitDiff}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GitDiff build() {
            Utils.checkRequired(clean, "clean");
            Utils.checkRequired(diff, "diff");
            Utils.checkRequired(files, "files");
            return new GitDiff(this);
        }
    }

    /**
     * Parse {@code json} as {@code GitDiff}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GitDiff fromJson(String json) {
        return Utils.parse(json, GitDiff.class);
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

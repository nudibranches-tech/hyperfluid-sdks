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

/**
 * The files of a product's directory at a commit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeTree {
    @JsonProperty("files")
    private List<CodeTreeFile> files;

    @JsonProperty("rev")
    private String rev;

    @JsonProperty("root")
    private String root;

    @JsonProperty("sha")
    private String sha;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeTree() {}

    private CodeTree(Builder builder) {
        this.files = Utils.copyList(builder.files);
        this.rev = builder.rev;
        this.root = builder.root;
        this.sha = builder.sha;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeTree}.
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
        builder.files = Utils.mutableList(files);
        builder.rev = rev;
        builder.root = root;
        builder.sha = sha;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In path order.
     *
     * @return the value, never null
     */
    public List<CodeTreeFile> files() {
        return Utils.required(files, "files");
    }

    /**
     * What was asked: a branch or a commit.
     *
     * @return the value, never null
     */
    public String rev() {
        return Utils.required(rev, "rev");
    }

    /**
     * The {@code root} property.
     *
     * @return the value, never null
     */
    public String root() {
        return Utils.required(root, "root");
    }

    /**
     * The commit it named.
     *
     * @return the value, never null
     */
    public String sha() {
        return Utils.required(sha, "sha");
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
        CodeTree that = (CodeTree) o;
        return Objects.equals(files, that.files)
                && Objects.equals(rev, that.rev)
                && Objects.equals(root, that.root)
                && Objects.equals(sha, that.sha)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(files, rev, root, sha, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeTree{"
                + "files="
                + files
                + ", rev="
                + rev
                + ", root="
                + root
                + ", sha="
                + sha
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeTree}. */
    public static final class Builder {
        private List<CodeTreeFile> files;
        private String rev;
        private String root;
        private String sha;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In path order.
         *
         * @param files the value
         * @return this builder
         */
        public Builder files(List<CodeTreeFile> files) {
            this.files = Utils.mutableList(files);
            return this;
        }

        /**
         * Adds an item to {@code files}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFilesItem(CodeTreeFile item) {
            if (this.files == null) {
                this.files = new ArrayList<>();
            }
            this.files.add(item);
            return this;
        }

        /**
         * What was asked: a branch or a commit.
         *
         * @param rev the value
         * @return this builder
         */
        public Builder rev(String rev) {
            this.rev = rev;
            return this;
        }

        /**
         * The {@code root} property.
         *
         * @param root the value
         * @return this builder
         */
        public Builder root(String root) {
            this.root = root;
            return this;
        }

        /**
         * The commit it named.
         *
         * @param sha the value
         * @return this builder
         */
        public Builder sha(String sha) {
            this.sha = sha;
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
         * The {@code CodeTree}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeTree build() {
            Utils.checkRequired(files, "files");
            Utils.checkRequired(rev, "rev");
            Utils.checkRequired(root, "root");
            Utils.checkRequired(sha, "sha");
            return new CodeTree(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeTree}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeTree fromJson(String json) {
        return Utils.parse(json, CodeTree.class);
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

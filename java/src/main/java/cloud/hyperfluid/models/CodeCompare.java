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

/**
 * What <code>head</code> brings over <code>base</code> in a product's directory: its commits and
 * the files they change.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeCompare {
    @JsonProperty("ahead")
    private Integer ahead;

    @JsonProperty("base")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> base = JsonField.missing();

    @JsonProperty("behind")
    private Integer behind;

    @JsonProperty("commits")
    private List<CodeCommit> commits;

    @JsonProperty("files")
    private List<CodeFileChange> files;

    @JsonProperty("head")
    private String head;

    @JsonProperty("root")
    private String root;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeCompare() {}

    private CodeCompare(Builder builder) {
        this.ahead = builder.ahead;
        this.base = builder.base;
        this.behind = builder.behind;
        this.commits = Utils.copyList(builder.commits);
        this.files = Utils.copyList(builder.files);
        this.head = builder.head;
        this.root = builder.root;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeCompare}.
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
        builder.ahead = ahead;
        builder.base = base;
        builder.behind = behind;
        builder.commits = Utils.mutableList(commits);
        builder.files = Utils.mutableList(files);
        builder.head = head;
        builder.root = root;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Commits of <code>head</code> that <code>base</code> lacks.
     *
     * @return the value, never null
     */
    public Integer ahead() {
        return Utils.required(ahead, "ahead");
    }

    /**
     * The commit compared from; <code>None</code> for a repository's first commit, which has no
     * parent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> base() {
        return base.asOptional();
    }

    /**
     * Commits of <code>base</code> that <code>head</code> lacks.
     *
     * @return the value, never null
     */
    public Integer behind() {
        return Utils.required(behind, "behind");
    }

    /**
     * The newest first.
     *
     * @return the value, never null
     */
    public List<CodeCommit> commits() {
        return Utils.required(commits, "commits");
    }

    /**
     * The files under the product's directory, in path order.
     *
     * @return the value, never null
     */
    public List<CodeFileChange> files() {
        return Utils.required(files, "files");
    }

    /**
     * The {@code head} property.
     *
     * @return the value, never null
     */
    public String head() {
        return Utils.required(head, "head");
    }

    /**
     * The product's directory in the repository; empty at its root.
     *
     * @return the value, never null
     */
    public String root() {
        return Utils.required(root, "root");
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
        CodeCompare that = (CodeCompare) o;
        return Objects.equals(ahead, that.ahead)
                && Objects.equals(base, that.base)
                && Objects.equals(behind, that.behind)
                && Objects.equals(commits, that.commits)
                && Objects.equals(files, that.files)
                && Objects.equals(head, that.head)
                && Objects.equals(root, that.root)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ahead, base, behind, commits, files, head, root, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeCompare{"
                + "ahead="
                + ahead
                + ", base="
                + base
                + ", behind="
                + behind
                + ", commits="
                + commits
                + ", files="
                + files
                + ", head="
                + head
                + ", root="
                + root
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeCompare}. */
    public static final class Builder {
        private Integer ahead;
        private JsonField<String> base = JsonField.missing();
        private Integer behind;
        private List<CodeCommit> commits;
        private List<CodeFileChange> files;
        private String head;
        private String root;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Commits of <code>head</code> that <code>base</code> lacks.
         *
         * @param ahead the value
         * @return this builder
         */
        public Builder ahead(Integer ahead) {
            this.ahead = ahead;
            return this;
        }

        /**
         * The commit compared from; <code>None</code> for a repository's first commit, which has no
         * parent.
         *
         * @param base the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder base(String base) {
            this.base = JsonField.ofNullable(base);
            return this;
        }

        /**
         * Commits of <code>base</code> that <code>head</code> lacks.
         *
         * @param behind the value
         * @return this builder
         */
        public Builder behind(Integer behind) {
            this.behind = behind;
            return this;
        }

        /**
         * The newest first.
         *
         * @param commits the value
         * @return this builder
         */
        public Builder commits(List<CodeCommit> commits) {
            this.commits = Utils.mutableList(commits);
            return this;
        }

        /**
         * Adds an item to {@code commits}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCommitsItem(CodeCommit item) {
            if (this.commits == null) {
                this.commits = new ArrayList<>();
            }
            this.commits.add(item);
            return this;
        }

        /**
         * The files under the product's directory, in path order.
         *
         * @param files the value
         * @return this builder
         */
        public Builder files(List<CodeFileChange> files) {
            this.files = Utils.mutableList(files);
            return this;
        }

        /**
         * Adds an item to {@code files}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFilesItem(CodeFileChange item) {
            if (this.files == null) {
                this.files = new ArrayList<>();
            }
            this.files.add(item);
            return this;
        }

        /**
         * The {@code head} property.
         *
         * @param head the value
         * @return this builder
         */
        public Builder head(String head) {
            this.head = head;
            return this;
        }

        /**
         * The product's directory in the repository; empty at its root.
         *
         * @param root the value
         * @return this builder
         */
        public Builder root(String root) {
            this.root = root;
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
         * The {@code CodeCompare}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeCompare build() {
            Utils.checkRequired(ahead, "ahead");
            Utils.checkRequired(behind, "behind");
            Utils.checkRequired(commits, "commits");
            Utils.checkRequired(files, "files");
            Utils.checkRequired(head, "head");
            Utils.checkRequired(root, "root");
            return new CodeCompare(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeCompare}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeCompare fromJson(String json) {
        return Utils.parse(json, CodeCompare.class);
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

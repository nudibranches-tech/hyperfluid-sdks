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
 * One file of a comparison, line by line.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FileDiff {
    @JsonProperty("additions")
    private Integer additions;

    @JsonProperty("base")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> base = JsonField.missing();

    @JsonProperty("deletions")
    private Integer deletions;

    @JsonProperty("head")
    private String head;

    @JsonProperty("hunks")
    private List<DiffHunk> hunks;

    @JsonProperty("path")
    private String path;

    @JsonProperty("status")
    private CodeFileStatus status;

    @JsonProperty("unreadable")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeUnreadable> unreadable = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FileDiff() {}

    private FileDiff(Builder builder) {
        this.additions = builder.additions;
        this.base = builder.base;
        this.deletions = builder.deletions;
        this.head = builder.head;
        this.hunks = Utils.copyList(builder.hunks);
        this.path = builder.path;
        this.status = builder.status;
        this.unreadable = builder.unreadable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FileDiff}.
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
        builder.additions = additions;
        builder.base = base;
        builder.deletions = deletions;
        builder.head = head;
        builder.hunks = Utils.mutableList(hunks);
        builder.path = path;
        builder.status = status;
        builder.unreadable = unreadable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code additions} property.
     *
     * @return the value, never null
     */
    public Integer additions() {
        return Utils.required(additions, "additions");
    }

    /**
     * The {@code base} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> base() {
        return base.asOptional();
    }

    /**
     * The {@code deletions} property.
     *
     * @return the value, never null
     */
    public Integer deletions() {
        return Utils.required(deletions, "deletions");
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
     * The {@code hunks} property.
     *
     * @return the value, never null
     */
    public List<DiffHunk> hunks() {
        return Utils.required(hunks, "hunks");
    }

    /**
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public CodeFileStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code unreadable} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeUnreadable> unreadable() {
        return unreadable.asOptional();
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
        FileDiff that = (FileDiff) o;
        return Objects.equals(additions, that.additions)
                && Objects.equals(base, that.base)
                && Objects.equals(deletions, that.deletions)
                && Objects.equals(head, that.head)
                && Objects.equals(hunks, that.hunks)
                && Objects.equals(path, that.path)
                && Objects.equals(status, that.status)
                && Objects.equals(unreadable, that.unreadable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                additions,
                base,
                deletions,
                head,
                hunks,
                path,
                status,
                unreadable,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FileDiff{"
                + "additions="
                + additions
                + ", base="
                + base
                + ", deletions="
                + deletions
                + ", head="
                + head
                + ", hunks="
                + hunks
                + ", path="
                + path
                + ", status="
                + status
                + ", unreadable="
                + unreadable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FileDiff}. */
    public static final class Builder {
        private Integer additions;
        private JsonField<String> base = JsonField.missing();
        private Integer deletions;
        private String head;
        private List<DiffHunk> hunks;
        private String path;
        private CodeFileStatus status;
        private JsonField<CodeUnreadable> unreadable = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code additions} property.
         *
         * @param additions the value
         * @return this builder
         */
        public Builder additions(Integer additions) {
            this.additions = additions;
            return this;
        }

        /**
         * The {@code base} property.
         *
         * @param base the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder base(String base) {
            this.base = JsonField.ofNullable(base);
            return this;
        }

        /**
         * The {@code deletions} property.
         *
         * @param deletions the value
         * @return this builder
         */
        public Builder deletions(Integer deletions) {
            this.deletions = deletions;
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
         * The {@code hunks} property.
         *
         * @param hunks the value
         * @return this builder
         */
        public Builder hunks(List<DiffHunk> hunks) {
            this.hunks = Utils.mutableList(hunks);
            return this;
        }

        /**
         * Adds an item to {@code hunks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHunksItem(DiffHunk item) {
            if (this.hunks == null) {
                this.hunks = new ArrayList<>();
            }
            this.hunks.add(item);
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(CodeFileStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code unreadable} property.
         *
         * @param unreadable the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unreadable(CodeUnreadable unreadable) {
            this.unreadable = JsonField.ofNullable(unreadable);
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
         * The {@code FileDiff}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FileDiff build() {
            Utils.checkRequired(additions, "additions");
            Utils.checkRequired(deletions, "deletions");
            Utils.checkRequired(head, "head");
            Utils.checkRequired(hunks, "hunks");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(status, "status");
            return new FileDiff(this);
        }
    }

    /**
     * Parse {@code json} as {@code FileDiff}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FileDiff fromJson(String json) {
        return Utils.parse(json, FileDiff.class);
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

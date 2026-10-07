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
import java.util.UUID;

/**
 * A workstation repository with the live state of its clone. This is what the Source Control
 * panel's repo switcher renders: one entry per repo, each with enough state to show a badge without
 * a round-trip per repo.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GitRepoStatus {
    @JsonProperty("branch")
    private String branch;

    @JsonProperty("cloned")
    private Boolean cloned;

    @JsonProperty("dir")
    private String dir;

    @JsonProperty("dirty")
    private Boolean dirty;

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> id = JsonField.missing();

    @JsonProperty("is_primary")
    private Boolean isPrimary;

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GitRepoStatus() {}

    private GitRepoStatus(Builder builder) {
        this.branch = builder.branch;
        this.cloned = builder.cloned;
        this.dir = builder.dir;
        this.dirty = builder.dirty;
        this.id = builder.id;
        this.isPrimary = builder.isPrimary;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GitRepoStatus}.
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
        builder.cloned = cloned;
        builder.dir = dir;
        builder.dirty = dirty;
        builder.id = id;
        builder.isPrimary = isPrimary;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Current branch. Empty when not cloned.
     *
     * @return the value, never null
     */
    public String branch() {
        return Utils.required(branch, "branch");
    }

    /**
     * False when the directory is not (yet) a git clone in the pod: the workstation was just
     * created, the clone failed, or the repo was added while the pod was down.
     *
     * @return the value, never null
     */
    public Boolean cloned() {
        return Utils.required(cloned, "cloned");
    }

    /**
     * Clone directory under <code>/workspace</code> — the value to pass back as <code>repo</code>.
     *
     * @return the value, never null
     */
    public String dir() {
        return Utils.required(dir, "dir");
    }

    /**
     * Whether the working tree has uncommitted changes.
     *
     * @return the value, never null
     */
    public Boolean dirty() {
        return Utils.required(dirty, "dirty");
    }

    /**
     * <code>null</code> for the primary repository, which cannot be removed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> id() {
        return id.asOptional();
    }

    /**
     * The {@code is_primary} property.
     *
     * @return the value, never null
     */
    public Boolean isPrimary() {
        return Utils.required(isPrimary, "is_primary");
    }

    /**
     * The {@code url} property.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        GitRepoStatus that = (GitRepoStatus) o;
        return Objects.equals(branch, that.branch)
                && Objects.equals(cloned, that.cloned)
                && Objects.equals(dir, that.dir)
                && Objects.equals(dirty, that.dirty)
                && Objects.equals(id, that.id)
                && Objects.equals(isPrimary, that.isPrimary)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(branch, cloned, dir, dirty, id, isPrimary, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "GitRepoStatus{"
                + "branch="
                + branch
                + ", cloned="
                + cloned
                + ", dir="
                + dir
                + ", dirty="
                + dirty
                + ", id="
                + id
                + ", isPrimary="
                + isPrimary
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GitRepoStatus}. */
    public static final class Builder {
        private String branch;
        private Boolean cloned;
        private String dir;
        private Boolean dirty;
        private JsonField<UUID> id = JsonField.missing();
        private Boolean isPrimary;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Current branch. Empty when not cloned.
         *
         * @param branch the value
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = branch;
            return this;
        }

        /**
         * False when the directory is not (yet) a git clone in the pod: the workstation was just
         * created, the clone failed, or the repo was added while the pod was down.
         *
         * @param cloned the value
         * @return this builder
         */
        public Builder cloned(Boolean cloned) {
            this.cloned = cloned;
            return this;
        }

        /**
         * Clone directory under <code>/workspace</code> — the value to pass back as <code>repo
         * </code>.
         *
         * @param dir the value
         * @return this builder
         */
        public Builder dir(String dir) {
            this.dir = dir;
            return this;
        }

        /**
         * Whether the working tree has uncommitted changes.
         *
         * @param dirty the value
         * @return this builder
         */
        public Builder dirty(Boolean dirty) {
            this.dirty = dirty;
            return this;
        }

        /**
         * <code>null</code> for the primary repository, which cannot be removed.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code is_primary} property.
         *
         * @param isPrimary the value
         * @return this builder
         */
        public Builder isPrimary(Boolean isPrimary) {
            this.isPrimary = isPrimary;
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code GitRepoStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GitRepoStatus build() {
            Utils.checkRequired(branch, "branch");
            Utils.checkRequired(cloned, "cloned");
            Utils.checkRequired(dir, "dir");
            Utils.checkRequired(dirty, "dirty");
            Utils.checkRequired(isPrimary, "is_primary");
            Utils.checkRequired(url, "url");
            return new GitRepoStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code GitRepoStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GitRepoStatus fromJson(String json) {
        return Utils.parse(json, GitRepoStatus.class);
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

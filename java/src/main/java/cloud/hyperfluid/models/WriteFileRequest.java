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
public final class WriteFileRequest {
    @JsonProperty("base_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> baseHash = JsonField.missing();

    @JsonProperty("content")
    private String content;

    @JsonProperty("create_only")
    private Boolean createOnly;

    @JsonProperty("path")
    private String path;

    @JsonProperty("repo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> repo = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WriteFileRequest() {}

    private WriteFileRequest(Builder builder) {
        this.baseHash = builder.baseHash;
        this.content = builder.content;
        this.createOnly = builder.createOnly;
        this.path = builder.path;
        this.repo = builder.repo;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WriteFileRequest}.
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
        builder.baseHash = baseHash;
        builder.content = content;
        builder.createOnly = createOnly;
        builder.path = path;
        builder.repo = repo;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Hash the client loaded. The write is rejected with 409 if the on-disk file has diverged since
     * (the agent or terminal edited it). Omit to force-write.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> baseHash() {
        return baseHash.asOptional();
    }

    /**
     * The {@code content} property.
     *
     * @return the value, never null
     */
    public String content() {
        return Utils.required(content, "content");
    }

    /**
     * Create a NEW file: the write is rejected with 409 when anything already exists at <code>path
     * </code>, so "new file" in the tree can never clobber a file the listing does not show (an
     * ignored <code>.env</code>, say).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> createOnly() {
        return Optional.ofNullable(createOnly);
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
     * Clone directory of the repository <code>path</code> is relative to. Absent = the primary
     * repository.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> repo() {
        return repo.asOptional();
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
        WriteFileRequest that = (WriteFileRequest) o;
        return Objects.equals(baseHash, that.baseHash)
                && Objects.equals(content, that.content)
                && Objects.equals(createOnly, that.createOnly)
                && Objects.equals(path, that.path)
                && Objects.equals(repo, that.repo)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(baseHash, content, createOnly, path, repo, additionalProperties);
    }

    @Override
    public String toString() {
        return "WriteFileRequest{"
                + "baseHash="
                + baseHash
                + ", content="
                + content
                + ", createOnly="
                + createOnly
                + ", path="
                + path
                + ", repo="
                + repo
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WriteFileRequest}. */
    public static final class Builder {
        private JsonField<String> baseHash = JsonField.missing();
        private String content;
        private Boolean createOnly;
        private String path;
        private JsonField<String> repo = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Hash the client loaded. The write is rejected with 409 if the on-disk file has diverged
         * since (the agent or terminal edited it). Omit to force-write.
         *
         * @param baseHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder baseHash(String baseHash) {
            this.baseHash = JsonField.ofNullable(baseHash);
            return this;
        }

        /**
         * The {@code content} property.
         *
         * @param content the value
         * @return this builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * Create a NEW file: the write is rejected with 409 when anything already exists at <code>
         * path</code>, so "new file" in the tree can never clobber a file the listing does not show
         * (an ignored <code>.env</code>, say).
         *
         * @param createOnly the value
         * @return this builder
         */
        public Builder createOnly(Boolean createOnly) {
            this.createOnly = createOnly;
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
         * Clone directory of the repository <code>path</code> is relative to. Absent = the primary
         * repository.
         *
         * @param repo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repo(String repo) {
            this.repo = JsonField.ofNullable(repo);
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
         * The {@code WriteFileRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WriteFileRequest build() {
            Utils.checkRequired(content, "content");
            Utils.checkRequired(path, "path");
            return new WriteFileRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code WriteFileRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WriteFileRequest fromJson(String json) {
        return Utils.parse(json, WriteFileRequest.class);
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

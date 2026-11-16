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
public final class FileContent {
    @JsonProperty("content")
    private String content;

    @JsonProperty("editable")
    private Boolean editable;

    @JsonProperty("hash")
    private String hash;

    @JsonProperty("path")
    private String path;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("size")
    private Long size;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FileContent() {}

    private FileContent(Builder builder) {
        this.content = builder.content;
        this.editable = builder.editable;
        this.hash = builder.hash;
        this.path = builder.path;
        this.reason = builder.reason;
        this.size = builder.size;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FileContent}.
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
        builder.content = content;
        builder.editable = editable;
        builder.hash = hash;
        builder.path = path;
        builder.reason = reason;
        builder.size = size;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * UTF-8 content. Empty for binary, too-large, missing, or non-regular files.
     *
     * @return the value, never null
     */
    public String content() {
        return Utils.required(content, "content");
    }

    /**
     * True when the file may be edited in-browser (regular + UTF-8 + within the editable size cap).
     *
     * @return the value, never null
     */
    public Boolean editable() {
        return Utils.required(editable, "editable");
    }

    /**
     * sha256 of the on-disk bytes — the autosave precondition token. Empty when the file does not
     * exist.
     *
     * @return the value, never null
     */
    public String hash() {
        return Utils.required(hash, "hash");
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
     * Why the file is view-only / unavailable when <code>editable</code> is false: <code>missing
     * </code> | <code>directory</code> | <code>binary</code> | <code>too_large</code> | <code>
     * outside_repository</code> (the path resolves outside the clone through a symlink). <code>None
     * </code> when editable.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * File size in bytes (0 when missing).
     *
     * @return the value, never null
     */
    public Long size() {
        return Utils.required(size, "size");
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
        FileContent that = (FileContent) o;
        return Objects.equals(content, that.content)
                && Objects.equals(editable, that.editable)
                && Objects.equals(hash, that.hash)
                && Objects.equals(path, that.path)
                && Objects.equals(reason, that.reason)
                && Objects.equals(size, that.size)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, editable, hash, path, reason, size, additionalProperties);
    }

    @Override
    public String toString() {
        return "FileContent{"
                + "content="
                + content
                + ", editable="
                + editable
                + ", hash="
                + hash
                + ", path="
                + path
                + ", reason="
                + reason
                + ", size="
                + size
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FileContent}. */
    public static final class Builder {
        private String content;
        private Boolean editable;
        private String hash;
        private String path;
        private JsonField<String> reason = JsonField.missing();
        private Long size;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * UTF-8 content. Empty for binary, too-large, missing, or non-regular files.
         *
         * @param content the value
         * @return this builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * True when the file may be edited in-browser (regular + UTF-8 + within the editable size
         * cap).
         *
         * @param editable the value
         * @return this builder
         */
        public Builder editable(Boolean editable) {
            this.editable = editable;
            return this;
        }

        /**
         * sha256 of the on-disk bytes — the autosave precondition token. Empty when the file does
         * not exist.
         *
         * @param hash the value
         * @return this builder
         */
        public Builder hash(String hash) {
            this.hash = hash;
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
         * Why the file is view-only / unavailable when <code>editable</code> is false: <code>
         * missing</code> | <code>directory</code> | <code>binary</code> | <code>too_large</code> |
         * <code>outside_repository</code> (the path resolves outside the clone through a symlink).
         * <code>None</code> when editable.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * File size in bytes (0 when missing).
         *
         * @param size the value
         * @return this builder
         */
        public Builder size(Long size) {
            this.size = size;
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
         * The {@code FileContent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FileContent build() {
            Utils.checkRequired(content, "content");
            Utils.checkRequired(editable, "editable");
            Utils.checkRequired(hash, "hash");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(size, "size");
            return new FileContent(this);
        }
    }

    /**
     * Parse {@code json} as {@code FileContent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FileContent fromJson(String json) {
        return Utils.parse(json, FileContent.class);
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

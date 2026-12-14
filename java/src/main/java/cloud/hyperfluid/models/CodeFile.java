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

/**
 * One file of a product at a commit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeFile {
    @JsonProperty("blob_sha")
    private String blobSha;

    @JsonProperty("content")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> content = JsonField.missing();

    @JsonProperty("path")
    private String path;

    @JsonProperty("rev")
    private String rev;

    @JsonProperty("size")
    private Long size;

    @JsonProperty("unreadable")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeUnreadable> unreadable = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeFile() {}

    private CodeFile(Builder builder) {
        this.blobSha = builder.blobSha;
        this.content = builder.content;
        this.path = builder.path;
        this.rev = builder.rev;
        this.size = builder.size;
        this.unreadable = builder.unreadable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeFile}.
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
        builder.blobSha = blobSha;
        builder.content = content;
        builder.path = path;
        builder.rev = rev;
        builder.size = size;
        builder.unreadable = unreadable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code blob_sha} property.
     *
     * @return the value, never null
     */
    public String blobSha() {
        return Utils.required(blobSha, "blob_sha");
    }

    /**
     * Absent when <code>unreadable</code> says why.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> content() {
        return content.asOptional();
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
     * The {@code rev} property.
     *
     * @return the value, never null
     */
    public String rev() {
        return Utils.required(rev, "rev");
    }

    /**
     * The {@code size} property.
     *
     * @return the value, never null
     */
    public Long size() {
        return Utils.required(size, "size");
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
        CodeFile that = (CodeFile) o;
        return Objects.equals(blobSha, that.blobSha)
                && Objects.equals(content, that.content)
                && Objects.equals(path, that.path)
                && Objects.equals(rev, that.rev)
                && Objects.equals(size, that.size)
                && Objects.equals(unreadable, that.unreadable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(blobSha, content, path, rev, size, unreadable, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeFile{"
                + "blobSha="
                + blobSha
                + ", content="
                + content
                + ", path="
                + path
                + ", rev="
                + rev
                + ", size="
                + size
                + ", unreadable="
                + unreadable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeFile}. */
    public static final class Builder {
        private String blobSha;
        private JsonField<String> content = JsonField.missing();
        private String path;
        private String rev;
        private Long size;
        private JsonField<CodeUnreadable> unreadable = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code blob_sha} property.
         *
         * @param blobSha the value
         * @return this builder
         */
        public Builder blobSha(String blobSha) {
            this.blobSha = blobSha;
            return this;
        }

        /**
         * Absent when <code>unreadable</code> says why.
         *
         * @param content the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder content(String content) {
            this.content = JsonField.ofNullable(content);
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
         * The {@code rev} property.
         *
         * @param rev the value
         * @return this builder
         */
        public Builder rev(String rev) {
            this.rev = rev;
            return this;
        }

        /**
         * The {@code size} property.
         *
         * @param size the value
         * @return this builder
         */
        public Builder size(Long size) {
            this.size = size;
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
         * The {@code CodeFile}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeFile build() {
            Utils.checkRequired(blobSha, "blob_sha");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(rev, "rev");
            Utils.checkRequired(size, "size");
            return new CodeFile(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeFile}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeFile fromJson(String json) {
        return Utils.parse(json, CodeFile.class);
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

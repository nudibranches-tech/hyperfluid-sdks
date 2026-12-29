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

/**
 * A file already in the sandbox, as a prompt refers to it, as the upload answers with it and as a
 * message's metadata records it. Never its bytes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AttachmentRef {
    @JsonProperty("mime")
    private String mime;

    @JsonProperty("name")
    private String name;

    @JsonProperty("path")
    private String path;

    @JsonProperty("size")
    private Long size;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AttachmentRef() {}

    private AttachmentRef(Builder builder) {
        this.mime = builder.mime;
        this.name = builder.name;
        this.path = builder.path;
        this.size = builder.size;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AttachmentRef}.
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
        builder.mime = mime;
        builder.name = name;
        builder.path = path;
        builder.size = size;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * MIME type, normalized (lower case, no parameters).
     *
     * @return the value, never null
     */
    public String mime() {
        return Utils.required(mime, "mime");
    }

    /**
     * File name in the upload's directory.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Absolute path in the sandbox: <code>/workspace/.attachments/&lt;upload id&gt;/&lt;name&gt;
     * </code>.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * Size in bytes.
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
        AttachmentRef that = (AttachmentRef) o;
        return Objects.equals(mime, that.mime)
                && Objects.equals(name, that.name)
                && Objects.equals(path, that.path)
                && Objects.equals(size, that.size)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mime, name, path, size, additionalProperties);
    }

    @Override
    public String toString() {
        return "AttachmentRef{"
                + "mime="
                + mime
                + ", name="
                + name
                + ", path="
                + path
                + ", size="
                + size
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AttachmentRef}. */
    public static final class Builder {
        private String mime;
        private String name;
        private String path;
        private Long size;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * MIME type, normalized (lower case, no parameters).
         *
         * @param mime the value
         * @return this builder
         */
        public Builder mime(String mime) {
            this.mime = mime;
            return this;
        }

        /**
         * File name in the upload's directory.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Absolute path in the sandbox: <code>
         * /workspace/.attachments/&lt;upload id&gt;/&lt;name&gt;</code>.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * Size in bytes.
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
         * The {@code AttachmentRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AttachmentRef build() {
            Utils.checkRequired(mime, "mime");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(size, "size");
            return new AttachmentRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code AttachmentRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AttachmentRef fromJson(String json) {
        return Utils.parse(json, AttachmentRef.class);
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

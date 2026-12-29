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
 * A file attached to the turn — today the images a user pastes or drops in the composer. The BYTES
 * stay out of the message list: opencode stores them as a <code>data:</code> URL on the part, and a
 * thread with a few screenshots would re-download megabytes on every refetch during a turn. When
 * <code>embedded</code> is true they are served by <code>GET …/messages/{mid}/parts/{pid}/content
 * </code> instead.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MessagePartFileVariant {
    @JsonProperty("embedded")
    private Boolean embedded;

    @JsonProperty("filename")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> filename = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "file";

    @JsonProperty("mime")
    private String mime;

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> size = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MessagePartFileVariant() {}

    private MessagePartFileVariant(Builder builder) {
        this.embedded = builder.embedded;
        this.filename = builder.filename;
        this.id = builder.id;
        this.kind = builder.kind;
        this.mime = builder.mime;
        this.path = builder.path;
        this.size = builder.size;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MessagePartFileVariant}.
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
        builder.embedded = embedded;
        builder.filename = filename;
        builder.id = id;
        builder.kind = kind;
        builder.mime = mime;
        builder.path = path;
        builder.size = size;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * True when opencode holds the bytes with the message (<code>data:</code> URL) — i.e. the
     * part-content endpoint can serve them. False for parts that only reference a path (<code>
     * file://</code> &#64;-mentions from other clients).
     *
     * @return the value, never null
     */
    public Boolean embedded() {
        return Utils.required(embedded, "embedded");
    }

    /**
     * The {@code filename} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> filename() {
        return filename.asOptional();
    }

    /**
     * opencode part id (<code>prt_...</code>); also the <code>{pid}</code> of the content endpoint.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * MIME type as opencode recorded it (e.g. <code>image/png</code>).
     *
     * @return the value, never null
     */
    public String mime() {
        return Utils.required(mime, "mime");
    }

    /**
     * Where the console wrote the file in the sandbox, for a file the turn's model could not read
     * natively. Its content is then served from the sandbox while it runs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * Decoded size in bytes, when the content is embedded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> size() {
        return size.asOptional();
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
        MessagePartFileVariant that = (MessagePartFileVariant) o;
        return Objects.equals(embedded, that.embedded)
                && Objects.equals(filename, that.filename)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(mime, that.mime)
                && Objects.equals(path, that.path)
                && Objects.equals(size, that.size)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(embedded, filename, id, kind, mime, path, size, additionalProperties);
    }

    @Override
    public String toString() {
        return "MessagePartFileVariant{"
                + "embedded="
                + embedded
                + ", filename="
                + filename
                + ", id="
                + id
                + ", kind="
                + kind
                + ", mime="
                + mime
                + ", path="
                + path
                + ", size="
                + size
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MessagePartFileVariant}. */
    public static final class Builder {
        private Boolean embedded;
        private JsonField<String> filename = JsonField.missing();
        private JsonField<String> id = JsonField.missing();
        private String kind = "file";
        private String mime;
        private JsonField<String> path = JsonField.missing();
        private JsonField<Long> size = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * True when opencode holds the bytes with the message (<code>data:</code> URL) — i.e. the
         * part-content endpoint can serve them. False for parts that only reference a path (<code>
         * file://</code> &#64;-mentions from other clients).
         *
         * @param embedded the value
         * @return this builder
         */
        public Builder embedded(Boolean embedded) {
            this.embedded = embedded;
            return this;
        }

        /**
         * The {@code filename} property.
         *
         * @param filename the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder filename(String filename) {
            this.filename = JsonField.ofNullable(filename);
            return this;
        }

        /**
         * opencode part id (<code>prt_...</code>); also the <code>{pid}</code> of the content
         * endpoint.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * MIME type as opencode recorded it (e.g. <code>image/png</code>).
         *
         * @param mime the value
         * @return this builder
         */
        public Builder mime(String mime) {
            this.mime = mime;
            return this;
        }

        /**
         * Where the console wrote the file in the sandbox, for a file the turn's model could not
         * read natively. Its content is then served from the sandbox while it runs.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * Decoded size in bytes, when the content is embedded.
         *
         * @param size the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder size(Long size) {
            this.size = JsonField.ofNullable(size);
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
         * The {@code MessagePartFileVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MessagePartFileVariant build() {
            Utils.checkRequired(embedded, "embedded");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(mime, "mime");
            return new MessagePartFileVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code MessagePartFileVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessagePartFileVariant fromJson(String json) {
        return Utils.parse(json, MessagePartFileVariant.class);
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

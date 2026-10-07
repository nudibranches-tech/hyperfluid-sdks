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
 * One image attached to a user turn. The BFF re-encodes it as the <code>data:</code> URL <code>file
 * </code> part opencode expects — verified on opencode 1.18.18: a <code>
 * { type: "file", mime, filename, url: "data:&lt;mime&gt;;base64,…" }</code> part is accepted on
 * <code>/session/{id}/message</code>, stored verbatim in the message list, and handed to the model
 * as an image.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MessageAttachment {
    @JsonProperty("data")
    private String data;

    @JsonProperty("filename")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> filename = JsonField.missing();

    @JsonProperty("mime")
    private String mime;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MessageAttachment() {}

    private MessageAttachment(Builder builder) {
        this.data = builder.data;
        this.filename = builder.filename;
        this.mime = builder.mime;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MessageAttachment}.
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
        builder.data = data;
        builder.filename = filename;
        builder.mime = mime;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Raw bytes, standard base64 (NO <code>data:</code> prefix). Decoded size ≤ 5 MiB.
     *
     * @return the value, never null
     */
    public String data() {
        return Utils.required(data, "data");
    }

    /**
     * Original file name, shown in the transcript. Sanitized before forwarding.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> filename() {
        return filename.asOptional();
    }

    /**
     * Image MIME type; one of <code>image/png</code>, <code>image/jpeg</code>, <code>image/gif
     * </code>, <code>image/webp</code>.
     *
     * @return the value, never null
     */
    public String mime() {
        return Utils.required(mime, "mime");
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
        MessageAttachment that = (MessageAttachment) o;
        return Objects.equals(data, that.data)
                && Objects.equals(filename, that.filename)
                && Objects.equals(mime, that.mime)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data, filename, mime, additionalProperties);
    }

    @Override
    public String toString() {
        return "MessageAttachment{"
                + "data="
                + data
                + ", filename="
                + filename
                + ", mime="
                + mime
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MessageAttachment}. */
    public static final class Builder {
        private String data;
        private JsonField<String> filename = JsonField.missing();
        private String mime;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Raw bytes, standard base64 (NO <code>data:</code> prefix). Decoded size ≤ 5 MiB.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(String data) {
            this.data = data;
            return this;
        }

        /**
         * Original file name, shown in the transcript. Sanitized before forwarding.
         *
         * @param filename the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder filename(String filename) {
            this.filename = JsonField.ofNullable(filename);
            return this;
        }

        /**
         * Image MIME type; one of <code>image/png</code>, <code>image/jpeg</code>, <code>image/gif
         * </code>, <code>image/webp</code>.
         *
         * @param mime the value
         * @return this builder
         */
        public Builder mime(String mime) {
            this.mime = mime;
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
         * The {@code MessageAttachment}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MessageAttachment build() {
            Utils.checkRequired(data, "data");
            Utils.checkRequired(mime, "mime");
            return new MessageAttachment(this);
        }
    }

    /**
     * Parse {@code json} as {@code MessageAttachment}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessageAttachment fromJson(String json) {
        return Utils.parse(json, MessageAttachment.class);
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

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
 * A comment on a Change: about the whole Change, one layer, or one Spec item.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CommentRequest {
    @JsonProperty("body")
    private String body;

    @JsonProperty("item")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> item = JsonField.missing();

    @JsonProperty("layer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Layer> layer = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CommentRequest() {}

    private CommentRequest(Builder builder) {
        this.body = builder.body;
        this.item = builder.item;
        this.layer = builder.layer;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CommentRequest}.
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
        builder.body = body;
        builder.item = item;
        builder.layer = layer;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 1 to 4000 characters once trimmed.
     *
     * @return the value, never null
     */
    public String body() {
        return Utils.required(body, "body");
    }

    /**
     * The key of the Spec item it is about (<code>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>),
     * when it is about one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> item() {
        return item.asOptional();
    }

    /**
     * The {@code layer} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Layer> layer() {
        return layer.asOptional();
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
        CommentRequest that = (CommentRequest) o;
        return Objects.equals(body, that.body)
                && Objects.equals(item, that.item)
                && Objects.equals(layer, that.layer)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(body, item, layer, additionalProperties);
    }

    @Override
    public String toString() {
        return "CommentRequest{"
                + "body="
                + body
                + ", item="
                + item
                + ", layer="
                + layer
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CommentRequest}. */
    public static final class Builder {
        private String body;
        private JsonField<String> item = JsonField.missing();
        private JsonField<Layer> layer = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 1 to 4000 characters once trimmed.
         *
         * @param body the value
         * @return this builder
         */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /**
         * The key of the Spec item it is about (<code>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>),
         * when it is about one.
         *
         * @param item the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder item(String item) {
            this.item = JsonField.ofNullable(item);
            return this;
        }

        /**
         * The {@code layer} property.
         *
         * @param layer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder layer(Layer layer) {
            this.layer = JsonField.ofNullable(layer);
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
         * The {@code CommentRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CommentRequest build() {
            Utils.checkRequired(body, "body");
            return new CommentRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CommentRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CommentRequest fromJson(String json) {
        return Utils.parse(json, CommentRequest.class);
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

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
 * One item that differs between two Specs read from git: its hash before and after, which is what
 * approvals bind to (ADR-0060 D7). Edges are items.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ItemDelta {
    @JsonProperty("ai_drafted")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiDrafted> aiDrafted = JsonField.missing();

    @JsonProperty("body_after")
    private Object bodyAfter;

    @JsonProperty("body_before")
    private Object bodyBefore;

    @JsonProperty("hash_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> hashAfter = JsonField.missing();

    @JsonProperty("hash_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> hashBefore = JsonField.missing();

    @JsonProperty("key")
    private String key;

    @JsonProperty("layer")
    private Layer layer;

    @JsonProperty("op")
    private DeltaOp op;

    @JsonProperty("path")
    private String path;

    @JsonProperty("title")
    private String title;

    @JsonProperty("title_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> titleBefore = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ItemDelta() {}

    private ItemDelta(Builder builder) {
        this.aiDrafted = builder.aiDrafted;
        this.bodyAfter = builder.bodyAfter;
        this.bodyBefore = builder.bodyBefore;
        this.hashAfter = builder.hashAfter;
        this.hashBefore = builder.hashBefore;
        this.key = builder.key;
        this.layer = builder.layer;
        this.op = builder.op;
        this.path = builder.path;
        this.title = builder.title;
        this.titleBefore = builder.titleBefore;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ItemDelta}.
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
        builder.aiDrafted = aiDrafted;
        builder.bodyAfter = bodyAfter;
        builder.bodyBefore = bodyBefore;
        builder.hashAfter = hashAfter;
        builder.hashBefore = hashBefore;
        builder.key = key;
        builder.layer = layer;
        builder.op = op;
        builder.path = path;
        builder.title = title;
        builder.titleBefore = titleBefore;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ai_drafted} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiDrafted> aiDrafted() {
        return aiDrafted.asOptional();
    }

    /**
     * The item as the Change leaves it (absent for an item it removes).
     *
     * @return the value, empty when unset
     */
    public Optional<Object> bodyAfter() {
        return Optional.ofNullable(bodyAfter);
    }

    /**
     * The item as it was before (absent for an item the Change adds): what the before/after of the
     * item drawer shows, field by field.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> bodyBefore() {
        return Optional.ofNullable(bodyBefore);
    }

    /**
     * The {@code hash_after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> hashAfter() {
        return hashAfter.asOptional();
    }

    /**
     * The {@code hash_before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> hashBefore() {
        return hashBefore.asOptional();
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code layer} property.
     *
     * @return the value, never null
     */
    public Layer layer() {
        return Utils.required(layer, "layer");
    }

    /**
     * The {@code op} property.
     *
     * @return the value, never null
     */
    public DeltaOp op() {
        return Utils.required(op, "op");
    }

    /**
     * Where it is written (<code>openspec/specs/&lt;feature&gt;/spec.md</code>, or the Change's
     * delta file): the feature it belongs to.
     *
     * @return the value, empty when unset
     */
    public Optional<String> path() {
        return Optional.ofNullable(path);
    }

    /**
     * The item in words: as the Change leaves it, or as it was for an item it removes.
     *
     * @return the value, empty when unset
     */
    public Optional<String> title() {
        return Optional.ofNullable(title);
    }

    /**
     * The words it had before, when the Change rewrote them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> titleBefore() {
        return titleBefore.asOptional();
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
        ItemDelta that = (ItemDelta) o;
        return Objects.equals(aiDrafted, that.aiDrafted)
                && Objects.equals(bodyAfter, that.bodyAfter)
                && Objects.equals(bodyBefore, that.bodyBefore)
                && Objects.equals(hashAfter, that.hashAfter)
                && Objects.equals(hashBefore, that.hashBefore)
                && Objects.equals(key, that.key)
                && Objects.equals(layer, that.layer)
                && Objects.equals(op, that.op)
                && Objects.equals(path, that.path)
                && Objects.equals(title, that.title)
                && Objects.equals(titleBefore, that.titleBefore)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                aiDrafted,
                bodyAfter,
                bodyBefore,
                hashAfter,
                hashBefore,
                key,
                layer,
                op,
                path,
                title,
                titleBefore,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ItemDelta{"
                + "aiDrafted="
                + aiDrafted
                + ", bodyAfter="
                + bodyAfter
                + ", bodyBefore="
                + bodyBefore
                + ", hashAfter="
                + hashAfter
                + ", hashBefore="
                + hashBefore
                + ", key="
                + key
                + ", layer="
                + layer
                + ", op="
                + op
                + ", path="
                + path
                + ", title="
                + title
                + ", titleBefore="
                + titleBefore
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ItemDelta}. */
    public static final class Builder {
        private JsonField<AiDrafted> aiDrafted = JsonField.missing();
        private Object bodyAfter;
        private Object bodyBefore;
        private JsonField<String> hashAfter = JsonField.missing();
        private JsonField<String> hashBefore = JsonField.missing();
        private String key;
        private Layer layer;
        private DeltaOp op;
        private String path;
        private String title;
        private JsonField<String> titleBefore = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ai_drafted} property.
         *
         * @param aiDrafted the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder aiDrafted(AiDrafted aiDrafted) {
            this.aiDrafted = JsonField.ofNullable(aiDrafted);
            return this;
        }

        /**
         * The item as the Change leaves it (absent for an item it removes).
         *
         * @param bodyAfter the value
         * @return this builder
         */
        public Builder bodyAfter(Object bodyAfter) {
            this.bodyAfter = bodyAfter;
            return this;
        }

        /**
         * The item as it was before (absent for an item the Change adds): what the before/after of
         * the item drawer shows, field by field.
         *
         * @param bodyBefore the value
         * @return this builder
         */
        public Builder bodyBefore(Object bodyBefore) {
            this.bodyBefore = bodyBefore;
            return this;
        }

        /**
         * The {@code hash_after} property.
         *
         * @param hashAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hashAfter(String hashAfter) {
            this.hashAfter = JsonField.ofNullable(hashAfter);
            return this;
        }

        /**
         * The {@code hash_before} property.
         *
         * @param hashBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hashBefore(String hashBefore) {
            this.hashBefore = JsonField.ofNullable(hashBefore);
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code layer} property.
         *
         * @param layer the value
         * @return this builder
         */
        public Builder layer(Layer layer) {
            this.layer = layer;
            return this;
        }

        /**
         * The {@code op} property.
         *
         * @param op the value
         * @return this builder
         */
        public Builder op(DeltaOp op) {
            this.op = op;
            return this;
        }

        /**
         * Where it is written (<code>openspec/specs/&lt;feature&gt;/spec.md</code>, or the Change's
         * delta file): the feature it belongs to.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The item in words: as the Change leaves it, or as it was for an item it removes.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The words it had before, when the Change rewrote them.
         *
         * @param titleBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder titleBefore(String titleBefore) {
            this.titleBefore = JsonField.ofNullable(titleBefore);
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
         * The {@code ItemDelta}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ItemDelta build() {
            Utils.checkRequired(key, "key");
            Utils.checkRequired(layer, "layer");
            Utils.checkRequired(op, "op");
            return new ItemDelta(this);
        }
    }

    /**
     * Parse {@code json} as {@code ItemDelta}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ItemDelta fromJson(String json) {
        return Utils.parse(json, ItemDelta.class);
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

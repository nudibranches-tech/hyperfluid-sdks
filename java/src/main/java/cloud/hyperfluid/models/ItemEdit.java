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
 * One edit of one item. <code>body</code> is the item as the caller wants it, by kind: Need <code>
 * {text, shall}</code>, Rule <code>{text}</code>, Example <code>
 * {need, rules, given, when, then, title?}</code>, Access <code>{role, entity, actions}</code>,
 * Entity <code>{label, fields, id?}</code> (each field <code>{label, kind,
 * required?, values?, refers_to?, id?}</code>), Decision <code>{title, text?, status}</code>,
 * Resource <code>{id, part,
 * kind, name, config?, existing?, previews?}</code> (as <code>resources.yaml</code> writes it; a
 * modify keeps its id and its kind).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ItemEdit {
    @JsonProperty("body")
    private Object body;

    @JsonProperty("capability")
    private String capability;

    @JsonProperty("expected_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expectedHash = JsonField.missing();

    @JsonProperty("item_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> itemId = JsonField.missing();

    @JsonProperty("kind")
    private EditKind kind;

    @JsonProperty("op")
    private EditOp op;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ItemEdit() {}

    private ItemEdit(Builder builder) {
        this.body = builder.body;
        this.capability = builder.capability;
        this.expectedHash = builder.expectedHash;
        this.itemId = builder.itemId;
        this.kind = builder.kind;
        this.op = builder.op;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ItemEdit}.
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
        builder.capability = capability;
        builder.expectedHash = expectedHash;
        builder.itemId = itemId;
        builder.kind = kind;
        builder.op = op;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code body} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> body() {
        return Optional.ofNullable(body);
    }

    /**
     * The capability (<code>specs/&lt;capability&gt;/</code>) the item is written in.
     *
     * @return the value, never null
     */
    public String capability() {
        return Utils.required(capability, "capability");
    }

    /**
     * The item's hash as the caller read it: an item that changed since is 409 <code>item_moved
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> expectedHash() {
        return expectedHash.asOptional();
    }

    /**
     * The item to modify or remove; absent for an add, which gets the next display id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> itemId() {
        return itemId.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public EditKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code op} property.
     *
     * @return the value, never null
     */
    public EditOp op() {
        return Utils.required(op, "op");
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
        ItemEdit that = (ItemEdit) o;
        return Objects.equals(body, that.body)
                && Objects.equals(capability, that.capability)
                && Objects.equals(expectedHash, that.expectedHash)
                && Objects.equals(itemId, that.itemId)
                && Objects.equals(kind, that.kind)
                && Objects.equals(op, that.op)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(body, capability, expectedHash, itemId, kind, op, additionalProperties);
    }

    @Override
    public String toString() {
        return "ItemEdit{"
                + "body="
                + body
                + ", capability="
                + capability
                + ", expectedHash="
                + expectedHash
                + ", itemId="
                + itemId
                + ", kind="
                + kind
                + ", op="
                + op
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ItemEdit}. */
    public static final class Builder {
        private Object body;
        private String capability;
        private JsonField<String> expectedHash = JsonField.missing();
        private JsonField<String> itemId = JsonField.missing();
        private EditKind kind;
        private EditOp op;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code body} property.
         *
         * @param body the value
         * @return this builder
         */
        public Builder body(Object body) {
            this.body = body;
            return this;
        }

        /**
         * The capability (<code>specs/&lt;capability&gt;/</code>) the item is written in.
         *
         * @param capability the value
         * @return this builder
         */
        public Builder capability(String capability) {
            this.capability = capability;
            return this;
        }

        /**
         * The item's hash as the caller read it: an item that changed since is 409 <code>item_moved
         * </code>.
         *
         * @param expectedHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expectedHash(String expectedHash) {
            this.expectedHash = JsonField.ofNullable(expectedHash);
            return this;
        }

        /**
         * The item to modify or remove; absent for an add, which gets the next display id.
         *
         * @param itemId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder itemId(String itemId) {
            this.itemId = JsonField.ofNullable(itemId);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(EditKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code op} property.
         *
         * @param op the value
         * @return this builder
         */
        public Builder op(EditOp op) {
            this.op = op;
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
         * The {@code ItemEdit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ItemEdit build() {
            Utils.checkRequired(capability, "capability");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(op, "op");
            return new ItemEdit(this);
        }
    }

    /**
     * Parse {@code json} as {@code ItemEdit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ItemEdit fromJson(String json) {
        return Utils.parse(json, ItemEdit.class);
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

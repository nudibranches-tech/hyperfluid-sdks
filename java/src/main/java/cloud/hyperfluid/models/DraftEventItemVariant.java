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
 * An item of a capability, checked.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftEventItemVariant {
    @JsonProperty("body")
    private Map<String, Object> body;

    @JsonProperty("capability")
    private String capability;

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("op")
    private EditOp op;

    @JsonProperty("type")
    private String type = "item";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftEventItemVariant() {}

    private DraftEventItemVariant(Builder builder) {
        this.body = Utils.copyMap(builder.body);
        this.capability = builder.capability;
        this.id = builder.id;
        this.kind = builder.kind;
        this.op = builder.op;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftEventItemVariant}.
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
        builder.body = Utils.mutableMap(body);
        builder.capability = capability;
        builder.id = id;
        builder.kind = kind;
        builder.op = op;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The item: Need <code>{text, shall}</code>, Rule <code>{text}</code>, Access <code>
     * {role, entity, actions}</code>, Example <code>{need, rules, title, given, when, then}</code>.
     *
     * @return the value, never null
     */
    public Map<String, Object> body() {
        return Utils.required(body, "body");
    }

    /**
     * The {@code capability} property.
     *
     * @return the value, never null
     */
    public String capability() {
        return Utils.required(capability, "capability");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * <code>need</code>, <code>rule</code>, <code>access</code> or <code>example</code>.
     *
     * @return the value, never null
     */
    public String kind() {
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
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        DraftEventItemVariant that = (DraftEventItemVariant) o;
        return Objects.equals(body, that.body)
                && Objects.equals(capability, that.capability)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(op, that.op)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(body, capability, id, kind, op, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftEventItemVariant{"
                + "body="
                + body
                + ", capability="
                + capability
                + ", id="
                + id
                + ", kind="
                + kind
                + ", op="
                + op
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftEventItemVariant}. */
    public static final class Builder {
        private Map<String, Object> body;
        private String capability;
        private String id;
        private String kind;
        private EditOp op;
        private String type = "item";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The item: Need <code>{text, shall}</code>, Rule <code>{text}</code>, Access <code>
         * {role, entity, actions}</code>, Example <code>{need, rules, title, given, when, then}
         * </code>.
         *
         * @param body the value
         * @return this builder
         */
        public Builder body(Map<String, Object> body) {
            this.body = Utils.mutableMap(body);
            return this;
        }

        /**
         * Puts an entry in {@code body}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putBodyItem(String key, Object item) {
            if (this.body == null) {
                this.body = new LinkedHashMap<>();
            }
            this.body.put(key, item);
            return this;
        }

        /**
         * The {@code capability} property.
         *
         * @param capability the value
         * @return this builder
         */
        public Builder capability(String capability) {
            this.capability = capability;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <code>need</code>, <code>rule</code>, <code>access</code> or <code>example</code>.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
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
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code DraftEventItemVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftEventItemVariant build() {
            Utils.checkRequired(body, "body");
            Utils.checkRequired(capability, "capability");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(op, "op");
            Utils.checkRequired(type, "type");
            return new DraftEventItemVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftEventItemVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftEventItemVariant fromJson(String json) {
        return Utils.parse(json, DraftEventItemVariant.class);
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

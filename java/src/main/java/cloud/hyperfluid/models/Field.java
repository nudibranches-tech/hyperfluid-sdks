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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class Field {
    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private FieldKind kind;

    @JsonProperty("label")
    private String label;

    @JsonProperty("refers_to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> refersTo = JsonField.missing();

    @JsonProperty("required")
    private Boolean required;

    @JsonProperty("values")
    private List<String> values;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Field() {}

    private Field(Builder builder) {
        this.id = builder.id;
        this.kind = builder.kind;
        this.label = builder.label;
        this.refersTo = builder.refersTo;
        this.required = builder.required;
        this.values = Utils.copyList(builder.values);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Field}.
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
        builder.id = id;
        builder.kind = kind;
        builder.label = label;
        builder.refersTo = refersTo;
        builder.required = required;
        builder.values = Utils.mutableList(values);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public FieldKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code label} property.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * The entity a <code>ref</code> points to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> refersTo() {
        return refersTo.asOptional();
    }

    /**
     * The {@code required} property.
     *
     * @return the value, never null
     */
    public Boolean required() {
        return Utils.required(required, "required");
    }

    /**
     * The allowed values of an <code>enum</code>; empty for every other kind.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> values() {
        return Optional.ofNullable(values);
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
        Field that = (Field) o;
        return Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(label, that.label)
                && Objects.equals(refersTo, that.refersTo)
                && Objects.equals(required, that.required)
                && Objects.equals(values, that.values)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, kind, label, refersTo, required, values, additionalProperties);
    }

    @Override
    public String toString() {
        return "Field{"
                + "id="
                + id
                + ", kind="
                + kind
                + ", label="
                + label
                + ", refersTo="
                + refersTo
                + ", required="
                + required
                + ", values="
                + values
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Field}. */
    public static final class Builder {
        private String id;
        private FieldKind kind;
        private String label;
        private JsonField<String> refersTo = JsonField.missing();
        private Boolean required;
        private List<String> values;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(FieldKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code label} property.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * The entity a <code>ref</code> points to.
         *
         * @param refersTo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refersTo(String refersTo) {
            this.refersTo = JsonField.ofNullable(refersTo);
            return this;
        }

        /**
         * The {@code required} property.
         *
         * @param required the value
         * @return this builder
         */
        public Builder required(Boolean required) {
            this.required = required;
            return this;
        }

        /**
         * The allowed values of an <code>enum</code>; empty for every other kind.
         *
         * @param values the value
         * @return this builder
         */
        public Builder values(List<String> values) {
            this.values = Utils.mutableList(values);
            return this;
        }

        /**
         * Adds an item to {@code values}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addValuesItem(String item) {
            if (this.values == null) {
                this.values = new ArrayList<>();
            }
            this.values.add(item);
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
         * The {@code Field}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Field build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(label, "label");
            Utils.checkRequired(required, "required");
            return new Field(this);
        }
    }

    /**
     * Parse {@code json} as {@code Field}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Field fromJson(String json) {
        return Utils.parse(json, Field.class);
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

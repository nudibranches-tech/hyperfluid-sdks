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
 * A Spec edit the Builder proposed, as the activity recorded it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProposedItemRef {
    @JsonProperty("capability")
    private String capability;

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("op")
    private String op;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProposedItemRef() {}

    private ProposedItemRef(Builder builder) {
        this.capability = builder.capability;
        this.id = builder.id;
        this.kind = builder.kind;
        this.op = builder.op;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProposedItemRef}.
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
        builder.capability = capability;
        builder.id = id;
        builder.kind = kind;
        builder.op = op;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The feature it is written in.
     *
     * @return the value, never null
     */
    public String capability() {
        return Utils.required(capability, "capability");
    }

    /**
     * The item's id; absent for an add (it gets one when it is kept).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * <code>need</code>, <code>rule</code>, <code>example</code>, <code>access</code>…
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * <code>add</code>, <code>modify</code> or <code>remove</code>.
     *
     * @return the value, never null
     */
    public String op() {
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
        ProposedItemRef that = (ProposedItemRef) o;
        return Objects.equals(capability, that.capability)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(op, that.op)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capability, id, kind, op, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProposedItemRef{"
                + "capability="
                + capability
                + ", id="
                + id
                + ", kind="
                + kind
                + ", op="
                + op
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProposedItemRef}. */
    public static final class Builder {
        private String capability;
        private JsonField<String> id = JsonField.missing();
        private String kind;
        private String op;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The feature it is written in.
         *
         * @param capability the value
         * @return this builder
         */
        public Builder capability(String capability) {
            this.capability = capability;
            return this;
        }

        /**
         * The item's id; absent for an add (it gets one when it is kept).
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * <code>need</code>, <code>rule</code>, <code>example</code>, <code>access</code>…
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * <code>add</code>, <code>modify</code> or <code>remove</code>.
         *
         * @param op the value
         * @return this builder
         */
        public Builder op(String op) {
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
         * The {@code ProposedItemRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProposedItemRef build() {
            Utils.checkRequired(capability, "capability");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(op, "op");
            return new ProposedItemRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProposedItemRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProposedItemRef fromJson(String json) {
        return Utils.parse(json, ProposedItemRef.class);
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

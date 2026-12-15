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
 * An arrow of the diagram.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchLink {
    @JsonProperty("declared_in")
    private FactOrigin declaredIn;

    @JsonProperty("from")
    private String from;

    @JsonProperty("kind")
    private LinkKind kind;

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> product = JsonField.missing();

    @JsonProperty("to")
    private String to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchLink() {}

    private ArchLink(Builder builder) {
        this.declaredIn = builder.declaredIn;
        this.from = builder.from;
        this.kind = builder.kind;
        this.label = builder.label;
        this.product = builder.product;
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchLink}.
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
        builder.declaredIn = declaredIn;
        builder.from = from;
        builder.kind = kind;
        builder.label = label;
        builder.product = product;
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code declared_in} property.
     *
     * @return the value, never null
     */
    public FactOrigin declaredIn() {
        return Utils.required(declaredIn, "declared_in");
    }

    /**
     * A part's slug, or <code>users</code>.
     *
     * @return the value, never null
     */
    public String from() {
        return Utils.required(from, "from");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public LinkKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * <code>:8000</code>, a version range.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
    }

    /**
     * <code>uses</code> another product's Interface: that product.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> product() {
        return product.asOptional();
    }

    /**
     * A part's slug, a database's or resource's id, or an Interface's key.
     *
     * @return the value, never null
     */
    public String to() {
        return Utils.required(to, "to");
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
        ArchLink that = (ArchLink) o;
        return Objects.equals(declaredIn, that.declaredIn)
                && Objects.equals(from, that.from)
                && Objects.equals(kind, that.kind)
                && Objects.equals(label, that.label)
                && Objects.equals(product, that.product)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(declaredIn, from, kind, label, product, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchLink{"
                + "declaredIn="
                + declaredIn
                + ", from="
                + from
                + ", kind="
                + kind
                + ", label="
                + label
                + ", product="
                + product
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchLink}. */
    public static final class Builder {
        private FactOrigin declaredIn;
        private String from;
        private LinkKind kind;
        private JsonField<String> label = JsonField.missing();
        private JsonField<String> product = JsonField.missing();
        private String to;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code declared_in} property.
         *
         * @param declaredIn the value
         * @return this builder
         */
        public Builder declaredIn(FactOrigin declaredIn) {
            this.declaredIn = declaredIn;
            return this;
        }

        /**
         * A part's slug, or <code>users</code>.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(LinkKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * <code>:8000</code>, a version range.
         *
         * @param label the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder label(String label) {
            this.label = JsonField.ofNullable(label);
            return this;
        }

        /**
         * <code>uses</code> another product's Interface: that product.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(String product) {
            this.product = JsonField.ofNullable(product);
            return this;
        }

        /**
         * A part's slug, a database's or resource's id, or an Interface's key.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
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
         * The {@code ArchLink}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchLink build() {
            Utils.checkRequired(declaredIn, "declared_in");
            Utils.checkRequired(from, "from");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(to, "to");
            return new ArchLink(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchLink}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchLink fromJson(String json) {
        return Utils.parse(json, ArchLink.class);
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

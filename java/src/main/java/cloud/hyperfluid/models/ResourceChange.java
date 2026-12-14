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
 * A resource the version adds, removes, or whose model now resolves to another one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceChange {
    @JsonProperty("external")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> external = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private YggResourceKind kind;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("monthly_credits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> monthlyCredits = JsonField.missing();

    @JsonProperty("op")
    private DeltaOp op;

    @JsonProperty("purpose")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> purpose = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceChange() {}

    private ResourceChange(Builder builder) {
        this.external = builder.external;
        this.id = builder.id;
        this.kind = builder.kind;
        this.model = builder.model;
        this.monthlyCredits = builder.monthlyCredits;
        this.op = builder.op;
        this.purpose = builder.purpose;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceChange}.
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
        builder.external = external;
        builder.id = id;
        builder.kind = kind;
        builder.model = model;
        builder.monthlyCredits = monthlyCredits;
        builder.op = op;
        builder.purpose = purpose;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A model served by an outside provider.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> external() {
        return external.asOptional();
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
    public YggResourceKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The model it resolves to with the organization's offer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The monthly ceiling of a model's key in Production, in credits; absent for anything else.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> monthlyCredits() {
        return monthlyCredits.asOptional();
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
     * What a model is for (<code>chat</code>, <code>ocr</code>...).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> purpose() {
        return purpose.asOptional();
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
        ResourceChange that = (ResourceChange) o;
        return Objects.equals(external, that.external)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(model, that.model)
                && Objects.equals(monthlyCredits, that.monthlyCredits)
                && Objects.equals(op, that.op)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                external, id, kind, model, monthlyCredits, op, purpose, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceChange{"
                + "external="
                + external
                + ", id="
                + id
                + ", kind="
                + kind
                + ", model="
                + model
                + ", monthlyCredits="
                + monthlyCredits
                + ", op="
                + op
                + ", purpose="
                + purpose
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceChange}. */
    public static final class Builder {
        private JsonField<Boolean> external = JsonField.missing();
        private String id;
        private YggResourceKind kind;
        private JsonField<String> model = JsonField.missing();
        private JsonField<Long> monthlyCredits = JsonField.missing();
        private DeltaOp op;
        private JsonField<String> purpose = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A model served by an outside provider.
         *
         * @param external the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder external(Boolean external) {
            this.external = JsonField.ofNullable(external);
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(YggResourceKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The model it resolves to with the organization's offer.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The monthly ceiling of a model's key in Production, in credits; absent for anything else.
         *
         * @param monthlyCredits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder monthlyCredits(Long monthlyCredits) {
            this.monthlyCredits = JsonField.ofNullable(monthlyCredits);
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
         * What a model is for (<code>chat</code>, <code>ocr</code>...).
         *
         * @param purpose the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purpose(String purpose) {
            this.purpose = JsonField.ofNullable(purpose);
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
         * The {@code ResourceChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceChange build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(op, "op");
            return new ResourceChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceChange fromJson(String json) {
        return Utils.parse(json, ResourceChange.class);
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

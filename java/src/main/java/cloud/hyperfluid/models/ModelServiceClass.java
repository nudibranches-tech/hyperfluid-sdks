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
 * The service class the organization gets on one model (D8).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelServiceClass {
    @JsonProperty("class_applies")
    private Boolean classApplies;

    @JsonProperty("model")
    private String model;

    @JsonProperty("owner")
    private ModelOwner owner;

    @JsonProperty("reserved_slots")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> reservedSlots = JsonField.missing();

    @JsonProperty("service_class")
    private String serviceClass;

    @JsonProperty("source")
    private ClassSource source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelServiceClass() {}

    private ModelServiceClass(Builder builder) {
        this.classApplies = builder.classApplies;
        this.model = builder.model;
        this.owner = builder.owner;
        this.reservedSlots = builder.reservedSlots;
        this.serviceClass = builder.serviceClass;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelServiceClass}.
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
        builder.classApplies = classApplies;
        builder.model = model;
        builder.owner = owner;
        builder.reservedSlots = reservedSlots;
        builder.serviceClass = serviceClass;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The model's policy has a <code>priority</code> block, so classes are in force on it. False:
     * the gateway applies no class and serves in arrival order.
     *
     * @return the value, never null
     */
    public Boolean classApplies() {
        return Utils.required(classApplies, "class_applies");
    }

    /**
     * The {@code model} property.
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, never null
     */
    public ModelOwner owner() {
        return Utils.required(owner, "owner");
    }

    /**
     * Reserved slots listed for the organization on this model, cluster-wide.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> reservedSlots() {
        return reservedSlots.asOptional();
    }

    /**
     * The {@code service_class} property.
     *
     * @return the value, never null
     */
    public String serviceClass() {
        return Utils.required(serviceClass, "service_class");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public ClassSource source() {
        return Utils.required(source, "source");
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
        ModelServiceClass that = (ModelServiceClass) o;
        return Objects.equals(classApplies, that.classApplies)
                && Objects.equals(model, that.model)
                && Objects.equals(owner, that.owner)
                && Objects.equals(reservedSlots, that.reservedSlots)
                && Objects.equals(serviceClass, that.serviceClass)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                classApplies,
                model,
                owner,
                reservedSlots,
                serviceClass,
                source,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelServiceClass{"
                + "classApplies="
                + classApplies
                + ", model="
                + model
                + ", owner="
                + owner
                + ", reservedSlots="
                + reservedSlots
                + ", serviceClass="
                + serviceClass
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelServiceClass}. */
    public static final class Builder {
        private Boolean classApplies;
        private String model;
        private ModelOwner owner;
        private JsonField<Integer> reservedSlots = JsonField.missing();
        private String serviceClass;
        private ClassSource source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The model's policy has a <code>priority</code> block, so classes are in force on it.
         * False: the gateway applies no class and serves in arrival order.
         *
         * @param classApplies the value
         * @return this builder
         */
        public Builder classApplies(Boolean classApplies) {
            this.classApplies = classApplies;
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value
         * @return this builder
         */
        public Builder owner(ModelOwner owner) {
            this.owner = owner;
            return this;
        }

        /**
         * Reserved slots listed for the organization on this model, cluster-wide.
         *
         * @param reservedSlots the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reservedSlots(Integer reservedSlots) {
            this.reservedSlots = JsonField.ofNullable(reservedSlots);
            return this;
        }

        /**
         * The {@code service_class} property.
         *
         * @param serviceClass the value
         * @return this builder
         */
        public Builder serviceClass(String serviceClass) {
            this.serviceClass = serviceClass;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(ClassSource source) {
            this.source = source;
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
         * The {@code ModelServiceClass}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelServiceClass build() {
            Utils.checkRequired(classApplies, "class_applies");
            Utils.checkRequired(model, "model");
            Utils.checkRequired(owner, "owner");
            Utils.checkRequired(serviceClass, "service_class");
            Utils.checkRequired(source, "source");
            return new ModelServiceClass(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelServiceClass}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelServiceClass fromJson(String json) {
        return Utils.parse(json, ModelServiceClass.class);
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

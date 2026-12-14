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
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What a version touches that a rule may ask about. Named <code>YggRuleCondition</code> in the API:
 * another schema of the console is called <code>Condition</code>.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = YggRuleCondition.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = YggRuleCondition.External.class, name = "external"),
    @JsonSubTypes.Type(value = YggRuleCondition.UsesModel.class, name = "uses_model"),
    @JsonSubTypes.Type(value = YggRuleCondition.AddsResource.class, name = "adds_resource"),
    @JsonSubTypes.Type(value = YggRuleCondition.OverBudget.class, name = "over_budget"),
    @JsonSubTypes.Type(value = YggRuleCondition.Always.class, name = "always")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class YggRuleCondition {

    private YggRuleCondition() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code external} variant.
     *
     * @return whether it is
     */
    public final boolean isExternal() {
        return this instanceof External;
    }

    /**
     * This value as the {@code external} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final External asExternal() {
        if (this instanceof External) {
            return (External) this;
        }
        throw new IllegalStateException("not the external variant: " + type());
    }

    /**
     * Whether this is the {@code uses_model} variant.
     *
     * @return whether it is
     */
    public final boolean isUsesModel() {
        return this instanceof UsesModel;
    }

    /**
     * This value as the {@code uses_model} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final UsesModel asUsesModel() {
        if (this instanceof UsesModel) {
            return (UsesModel) this;
        }
        throw new IllegalStateException("not the uses_model variant: " + type());
    }

    /**
     * Whether this is the {@code adds_resource} variant.
     *
     * @return whether it is
     */
    public final boolean isAddsResource() {
        return this instanceof AddsResource;
    }

    /**
     * This value as the {@code adds_resource} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AddsResource asAddsResource() {
        if (this instanceof AddsResource) {
            return (AddsResource) this;
        }
        throw new IllegalStateException("not the adds_resource variant: " + type());
    }

    /**
     * Whether this is the {@code over_budget} variant.
     *
     * @return whether it is
     */
    public final boolean isOverBudget() {
        return this instanceof OverBudget;
    }

    /**
     * This value as the {@code over_budget} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final OverBudget asOverBudget() {
        if (this instanceof OverBudget) {
            return (OverBudget) this;
        }
        throw new IllegalStateException("not the over_budget variant: " + type());
    }

    /**
     * Whether this is the {@code always} variant.
     *
     * @return whether it is
     */
    public final boolean isAlways() {
        return this instanceof Always;
    }

    /**
     * This value as the {@code always} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Always asAlways() {
        if (this instanceof Always) {
            return (Always) this;
        }
        throw new IllegalStateException("not the always variant: " + type());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + type());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code external} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitExternal(YggRuleConditionExternalVariant value);

        /**
         * Visits the {@code uses_model} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitUsesModel(YggRuleConditionUsesModelVariant value);

        /**
         * Visits the {@code adds_resource} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAddsResource(YggRuleConditionAddsResourceVariant value);

        /**
         * Visits the {@code over_budget} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOverBudget(YggRuleConditionOverBudgetVariant value);

        /**
         * Visits the {@code always} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAlways(YggRuleConditionAlwaysVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown YggRuleCondition variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code YggRuleCondition}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static YggRuleCondition fromJson(String json) {
        return Utils.parse(json, YggRuleCondition.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code external} variant. */
    @JsonTypeName("external")
    public static final class External extends YggRuleCondition {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private YggRuleConditionExternalVariant data;

        private External() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public External(YggRuleConditionExternalVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static External of(YggRuleConditionExternalVariant data) {
            return new External(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "external";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public YggRuleConditionExternalVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            External that = (External) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "External{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitExternal(data);
        }
    }

    /** The {@code uses_model} variant. */
    @JsonTypeName("uses_model")
    public static final class UsesModel extends YggRuleCondition {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private YggRuleConditionUsesModelVariant data;

        private UsesModel() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public UsesModel(YggRuleConditionUsesModelVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static UsesModel of(YggRuleConditionUsesModelVariant data) {
            return new UsesModel(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "uses_model";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public YggRuleConditionUsesModelVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            UsesModel that = (UsesModel) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "UsesModel{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUsesModel(data);
        }
    }

    /** The {@code adds_resource} variant. */
    @JsonTypeName("adds_resource")
    public static final class AddsResource extends YggRuleCondition {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private YggRuleConditionAddsResourceVariant data;

        private AddsResource() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AddsResource(YggRuleConditionAddsResourceVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AddsResource of(YggRuleConditionAddsResourceVariant data) {
            return new AddsResource(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "adds_resource";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public YggRuleConditionAddsResourceVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AddsResource that = (AddsResource) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AddsResource{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAddsResource(data);
        }
    }

    /** The {@code over_budget} variant. */
    @JsonTypeName("over_budget")
    public static final class OverBudget extends YggRuleCondition {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private YggRuleConditionOverBudgetVariant data;

        private OverBudget() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public OverBudget(YggRuleConditionOverBudgetVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static OverBudget of(YggRuleConditionOverBudgetVariant data) {
            return new OverBudget(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "over_budget";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public YggRuleConditionOverBudgetVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            OverBudget that = (OverBudget) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "OverBudget{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOverBudget(data);
        }
    }

    /** The {@code always} variant. */
    @JsonTypeName("always")
    public static final class Always extends YggRuleCondition {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private YggRuleConditionAlwaysVariant data;

        private Always() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Always(YggRuleConditionAlwaysVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Always of(YggRuleConditionAlwaysVariant data) {
            return new Always(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "always";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public YggRuleConditionAlwaysVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Always that = (Always) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Always{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAlways(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends YggRuleCondition {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}

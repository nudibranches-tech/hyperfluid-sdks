// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Unions;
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
 * Full label definition supporting both static and dynamic types. This is the primary type used for
 * document classification labels.
 *
 * <p>Example YAML: ```yaml # Static label - id: facture_eau type: static description: "Water
 * utility invoices"
 *
 * <p># Dynamic label with placeholders - id: travaux type: dynamic description: "Construction work
 * documents" format: "TRAVAUX/{year}/{date}-{work_name}" placeholders: - id: year source: "Extract
 * the year from the document" format: "YYYY" rules: ["Must be 4 digits"] ```
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = Label.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Label.Static.class, name = "static"),
    @JsonSubTypes.Type(value = Label.Dynamic.class, name = "dynamic")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class Label {
    @JsonProperty("description")
    private String description;

    @JsonProperty("id")
    private String id;

    private Label() {}

    /**
     * Human-readable description for LLM classification
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * A copy of this value with {@code description} set.
     *
     * @param description the value
     * @return the copy
     */
    public Label withDescription(String description) {
        Label copy = Unions.convert(this, Label.class);
        copy.description = description;
        return copy;
    }

    /**
     * Unique identifier for this label
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * A copy of this value with {@code id} set.
     *
     * @param id the value
     * @return the copy
     */
    public Label withId(String id) {
        Label copy = Unions.convert(this, Label.class);
        copy.id = id;
        return copy;
    }

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code static} variant.
     *
     * @return whether it is
     */
    public final boolean isStatic() {
        return this instanceof Static;
    }

    /**
     * This value as the {@code static} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Static asStatic() {
        if (this instanceof Static) {
            return (Static) this;
        }
        throw new IllegalStateException("not the static variant: " + type());
    }

    /**
     * Whether this is the {@code dynamic} variant.
     *
     * @return whether it is
     */
    public final boolean isDynamic() {
        return this instanceof Dynamic;
    }

    /**
     * This value as the {@code dynamic} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Dynamic asDynamic() {
        if (this instanceof Dynamic) {
            return (Dynamic) this;
        }
        throw new IllegalStateException("not the dynamic variant: " + type());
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
         * Visits the {@code static} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitStatic(LabelTypeStaticVariant value);

        /**
         * Visits the {@code dynamic} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDynamic(LabelTypeDynamicVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown Label variant: " + value.type());
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Label that = (Label) o;
        return Objects.equals(description, that.description) && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, id);
    }

    @Override
    public String toString() {
        return "Label{" + "description=" + description + ", id=" + id + "}";
    }

    /**
     * Parse {@code json} as {@code Label}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Label fromJson(String json) {
        return Utils.parse(json, Label.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code static} variant. */
    @JsonTypeName("static")
    public static final class Static extends Label {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private LabelTypeStaticVariant data;

        private Static() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Static(LabelTypeStaticVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Static of(LabelTypeStaticVariant data) {
            return new Static(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "static";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LabelTypeStaticVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass() || !super.equals(o)) {
                return false;
            }
            Static that = (Static) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), data);
        }

        @Override
        public String toString() {
            return "Static{" + super.toString() + ", " + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitStatic(data);
        }
    }

    /** The {@code dynamic} variant. */
    @JsonTypeName("dynamic")
    public static final class Dynamic extends Label {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private LabelTypeDynamicVariant data;

        private Dynamic() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Dynamic(LabelTypeDynamicVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Dynamic of(LabelTypeDynamicVariant data) {
            return new Dynamic(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "dynamic";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LabelTypeDynamicVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass() || !super.equals(o)) {
                return false;
            }
            Dynamic that = (Dynamic) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), data);
        }

        @Override
        public String toString() {
            return "Dynamic{" + super.toString() + ", " + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDynamic(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends Label {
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
            if (o == null || getClass() != o.getClass() || !super.equals(o)) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + super.toString()
                    + ", "
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}

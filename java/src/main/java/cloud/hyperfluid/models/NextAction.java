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
 * One of the variants below, told apart by {@code kind}. A value this version of the SDK does not
 * know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = NextAction.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = NextAction.WidenWindow.class, name = "widen_window"),
    @JsonSubTypes.Type(value = NextAction.KeepDigging.class, name = "keep_digging")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class NextAction {

    private NextAction() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code widen_window} variant.
     *
     * @return whether it is
     */
    public final boolean isWidenWindow() {
        return this instanceof WidenWindow;
    }

    /**
     * This value as the {@code widen_window} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WidenWindow asWidenWindow() {
        if (this instanceof WidenWindow) {
            return (WidenWindow) this;
        }
        throw new IllegalStateException("not the widen_window variant: " + kind());
    }

    /**
     * Whether this is the {@code keep_digging} variant.
     *
     * @return whether it is
     */
    public final boolean isKeepDigging() {
        return this instanceof KeepDigging;
    }

    /**
     * This value as the {@code keep_digging} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final KeepDigging asKeepDigging() {
        if (this instanceof KeepDigging) {
            return (KeepDigging) this;
        }
        throw new IllegalStateException("not the keep_digging variant: " + kind());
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
        throw new IllegalStateException("not a known variant: " + kind());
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
         * Visits the {@code widen_window} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWidenWindow(NextActionWidenWindowVariant value);

        /**
         * Visits the {@code keep_digging} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitKeepDigging(NextActionKeepDiggingVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown NextAction variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code NextAction}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextAction fromJson(String json) {
        return Utils.parse(json, NextAction.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code widen_window} variant. */
    @JsonTypeName("widen_window")
    public static final class WidenWindow extends NextAction {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private NextActionWidenWindowVariant data;

        private WidenWindow() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WidenWindow(NextActionWidenWindowVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WidenWindow of(NextActionWidenWindowVariant data) {
            return new WidenWindow(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "widen_window";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public NextActionWidenWindowVariant data() {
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
            WidenWindow that = (WidenWindow) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WidenWindow{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWidenWindow(data);
        }
    }

    /** The {@code keep_digging} variant. */
    @JsonTypeName("keep_digging")
    public static final class KeepDigging extends NextAction {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private NextActionKeepDiggingVariant data;

        private KeepDigging() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public KeepDigging(NextActionKeepDiggingVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static KeepDigging of(NextActionKeepDiggingVariant data) {
            return new KeepDigging(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "keep_digging";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public NextActionKeepDiggingVariant data() {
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
            KeepDigging that = (KeepDigging) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "KeepDigging{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitKeepDigging(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends NextAction {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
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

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
 * A runner's size: one of the named rungs, or <code>custom</code> with explicit quantities. The
 * named rungs' cpu/memory/disk are published by <code>GET /api/v1/ci/runner-flavors</code>,
 * together with the bounds a custom size must fit in.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = RunnerFlavorDto.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = RunnerFlavorDto.S.class, name = "s"),
    @JsonSubTypes.Type(value = RunnerFlavorDto.M.class, name = "m"),
    @JsonSubTypes.Type(value = RunnerFlavorDto.L.class, name = "l"),
    @JsonSubTypes.Type(value = RunnerFlavorDto.Xl.class, name = "xl"),
    @JsonSubTypes.Type(value = RunnerFlavorDto.C2.class, name = "c2"),
    @JsonSubTypes.Type(value = RunnerFlavorDto.C3.class, name = "c3"),
    @JsonSubTypes.Type(value = RunnerFlavorDto.C4.class, name = "c4"),
    @JsonSubTypes.Type(value = RunnerFlavorDto.C8.class, name = "c8"),
    @JsonSubTypes.Type(value = RunnerFlavorDto.Custom.class, name = "custom")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class RunnerFlavorDto {

    private RunnerFlavorDto() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code s} variant.
     *
     * @return whether it is
     */
    public final boolean isS() {
        return this instanceof S;
    }

    /**
     * This value as the {@code s} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final S asS() {
        if (this instanceof S) {
            return (S) this;
        }
        throw new IllegalStateException("not the s variant: " + kind());
    }

    /**
     * Whether this is the {@code m} variant.
     *
     * @return whether it is
     */
    public final boolean isM() {
        return this instanceof M;
    }

    /**
     * This value as the {@code m} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final M asM() {
        if (this instanceof M) {
            return (M) this;
        }
        throw new IllegalStateException("not the m variant: " + kind());
    }

    /**
     * Whether this is the {@code l} variant.
     *
     * @return whether it is
     */
    public final boolean isL() {
        return this instanceof L;
    }

    /**
     * This value as the {@code l} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final L asL() {
        if (this instanceof L) {
            return (L) this;
        }
        throw new IllegalStateException("not the l variant: " + kind());
    }

    /**
     * Whether this is the {@code xl} variant.
     *
     * @return whether it is
     */
    public final boolean isXl() {
        return this instanceof Xl;
    }

    /**
     * This value as the {@code xl} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Xl asXl() {
        if (this instanceof Xl) {
            return (Xl) this;
        }
        throw new IllegalStateException("not the xl variant: " + kind());
    }

    /**
     * Whether this is the {@code c2} variant.
     *
     * @return whether it is
     */
    public final boolean isC2() {
        return this instanceof C2;
    }

    /**
     * This value as the {@code c2} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final C2 asC2() {
        if (this instanceof C2) {
            return (C2) this;
        }
        throw new IllegalStateException("not the c2 variant: " + kind());
    }

    /**
     * Whether this is the {@code c3} variant.
     *
     * @return whether it is
     */
    public final boolean isC3() {
        return this instanceof C3;
    }

    /**
     * This value as the {@code c3} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final C3 asC3() {
        if (this instanceof C3) {
            return (C3) this;
        }
        throw new IllegalStateException("not the c3 variant: " + kind());
    }

    /**
     * Whether this is the {@code c4} variant.
     *
     * @return whether it is
     */
    public final boolean isC4() {
        return this instanceof C4;
    }

    /**
     * This value as the {@code c4} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final C4 asC4() {
        if (this instanceof C4) {
            return (C4) this;
        }
        throw new IllegalStateException("not the c4 variant: " + kind());
    }

    /**
     * Whether this is the {@code c8} variant.
     *
     * @return whether it is
     */
    public final boolean isC8() {
        return this instanceof C8;
    }

    /**
     * This value as the {@code c8} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final C8 asC8() {
        if (this instanceof C8) {
            return (C8) this;
        }
        throw new IllegalStateException("not the c8 variant: " + kind());
    }

    /**
     * Whether this is the {@code custom} variant.
     *
     * @return whether it is
     */
    public final boolean isCustom() {
        return this instanceof Custom;
    }

    /**
     * This value as the {@code custom} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Custom asCustom() {
        if (this instanceof Custom) {
            return (Custom) this;
        }
        throw new IllegalStateException("not the custom variant: " + kind());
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
         * Visits the {@code s} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitS(RunnerFlavorDtoSVariant value);

        /**
         * Visits the {@code m} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitM(RunnerFlavorDtoMVariant value);

        /**
         * Visits the {@code l} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitL(RunnerFlavorDtoLVariant value);

        /**
         * Visits the {@code xl} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitXl(RunnerFlavorDtoXlVariant value);

        /**
         * Visits the {@code c2} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitC2(RunnerFlavorDtoC2Variant value);

        /**
         * Visits the {@code c3} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitC3(RunnerFlavorDtoC3Variant value);

        /**
         * Visits the {@code c4} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitC4(RunnerFlavorDtoC4Variant value);

        /**
         * Visits the {@code c8} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitC8(RunnerFlavorDtoC8Variant value);

        /**
         * Visits the {@code custom} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustom(RunnerFlavorDtoCustomVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown RunnerFlavorDto variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code RunnerFlavorDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunnerFlavorDto fromJson(String json) {
        return Utils.parse(json, RunnerFlavorDto.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code s} variant. */
    @JsonTypeName("s")
    public static final class S extends RunnerFlavorDto {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RunnerFlavorDtoSVariant data;

        private S() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public S(RunnerFlavorDtoSVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static S of(RunnerFlavorDtoSVariant data) {
            return new S(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "s";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RunnerFlavorDtoSVariant data() {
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
            S that = (S) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "S{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitS(data);
        }
    }

    /** The {@code m} variant. */
    @JsonTypeName("m")
    public static final class M extends RunnerFlavorDto {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RunnerFlavorDtoMVariant data;

        private M() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public M(RunnerFlavorDtoMVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static M of(RunnerFlavorDtoMVariant data) {
            return new M(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "m";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RunnerFlavorDtoMVariant data() {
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
            M that = (M) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "M{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitM(data);
        }
    }

    /** The {@code l} variant. */
    @JsonTypeName("l")
    public static final class L extends RunnerFlavorDto {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RunnerFlavorDtoLVariant data;

        private L() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public L(RunnerFlavorDtoLVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static L of(RunnerFlavorDtoLVariant data) {
            return new L(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "l";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RunnerFlavorDtoLVariant data() {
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
            L that = (L) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "L{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitL(data);
        }
    }

    /** The {@code xl} variant. */
    @JsonTypeName("xl")
    public static final class Xl extends RunnerFlavorDto {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RunnerFlavorDtoXlVariant data;

        private Xl() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Xl(RunnerFlavorDtoXlVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Xl of(RunnerFlavorDtoXlVariant data) {
            return new Xl(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "xl";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RunnerFlavorDtoXlVariant data() {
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
            Xl that = (Xl) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Xl{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitXl(data);
        }
    }

    /** The {@code c2} variant. */
    @JsonTypeName("c2")
    public static final class C2 extends RunnerFlavorDto {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RunnerFlavorDtoC2Variant data;

        private C2() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public C2(RunnerFlavorDtoC2Variant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static C2 of(RunnerFlavorDtoC2Variant data) {
            return new C2(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "c2";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RunnerFlavorDtoC2Variant data() {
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
            C2 that = (C2) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "C2{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitC2(data);
        }
    }

    /** The {@code c3} variant. */
    @JsonTypeName("c3")
    public static final class C3 extends RunnerFlavorDto {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RunnerFlavorDtoC3Variant data;

        private C3() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public C3(RunnerFlavorDtoC3Variant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static C3 of(RunnerFlavorDtoC3Variant data) {
            return new C3(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "c3";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RunnerFlavorDtoC3Variant data() {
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
            C3 that = (C3) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "C3{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitC3(data);
        }
    }

    /** The {@code c4} variant. */
    @JsonTypeName("c4")
    public static final class C4 extends RunnerFlavorDto {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RunnerFlavorDtoC4Variant data;

        private C4() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public C4(RunnerFlavorDtoC4Variant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static C4 of(RunnerFlavorDtoC4Variant data) {
            return new C4(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "c4";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RunnerFlavorDtoC4Variant data() {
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
            C4 that = (C4) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "C4{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitC4(data);
        }
    }

    /** The {@code c8} variant. */
    @JsonTypeName("c8")
    public static final class C8 extends RunnerFlavorDto {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RunnerFlavorDtoC8Variant data;

        private C8() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public C8(RunnerFlavorDtoC8Variant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static C8 of(RunnerFlavorDtoC8Variant data) {
            return new C8(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "c8";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RunnerFlavorDtoC8Variant data() {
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
            C8 that = (C8) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "C8{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitC8(data);
        }
    }

    /** The {@code custom} variant. */
    @JsonTypeName("custom")
    public static final class Custom extends RunnerFlavorDto {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private RunnerFlavorDtoCustomVariant data;

        private Custom() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Custom(RunnerFlavorDtoCustomVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Custom of(RunnerFlavorDtoCustomVariant data) {
            return new Custom(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "custom";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RunnerFlavorDtoCustomVariant data() {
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
            Custom that = (Custom) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Custom{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCustom(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends RunnerFlavorDto {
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

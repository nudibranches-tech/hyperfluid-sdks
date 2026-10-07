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
 * An optional predicate that gates whether a grant applies, evaluated at decision time against the
 * principal's attributes (ABAC) or the request context derived from the call's payload.
 *
 * <p>The tagged representation lets new context sources be added without reshaping stored grants.
 * Matching is membership-based: a key may carry multiple values (a user holding <code>
 * region::occitanie</code> and <code>region::paris</code>, or a create request tagging several
 * labels), and the condition holds when <code>value</code> is among them.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = Condition.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(
            value = Condition.PrincipalAttributeEquals.class,
            name = "principal_attribute_equals"),
    @JsonSubTypes.Type(
            value = Condition.RequestAttributeEquals.class,
            name = "request_attribute_equals")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class Condition {

    private Condition() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code principal_attribute_equals} variant.
     *
     * @return whether it is
     */
    public final boolean isPrincipalAttributeEquals() {
        return this instanceof PrincipalAttributeEquals;
    }

    /**
     * This value as the {@code principal_attribute_equals} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PrincipalAttributeEquals asPrincipalAttributeEquals() {
        if (this instanceof PrincipalAttributeEquals) {
            return (PrincipalAttributeEquals) this;
        }
        throw new IllegalStateException("not the principal_attribute_equals variant: " + kind());
    }

    /**
     * Whether this is the {@code request_attribute_equals} variant.
     *
     * @return whether it is
     */
    public final boolean isRequestAttributeEquals() {
        return this instanceof RequestAttributeEquals;
    }

    /**
     * This value as the {@code request_attribute_equals} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RequestAttributeEquals asRequestAttributeEquals() {
        if (this instanceof RequestAttributeEquals) {
            return (RequestAttributeEquals) this;
        }
        throw new IllegalStateException("not the request_attribute_equals variant: " + kind());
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
         * Visits the {@code principal_attribute_equals} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPrincipalAttributeEquals(ConditionPrincipalAttributeEqualsVariant value);

        /**
         * Visits the {@code request_attribute_equals} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRequestAttributeEquals(ConditionRequestAttributeEqualsVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown Condition variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code Condition}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Condition fromJson(String json) {
        return Utils.parse(json, Condition.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code principal_attribute_equals} variant. */
    @JsonTypeName("principal_attribute_equals")
    public static final class PrincipalAttributeEquals extends Condition {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ConditionPrincipalAttributeEqualsVariant data;

        private PrincipalAttributeEquals() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PrincipalAttributeEquals(ConditionPrincipalAttributeEqualsVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PrincipalAttributeEquals of(ConditionPrincipalAttributeEqualsVariant data) {
            return new PrincipalAttributeEquals(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "principal_attribute_equals";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ConditionPrincipalAttributeEqualsVariant data() {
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
            PrincipalAttributeEquals that = (PrincipalAttributeEquals) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PrincipalAttributeEquals{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPrincipalAttributeEquals(data);
        }
    }

    /** The {@code request_attribute_equals} variant. */
    @JsonTypeName("request_attribute_equals")
    public static final class RequestAttributeEquals extends Condition {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ConditionRequestAttributeEqualsVariant data;

        private RequestAttributeEquals() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RequestAttributeEquals(ConditionRequestAttributeEqualsVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RequestAttributeEquals of(ConditionRequestAttributeEqualsVariant data) {
            return new RequestAttributeEquals(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "request_attribute_equals";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ConditionRequestAttributeEqualsVariant data() {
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
            RequestAttributeEquals that = (RequestAttributeEquals) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RequestAttributeEquals{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRequestAttributeEquals(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends Condition {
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

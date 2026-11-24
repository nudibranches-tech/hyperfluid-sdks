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
 * One record of <code>findings.json</code>, keyed by its <code>verdict</code>.
 *
 * <p>One of the variants below, told apart by {@code verdict}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "verdict",
        visible = true,
        defaultImpl = RedTeamFinding.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = RedTeamFinding.Confirmed.class, name = "confirmed"),
    @JsonSubTypes.Type(value = RedTeamFinding.NeedsValidation.class, name = "needs_validation"),
    @JsonSubTypes.Type(value = RedTeamFinding.Rejected.class, name = "rejected")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class RedTeamFinding {

    private RedTeamFinding() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code verdict} value
     */
    @JsonProperty("verdict")
    public abstract String verdict();

    /**
     * Whether this is the {@code confirmed} variant.
     *
     * @return whether it is
     */
    public final boolean isConfirmed() {
        return this instanceof Confirmed;
    }

    /**
     * This value as the {@code confirmed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Confirmed asConfirmed() {
        if (this instanceof Confirmed) {
            return (Confirmed) this;
        }
        throw new IllegalStateException("not the confirmed variant: " + verdict());
    }

    /**
     * Whether this is the {@code needs_validation} variant.
     *
     * @return whether it is
     */
    public final boolean isNeedsValidation() {
        return this instanceof NeedsValidation;
    }

    /**
     * This value as the {@code needs_validation} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final NeedsValidation asNeedsValidation() {
        if (this instanceof NeedsValidation) {
            return (NeedsValidation) this;
        }
        throw new IllegalStateException("not the needs_validation variant: " + verdict());
    }

    /**
     * Whether this is the {@code rejected} variant.
     *
     * @return whether it is
     */
    public final boolean isRejected() {
        return this instanceof Rejected;
    }

    /**
     * This value as the {@code rejected} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Rejected asRejected() {
        if (this instanceof Rejected) {
            return (Rejected) this;
        }
        throw new IllegalStateException("not the rejected variant: " + verdict());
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
        throw new IllegalStateException("not a known variant: " + verdict());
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
         * Visits the {@code confirmed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitConfirmed(RedTeamFindingConfirmedVariant value);

        /**
         * Visits the {@code needs_validation} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNeedsValidation(RedTeamFindingNeedsValidationVariant value);

        /**
         * Visits the {@code rejected} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRejected(RedTeamFindingRejectedVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown RedTeamFinding variant: " + value.verdict());
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamFinding}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamFinding fromJson(String json) {
        return Utils.parse(json, RedTeamFinding.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code confirmed} variant. */
    @JsonTypeName("confirmed")
    public static final class Confirmed extends RedTeamFinding {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "verdict", allowSetters = true)
        private RedTeamFindingConfirmedVariant data;

        private Confirmed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Confirmed(RedTeamFindingConfirmedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Confirmed of(RedTeamFindingConfirmedVariant data) {
            return new Confirmed(data);
        }

        @Override
        @JsonProperty("verdict")
        public String verdict() {
            return "confirmed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RedTeamFindingConfirmedVariant data() {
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
            Confirmed that = (Confirmed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Confirmed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitConfirmed(data);
        }
    }

    /** The {@code needs_validation} variant. */
    @JsonTypeName("needs_validation")
    public static final class NeedsValidation extends RedTeamFinding {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "verdict", allowSetters = true)
        private RedTeamFindingNeedsValidationVariant data;

        private NeedsValidation() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public NeedsValidation(RedTeamFindingNeedsValidationVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static NeedsValidation of(RedTeamFindingNeedsValidationVariant data) {
            return new NeedsValidation(data);
        }

        @Override
        @JsonProperty("verdict")
        public String verdict() {
            return "needs_validation";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RedTeamFindingNeedsValidationVariant data() {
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
            NeedsValidation that = (NeedsValidation) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "NeedsValidation{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitNeedsValidation(data);
        }
    }

    /** The {@code rejected} variant. */
    @JsonTypeName("rejected")
    public static final class Rejected extends RedTeamFinding {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "verdict", allowSetters = true)
        private RedTeamFindingRejectedVariant data;

        private Rejected() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Rejected(RedTeamFindingRejectedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Rejected of(RedTeamFindingRejectedVariant data) {
            return new Rejected(data);
        }

        @Override
        @JsonProperty("verdict")
        public String verdict() {
            return "rejected";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RedTeamFindingRejectedVariant data() {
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
            Rejected that = (Rejected) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Rejected{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRejected(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends RedTeamFinding {
        @JsonProperty("verdict")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("verdict")
        public String verdict() {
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

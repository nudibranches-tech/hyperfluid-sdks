// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What an approval covers (ADR-0060 D7): the Spec layers bind to the hash of the items a Change
 * touches in a node, <code>code</code> to the commit, <code>plan</code> to the Plan's hash.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Layer implements ToQueryParam {
    /** The value {@code "functional"}. */
    public static final Layer FUNCTIONAL = new Layer("functional", Value.FUNCTIONAL);

    /** The value {@code "technical"}. */
    public static final Layer TECHNICAL = new Layer("technical", Value.TECHNICAL);

    /** The value {@code "infra"}. */
    public static final Layer INFRA = new Layer("infra", Value.INFRA);

    /** The value {@code "code"}. */
    public static final Layer CODE = new Layer("code", Value.CODE);

    /** The value {@code "plan"}. */
    public static final Layer PLAN = new Layer("plan", Value.PLAN);

    private static final Map<String, Layer> constants =
            Map.ofEntries(
                    Map.entry("functional", FUNCTIONAL),
                    Map.entry("technical", TECHNICAL),
                    Map.entry("infra", INFRA),
                    Map.entry("code", CODE),
                    Map.entry("plan", PLAN));

    private final String value;
    private final Value variant;

    private Layer(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Layer holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Layer of(String value) {
        Layer constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Layer(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException("unknown Layer: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Layer && Objects.equals(value, ((Layer) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code FUNCTIONAL} constant. */
        FUNCTIONAL,
        /** The {@code TECHNICAL} constant. */
        TECHNICAL,
        /** The {@code INFRA} constant. */
        INFRA,
        /** The {@code CODE} constant. */
        CODE,
        /** The {@code PLAN} constant. */
        PLAN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FUNCTIONAL} constant. */
        FUNCTIONAL,
        /** The {@code TECHNICAL} constant. */
        TECHNICAL,
        /** The {@code INFRA} constant. */
        INFRA,
        /** The {@code CODE} constant. */
        CODE,
        /** The {@code PLAN} constant. */
        PLAN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

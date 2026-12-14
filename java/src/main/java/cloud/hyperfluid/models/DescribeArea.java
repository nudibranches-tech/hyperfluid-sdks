// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a proposal describes, as the Change's Spec tab filters it (<code>?describe=&lt;area&gt;
 * </code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DescribeArea implements ToQueryParam {
    /** The value {@code "parts"}. */
    public static final DescribeArea PARTS = new DescribeArea("parts", Value.PARTS);

    /** The value {@code "data"}. */
    public static final DescribeArea DATA = new DescribeArea("data", Value.DATA);

    /** The value {@code "interfaces"}. */
    public static final DescribeArea INTERFACES = new DescribeArea("interfaces", Value.INTERFACES);

    /** The value {@code "decisions"}. */
    public static final DescribeArea DECISIONS = new DescribeArea("decisions", Value.DECISIONS);

    /** The value {@code "screens"}. */
    public static final DescribeArea SCREENS = new DescribeArea("screens", Value.SCREENS);

    /** The value {@code "roles"}. */
    public static final DescribeArea ROLES = new DescribeArea("roles", Value.ROLES);

    /** The value {@code "terms"}. */
    public static final DescribeArea TERMS = new DescribeArea("terms", Value.TERMS);

    /** The value {@code "rules"}. */
    public static final DescribeArea RULES = new DescribeArea("rules", Value.RULES);

    private static final Map<String, DescribeArea> constants =
            Map.ofEntries(
                    Map.entry("parts", PARTS),
                    Map.entry("data", DATA),
                    Map.entry("interfaces", INTERFACES),
                    Map.entry("decisions", DECISIONS),
                    Map.entry("screens", SCREENS),
                    Map.entry("roles", ROLES),
                    Map.entry("terms", TERMS),
                    Map.entry("rules", RULES));

    private final String value;
    private final Value variant;

    private DescribeArea(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DescribeArea holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DescribeArea of(String value) {
        DescribeArea constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DescribeArea(value, Value._UNKNOWN);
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
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown DescribeArea: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DescribeArea && Objects.equals(value, ((DescribeArea) o).value);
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
        /** The {@code PARTS} constant. */
        PARTS,
        /** The {@code DATA} constant. */
        DATA,
        /** The {@code INTERFACES} constant. */
        INTERFACES,
        /** The {@code DECISIONS} constant. */
        DECISIONS,
        /** The {@code SCREENS} constant. */
        SCREENS,
        /** The {@code ROLES} constant. */
        ROLES,
        /** The {@code TERMS} constant. */
        TERMS,
        /** The {@code RULES} constant. */
        RULES
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PARTS} constant. */
        PARTS,
        /** The {@code DATA} constant. */
        DATA,
        /** The {@code INTERFACES} constant. */
        INTERFACES,
        /** The {@code DECISIONS} constant. */
        DECISIONS,
        /** The {@code SCREENS} constant. */
        SCREENS,
        /** The {@code ROLES} constant. */
        ROLES,
        /** The {@code TERMS} constant. */
        TERMS,
        /** The {@code RULES} constant. */
        RULES,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

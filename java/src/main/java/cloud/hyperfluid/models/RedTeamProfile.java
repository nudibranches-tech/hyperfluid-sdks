// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The run profile a requester chooses (<code>quick</code>, <code>standard</code>, <code>deep</code>
 * ). Also <code>RedTeamRun.spec.profile</code> ([<code>super::crd</code>]), hence <code>JsonSchema
 * </code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RedTeamProfile implements ToQueryParam {
    /** The value {@code "quick"}. */
    public static final RedTeamProfile QUICK = new RedTeamProfile("quick", Value.QUICK);

    /** The value {@code "standard"}. */
    public static final RedTeamProfile STANDARD = new RedTeamProfile("standard", Value.STANDARD);

    /** The value {@code "deep"}. */
    public static final RedTeamProfile DEEP = new RedTeamProfile("deep", Value.DEEP);

    private static final Map<String, RedTeamProfile> constants =
            Map.ofEntries(
                    Map.entry("quick", QUICK),
                    Map.entry("standard", STANDARD),
                    Map.entry("deep", DEEP));

    private final String value;
    private final Value variant;

    private RedTeamProfile(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamProfile holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamProfile of(String value) {
        RedTeamProfile constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamProfile(value, Value._UNKNOWN);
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
                    "unknown RedTeamProfile: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamProfile && Objects.equals(value, ((RedTeamProfile) o).value);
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
        /** The {@code QUICK} constant. */
        QUICK,
        /** The {@code STANDARD} constant. */
        STANDARD,
        /** The {@code DEEP} constant. */
        DEEP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code QUICK} constant. */
        QUICK,
        /** The {@code STANDARD} constant. */
        STANDARD,
        /** The {@code DEEP} constant. */
        DEEP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

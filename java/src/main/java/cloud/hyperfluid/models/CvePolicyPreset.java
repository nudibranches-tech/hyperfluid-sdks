// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Published as <code>CvePolicyPreset</code>: the dev-workstation agent permissions already own the
 * <code>PolicyPreset</code> schema name in the external document.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CvePolicyPreset implements ToQueryParam {
    /** The value {@code "observer"}. */
    public static final CvePolicyPreset OBSERVER = new CvePolicyPreset("observer", Value.OBSERVER);

    /** The value {@code "standard"}. */
    public static final CvePolicyPreset STANDARD = new CvePolicyPreset("standard", Value.STANDARD);

    /** The value {@code "strict"}. */
    public static final CvePolicyPreset STRICT = new CvePolicyPreset("strict", Value.STRICT);

    /** The value {@code "sovereign"}. */
    public static final CvePolicyPreset SOVEREIGN =
            new CvePolicyPreset("sovereign", Value.SOVEREIGN);

    private static final Map<String, CvePolicyPreset> constants =
            Map.ofEntries(
                    Map.entry("observer", OBSERVER),
                    Map.entry("standard", STANDARD),
                    Map.entry("strict", STRICT),
                    Map.entry("sovereign", SOVEREIGN));

    private final String value;
    private final Value variant;

    private CvePolicyPreset(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CvePolicyPreset holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CvePolicyPreset of(String value) {
        CvePolicyPreset constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CvePolicyPreset(value, Value._UNKNOWN);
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
                    "unknown CvePolicyPreset: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CvePolicyPreset && Objects.equals(value, ((CvePolicyPreset) o).value);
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
        /** The {@code OBSERVER} constant. */
        OBSERVER,
        /** The {@code STANDARD} constant. */
        STANDARD,
        /** The {@code STRICT} constant. */
        STRICT,
        /** The {@code SOVEREIGN} constant. */
        SOVEREIGN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OBSERVER} constant. */
        OBSERVER,
        /** The {@code STANDARD} constant. */
        STANDARD,
        /** The {@code STRICT} constant. */
        STRICT,
        /** The {@code SOVEREIGN} constant. */
        SOVEREIGN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

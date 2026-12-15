// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a Change does (ADR-0060 D13.1): it sorts the release notes and the board; the gates are the
 * same for every kind.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ChangeKind implements ToQueryParam {
    /** The value {@code "feature"}. */
    public static final ChangeKind FEATURE = new ChangeKind("feature", Value.FEATURE);

    /** The value {@code "fix"}. */
    public static final ChangeKind FIX = new ChangeKind("fix", Value.FIX);

    /** The value {@code "chore"}. */
    public static final ChangeKind CHORE = new ChangeKind("chore", Value.CHORE);

    /** The value {@code "revert"}. */
    public static final ChangeKind REVERT = new ChangeKind("revert", Value.REVERT);

    /** The value {@code "convention"}. */
    public static final ChangeKind CONVENTION = new ChangeKind("convention", Value.CONVENTION);

    /** The value {@code "describe"}. */
    public static final ChangeKind DESCRIBE = new ChangeKind("describe", Value.DESCRIBE);

    private static final Map<String, ChangeKind> constants =
            Map.ofEntries(
                    Map.entry("feature", FEATURE),
                    Map.entry("fix", FIX),
                    Map.entry("chore", CHORE),
                    Map.entry("revert", REVERT),
                    Map.entry("convention", CONVENTION),
                    Map.entry("describe", DESCRIBE));

    private final String value;
    private final Value variant;

    private ChangeKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ChangeKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ChangeKind of(String value) {
        ChangeKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ChangeKind(value, Value._UNKNOWN);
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
                    "unknown ChangeKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ChangeKind && Objects.equals(value, ((ChangeKind) o).value);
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
        /** The {@code FEATURE} constant. */
        FEATURE,
        /** The {@code FIX} constant. */
        FIX,
        /** The {@code CHORE} constant. */
        CHORE,
        /** The {@code REVERT} constant. */
        REVERT,
        /** The {@code CONVENTION} constant. */
        CONVENTION,
        /** The {@code DESCRIBE} constant. */
        DESCRIBE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FEATURE} constant. */
        FEATURE,
        /** The {@code FIX} constant. */
        FIX,
        /** The {@code CHORE} constant. */
        CHORE,
        /** The {@code REVERT} constant. */
        REVERT,
        /** The {@code CONVENTION} constant. */
        CONVENTION,
        /** The {@code DESCRIBE} constant. */
        DESCRIBE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

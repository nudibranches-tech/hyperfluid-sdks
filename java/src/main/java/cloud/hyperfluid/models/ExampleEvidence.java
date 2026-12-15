// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * An Example's state over all its evidence (tests and Staging checks) at a Spec version: Passing
 * when the latest evidence passed and none failed, Failing when any failed, Not tested when nothing
 * ran it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ExampleEvidence implements ToQueryParam {
    /** The value {@code "passing"}. */
    public static final ExampleEvidence PASSING = new ExampleEvidence("passing", Value.PASSING);

    /** The value {@code "failing"}. */
    public static final ExampleEvidence FAILING = new ExampleEvidence("failing", Value.FAILING);

    /** The value {@code "not_tested"}. */
    public static final ExampleEvidence NOT_TESTED =
            new ExampleEvidence("not_tested", Value.NOT_TESTED);

    private static final Map<String, ExampleEvidence> constants =
            Map.ofEntries(
                    Map.entry("passing", PASSING),
                    Map.entry("failing", FAILING),
                    Map.entry("not_tested", NOT_TESTED));

    private final String value;
    private final Value variant;

    private ExampleEvidence(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ExampleEvidence holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ExampleEvidence of(String value) {
        ExampleEvidence constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ExampleEvidence(value, Value._UNKNOWN);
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
                    "unknown ExampleEvidence: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ExampleEvidence && Objects.equals(value, ((ExampleEvidence) o).value);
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
        /** The {@code PASSING} constant. */
        PASSING,
        /** The {@code FAILING} constant. */
        FAILING,
        /** The {@code NOT_TESTED} constant. */
        NOT_TESTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PASSING} constant. */
        PASSING,
        /** The {@code FAILING} constant. */
        FAILING,
        /** The {@code NOT_TESTED} constant. */
        NOT_TESTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

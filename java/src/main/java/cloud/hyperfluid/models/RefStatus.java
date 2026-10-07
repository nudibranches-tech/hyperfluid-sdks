// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class RefStatus implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final RefStatus PENDING = new RefStatus("pending", Value.PENDING);

    /** The value {@code "done"}. */
    public static final RefStatus DONE = new RefStatus("done", Value.DONE);

    /** The value {@code "failed"}. */
    public static final RefStatus FAILED = new RefStatus("failed", Value.FAILED);

    /** The value {@code "skipped"}. */
    public static final RefStatus SKIPPED = new RefStatus("skipped", Value.SKIPPED);

    private static final Map<String, RefStatus> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("done", DONE),
                    Map.entry("failed", FAILED),
                    Map.entry("skipped", SKIPPED));

    private final String value;
    private final Value variant;

    private RefStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RefStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RefStatus of(String value) {
        RefStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RefStatus(value, Value._UNKNOWN);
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
                    "unknown RefStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RefStatus && Objects.equals(value, ((RefStatus) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code SKIPPED} constant. */
        SKIPPED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code SKIPPED} constant. */
        SKIPPED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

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
public final class ArchiveOperationStatus implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final ArchiveOperationStatus PENDING =
            new ArchiveOperationStatus("pending", Value.PENDING);

    /** The value {@code "processing"}. */
    public static final ArchiveOperationStatus PROCESSING =
            new ArchiveOperationStatus("processing", Value.PROCESSING);

    /** The value {@code "completed"}. */
    public static final ArchiveOperationStatus COMPLETED =
            new ArchiveOperationStatus("completed", Value.COMPLETED);

    /** The value {@code "failed"}. */
    public static final ArchiveOperationStatus FAILED =
            new ArchiveOperationStatus("failed", Value.FAILED);

    /** The value {@code "expired"}. */
    public static final ArchiveOperationStatus EXPIRED =
            new ArchiveOperationStatus("expired", Value.EXPIRED);

    private static final Map<String, ArchiveOperationStatus> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("processing", PROCESSING),
                    Map.entry("completed", COMPLETED),
                    Map.entry("failed", FAILED),
                    Map.entry("expired", EXPIRED));

    private final String value;
    private final Value variant;

    private ArchiveOperationStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ArchiveOperationStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ArchiveOperationStatus of(String value) {
        ArchiveOperationStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ArchiveOperationStatus(value, Value._UNKNOWN);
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
                    "unknown ArchiveOperationStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArchiveOperationStatus
                && Objects.equals(value, ((ArchiveOperationStatus) o).value);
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
        /** The {@code PROCESSING} constant. */
        PROCESSING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code EXPIRED} constant. */
        EXPIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code PROCESSING} constant. */
        PROCESSING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

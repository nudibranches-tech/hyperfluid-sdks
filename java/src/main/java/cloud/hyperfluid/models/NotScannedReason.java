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
public final class NotScannedReason implements ToQueryParam {
    /** The value {@code "image_not_pulled"}. */
    public static final NotScannedReason IMAGE_NOT_PULLED =
            new NotScannedReason("image_not_pulled", Value.IMAGE_NOT_PULLED);

    /** The value {@code "never_scanned"}. */
    public static final NotScannedReason NEVER_SCANNED =
            new NotScannedReason("never_scanned", Value.NEVER_SCANNED);

    /** The value {@code "scan_pending"}. */
    public static final NotScannedReason SCAN_PENDING =
            new NotScannedReason("scan_pending", Value.SCAN_PENDING);

    /** The value {@code "scan_failed"}. */
    public static final NotScannedReason SCAN_FAILED =
            new NotScannedReason("scan_failed", Value.SCAN_FAILED);

    private static final Map<String, NotScannedReason> constants =
            Map.ofEntries(
                    Map.entry("image_not_pulled", IMAGE_NOT_PULLED),
                    Map.entry("never_scanned", NEVER_SCANNED),
                    Map.entry("scan_pending", SCAN_PENDING),
                    Map.entry("scan_failed", SCAN_FAILED));

    private final String value;
    private final Value variant;

    private NotScannedReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown NotScannedReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static NotScannedReason of(String value) {
        NotScannedReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new NotScannedReason(value, Value._UNKNOWN);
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
                    "unknown NotScannedReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof NotScannedReason && Objects.equals(value, ((NotScannedReason) o).value);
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
        /** The {@code IMAGE_NOT_PULLED} constant. */
        IMAGE_NOT_PULLED,
        /** The {@code NEVER_SCANNED} constant. */
        NEVER_SCANNED,
        /** The {@code SCAN_PENDING} constant. */
        SCAN_PENDING,
        /** The {@code SCAN_FAILED} constant. */
        SCAN_FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code IMAGE_NOT_PULLED} constant. */
        IMAGE_NOT_PULLED,
        /** The {@code NEVER_SCANNED} constant. */
        NEVER_SCANNED,
        /** The {@code SCAN_PENDING} constant. */
        SCAN_PENDING,
        /** The {@code SCAN_FAILED} constant. */
        SCAN_FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The lifecycle of a scanned digest as the UI should read it — derived, not stored (see [<code>
 * crate::hf_console::domain::workload_security::risk::scan_state</code>]).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ScanState implements ToQueryParam {
    /** The value {@code "never_scanned"}. */
    public static final ScanState NEVER_SCANNED =
            new ScanState("never_scanned", Value.NEVER_SCANNED);

    /** The value {@code "queued"}. */
    public static final ScanState QUEUED = new ScanState("queued", Value.QUEUED);

    /** The value {@code "scanning"}. */
    public static final ScanState SCANNING = new ScanState("scanning", Value.SCANNING);

    /** The value {@code "fresh"}. */
    public static final ScanState FRESH = new ScanState("fresh", Value.FRESH);

    /** The value {@code "stale"}. */
    public static final ScanState STALE = new ScanState("stale", Value.STALE);

    /** The value {@code "failed"}. */
    public static final ScanState FAILED = new ScanState("failed", Value.FAILED);

    private static final Map<String, ScanState> constants =
            Map.ofEntries(
                    Map.entry("never_scanned", NEVER_SCANNED),
                    Map.entry("queued", QUEUED),
                    Map.entry("scanning", SCANNING),
                    Map.entry("fresh", FRESH),
                    Map.entry("stale", STALE),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private ScanState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ScanState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ScanState of(String value) {
        ScanState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ScanState(value, Value._UNKNOWN);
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
                    "unknown ScanState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ScanState && Objects.equals(value, ((ScanState) o).value);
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
        /** The {@code NEVER_SCANNED} constant. */
        NEVER_SCANNED,
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code SCANNING} constant. */
        SCANNING,
        /** The {@code FRESH} constant. */
        FRESH,
        /** The {@code STALE} constant. */
        STALE,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NEVER_SCANNED} constant. */
        NEVER_SCANNED,
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code SCANNING} constant. */
        SCANNING,
        /** The {@code FRESH} constant. */
        FRESH,
        /** The {@code STALE} constant. */
        STALE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What one part of a logs answer holds (ADR-0064 §4.1).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PartStatus implements ToQueryParam {
    /** The value {@code "ok"}. */
    public static final PartStatus OK = new PartStatus("ok", Value.OK);

    /** The value {@code "skipped"}. */
    public static final PartStatus SKIPPED = new PartStatus("skipped", Value.SKIPPED);

    /** The value {@code "failed"}. */
    public static final PartStatus FAILED = new PartStatus("failed", Value.FAILED);

    /** The value {@code "timeout"}. */
    public static final PartStatus TIMEOUT = new PartStatus("timeout", Value.TIMEOUT);

    /** The value {@code "busy"}. */
    public static final PartStatus BUSY = new PartStatus("busy", Value.BUSY);

    private static final Map<String, PartStatus> constants =
            Map.ofEntries(
                    Map.entry("ok", OK),
                    Map.entry("skipped", SKIPPED),
                    Map.entry("failed", FAILED),
                    Map.entry("timeout", TIMEOUT),
                    Map.entry("busy", BUSY));

    private final String value;
    private final Value variant;

    private PartStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PartStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PartStatus of(String value) {
        PartStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PartStatus(value, Value._UNKNOWN);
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
                    "unknown PartStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PartStatus && Objects.equals(value, ((PartStatus) o).value);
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
        /** The {@code OK} constant. */
        OK,
        /** The {@code SKIPPED} constant. */
        SKIPPED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT,
        /** The {@code BUSY} constant. */
        BUSY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OK} constant. */
        OK,
        /** The {@code SKIPPED} constant. */
        SKIPPED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT,
        /** The {@code BUSY} constant. */
        BUSY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

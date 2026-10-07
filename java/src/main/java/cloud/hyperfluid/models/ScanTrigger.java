// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What requested a scan (DB <code>registry_scan_trigger</code> ENUM). Mirrors the <code>ScanTrigger
 * </code> carried on the <code>RegistryScan</code> CRD (<code>hf_lib_domain_core</code>); kept as a
 * separate console-DB enum so the domain crate takes no console dep.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ScanTrigger implements ToQueryParam {
    /** The value {@code "push"}. */
    public static final ScanTrigger PUSH = new ScanTrigger("push", Value.PUSH);

    /** The value {@code "scheduled"}. */
    public static final ScanTrigger SCHEDULED = new ScanTrigger("scheduled", Value.SCHEDULED);

    /** The value {@code "manual"}. */
    public static final ScanTrigger MANUAL = new ScanTrigger("manual", Value.MANUAL);

    private static final Map<String, ScanTrigger> constants =
            Map.ofEntries(
                    Map.entry("push", PUSH),
                    Map.entry("scheduled", SCHEDULED),
                    Map.entry("manual", MANUAL));

    private final String value;
    private final Value variant;

    private ScanTrigger(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ScanTrigger holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ScanTrigger of(String value) {
        ScanTrigger constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ScanTrigger(value, Value._UNKNOWN);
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
                    "unknown ScanTrigger: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ScanTrigger && Objects.equals(value, ((ScanTrigger) o).value);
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
        /** The {@code PUSH} constant. */
        PUSH,
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code MANUAL} constant. */
        MANUAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PUSH} constant. */
        PUSH,
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

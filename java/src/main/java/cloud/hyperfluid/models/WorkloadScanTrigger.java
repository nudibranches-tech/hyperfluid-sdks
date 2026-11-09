// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Wire form is snake_case (<code>first_sight</code>), matching every other API enum in this module
 * (<code>Attribution</code>, <code>ScanState</code>, <code>FlowDirection</code>, <code>FlowVerdict
 * </code>, <code>RescanScope</code>) — camelCase stays confined to the CRD's OWN <code>
 * WorkloadScanTrigger</code> (<code>hf_lib_domain_core::workload_security::scan_crd</code>), a
 * genuinely different type this crate never derives <code>Serialize</code> for on the API surface
 * (see <code>crd_trigger()</code> in <code>workload_scan_sweeper_job.rs</code>, the one place the
 * two meet).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class WorkloadScanTrigger implements ToQueryParam {
    /** The value {@code "first_sight"}. */
    public static final WorkloadScanTrigger FIRST_SIGHT =
            new WorkloadScanTrigger("first_sight", Value.FIRST_SIGHT);

    /** The value {@code "scheduled"}. */
    public static final WorkloadScanTrigger SCHEDULED =
            new WorkloadScanTrigger("scheduled", Value.SCHEDULED);

    /** The value {@code "manual"}. */
    public static final WorkloadScanTrigger MANUAL =
            new WorkloadScanTrigger("manual", Value.MANUAL);

    /** The value {@code "db_update"}. */
    public static final WorkloadScanTrigger DB_UPDATE =
            new WorkloadScanTrigger("db_update", Value.DB_UPDATE);

    private static final Map<String, WorkloadScanTrigger> constants =
            Map.ofEntries(
                    Map.entry("first_sight", FIRST_SIGHT),
                    Map.entry("scheduled", SCHEDULED),
                    Map.entry("manual", MANUAL),
                    Map.entry("db_update", DB_UPDATE));

    private final String value;
    private final Value variant;

    private WorkloadScanTrigger(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown WorkloadScanTrigger holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WorkloadScanTrigger of(String value) {
        WorkloadScanTrigger constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new WorkloadScanTrigger(value, Value._UNKNOWN);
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
                    "unknown WorkloadScanTrigger: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof WorkloadScanTrigger
                && Objects.equals(value, ((WorkloadScanTrigger) o).value);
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
        /** The {@code FIRST_SIGHT} constant. */
        FIRST_SIGHT,
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code DB_UPDATE} constant. */
        DB_UPDATE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FIRST_SIGHT} constant. */
        FIRST_SIGHT,
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code DB_UPDATE} constant. */
        DB_UPDATE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

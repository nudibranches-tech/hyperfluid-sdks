// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of an instance's backup list. A closed vocabulary: the repository maps each
 * variant to a fixed <code>ORDER BY</code> fragment, so caller input never reaches the SQL. No
 * <code>sort</code> keeps the default, newest backup first (<code>created_at</code> descending).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ManagedPostgresqlBackupSort implements ToQueryParam {
    /** The value {@code "name"}. */
    public static final ManagedPostgresqlBackupSort NAME =
            new ManagedPostgresqlBackupSort("name", Value.NAME);

    /** The value {@code "phase"}. */
    public static final ManagedPostgresqlBackupSort PHASE =
            new ManagedPostgresqlBackupSort("phase", Value.PHASE);

    /** The value {@code "started_at"}. */
    public static final ManagedPostgresqlBackupSort STARTED_AT =
            new ManagedPostgresqlBackupSort("started_at", Value.STARTED_AT);

    /** The value {@code "duration"}. */
    public static final ManagedPostgresqlBackupSort DURATION =
            new ManagedPostgresqlBackupSort("duration", Value.DURATION);

    /** The value {@code "size_bytes"}. */
    public static final ManagedPostgresqlBackupSort SIZE_BYTES =
            new ManagedPostgresqlBackupSort("size_bytes", Value.SIZE_BYTES);

    private static final Map<String, ManagedPostgresqlBackupSort> constants =
            Map.ofEntries(
                    Map.entry("name", NAME),
                    Map.entry("phase", PHASE),
                    Map.entry("started_at", STARTED_AT),
                    Map.entry("duration", DURATION),
                    Map.entry("size_bytes", SIZE_BYTES));

    private final String value;
    private final Value variant;

    private ManagedPostgresqlBackupSort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ManagedPostgresqlBackupSort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ManagedPostgresqlBackupSort of(String value) {
        ManagedPostgresqlBackupSort constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ManagedPostgresqlBackupSort(value, Value._UNKNOWN);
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
                    "unknown ManagedPostgresqlBackupSort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ManagedPostgresqlBackupSort
                && Objects.equals(value, ((ManagedPostgresqlBackupSort) o).value);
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
        /** The {@code NAME} constant. */
        NAME,
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code STARTED_AT} constant. */
        STARTED_AT,
        /** The {@code DURATION} constant. */
        DURATION,
        /** The {@code SIZE_BYTES} constant. */
        SIZE_BYTES
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NAME} constant. */
        NAME,
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code STARTED_AT} constant. */
        STARTED_AT,
        /** The {@code DURATION} constant. */
        DURATION,
        /** The {@code SIZE_BYTES} constant. */
        SIZE_BYTES,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

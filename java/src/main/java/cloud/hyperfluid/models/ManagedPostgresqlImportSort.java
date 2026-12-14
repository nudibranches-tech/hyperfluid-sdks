// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of an instance's import history. A closed vocabulary: the repository maps each
 * variant to a fixed <code>ORDER BY</code> fragment, so caller input never reaches the SQL. No
 * <code>sort</code> keeps the default, newest import first (<code>created_at</code> descending).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ManagedPostgresqlImportSort implements ToQueryParam {
    /** The value {@code "file_name"}. */
    public static final ManagedPostgresqlImportSort FILE_NAME =
            new ManagedPostgresqlImportSort("file_name", Value.FILE_NAME);

    /** The value {@code "format"}. */
    public static final ManagedPostgresqlImportSort FORMAT =
            new ManagedPostgresqlImportSort("format", Value.FORMAT);

    /** The value {@code "db_username"}. */
    public static final ManagedPostgresqlImportSort DB_USERNAME =
            new ManagedPostgresqlImportSort("db_username", Value.DB_USERNAME);

    /** The value {@code "phase"}. */
    public static final ManagedPostgresqlImportSort PHASE =
            new ManagedPostgresqlImportSort("phase", Value.PHASE);

    /** The value {@code "started_at"}. */
    public static final ManagedPostgresqlImportSort STARTED_AT =
            new ManagedPostgresqlImportSort("started_at", Value.STARTED_AT);

    /** The value {@code "duration"}. */
    public static final ManagedPostgresqlImportSort DURATION =
            new ManagedPostgresqlImportSort("duration", Value.DURATION);

    private static final Map<String, ManagedPostgresqlImportSort> constants =
            Map.ofEntries(
                    Map.entry("file_name", FILE_NAME),
                    Map.entry("format", FORMAT),
                    Map.entry("db_username", DB_USERNAME),
                    Map.entry("phase", PHASE),
                    Map.entry("started_at", STARTED_AT),
                    Map.entry("duration", DURATION));

    private final String value;
    private final Value variant;

    private ManagedPostgresqlImportSort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ManagedPostgresqlImportSort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ManagedPostgresqlImportSort of(String value) {
        ManagedPostgresqlImportSort constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ManagedPostgresqlImportSort(value, Value._UNKNOWN);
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
                    "unknown ManagedPostgresqlImportSort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ManagedPostgresqlImportSort
                && Objects.equals(value, ((ManagedPostgresqlImportSort) o).value);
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
        /** The {@code FILE_NAME} constant. */
        FILE_NAME,
        /** The {@code FORMAT} constant. */
        FORMAT,
        /** The {@code DB_USERNAME} constant. */
        DB_USERNAME,
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code STARTED_AT} constant. */
        STARTED_AT,
        /** The {@code DURATION} constant. */
        DURATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FILE_NAME} constant. */
        FILE_NAME,
        /** The {@code FORMAT} constant. */
        FORMAT,
        /** The {@code DB_USERNAME} constant. */
        DB_USERNAME,
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code STARTED_AT} constant. */
        STARTED_AT,
        /** The {@code DURATION} constant. */
        DURATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

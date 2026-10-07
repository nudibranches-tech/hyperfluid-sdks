// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Lifecycle phase of an import. <code>Downloading</code> / <code>Restoring</code> are read off the
 * Job pod's init (<code>fetch</code>) vs main (<code>restore</code>) container state.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ManagedPostgresqlImportPhase implements ToQueryParam {
    /** The value {@code "Pending"}. */
    public static final ManagedPostgresqlImportPhase PENDING =
            new ManagedPostgresqlImportPhase("Pending", Value.PENDING);

    /** The value {@code "Downloading"}. */
    public static final ManagedPostgresqlImportPhase DOWNLOADING =
            new ManagedPostgresqlImportPhase("Downloading", Value.DOWNLOADING);

    /** The value {@code "Restoring"}. */
    public static final ManagedPostgresqlImportPhase RESTORING =
            new ManagedPostgresqlImportPhase("Restoring", Value.RESTORING);

    /** The value {@code "Completed"}. */
    public static final ManagedPostgresqlImportPhase COMPLETED =
            new ManagedPostgresqlImportPhase("Completed", Value.COMPLETED);

    /** The value {@code "Failed"}. */
    public static final ManagedPostgresqlImportPhase FAILED =
            new ManagedPostgresqlImportPhase("Failed", Value.FAILED);

    /** The value {@code "Deleting"}. */
    public static final ManagedPostgresqlImportPhase DELETING =
            new ManagedPostgresqlImportPhase("Deleting", Value.DELETING);

    private static final Map<String, ManagedPostgresqlImportPhase> constants =
            Map.ofEntries(
                    Map.entry("Pending", PENDING),
                    Map.entry("Downloading", DOWNLOADING),
                    Map.entry("Restoring", RESTORING),
                    Map.entry("Completed", COMPLETED),
                    Map.entry("Failed", FAILED),
                    Map.entry("Deleting", DELETING));

    private final String value;
    private final Value variant;

    private ManagedPostgresqlImportPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ManagedPostgresqlImportPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ManagedPostgresqlImportPhase of(String value) {
        ManagedPostgresqlImportPhase constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new ManagedPostgresqlImportPhase(value, Value._UNKNOWN);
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
                    "unknown ManagedPostgresqlImportPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ManagedPostgresqlImportPhase
                && Objects.equals(value, ((ManagedPostgresqlImportPhase) o).value);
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
        /** The {@code DOWNLOADING} constant. */
        DOWNLOADING,
        /** The {@code RESTORING} constant. */
        RESTORING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code DELETING} constant. */
        DELETING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code DOWNLOADING} constant. */
        DOWNLOADING,
        /** The {@code RESTORING} constant. */
        RESTORING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code DELETING} constant. */
        DELETING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

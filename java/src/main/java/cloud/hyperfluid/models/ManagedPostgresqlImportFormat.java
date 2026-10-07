// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Dump format. Declared by the caller rather than sniffed server-side; the Job's pre-flight still
 * checks the magic bytes and fails fast on a mismatch.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ManagedPostgresqlImportFormat implements ToQueryParam {
    /** The value {@code "plain"}. */
    public static final ManagedPostgresqlImportFormat PLAIN =
            new ManagedPostgresqlImportFormat("plain", Value.PLAIN);

    /** The value {@code "custom"}. */
    public static final ManagedPostgresqlImportFormat CUSTOM =
            new ManagedPostgresqlImportFormat("custom", Value.CUSTOM);

    /** The value {@code "tar"}. */
    public static final ManagedPostgresqlImportFormat TAR =
            new ManagedPostgresqlImportFormat("tar", Value.TAR);

    private static final Map<String, ManagedPostgresqlImportFormat> constants =
            Map.ofEntries(
                    Map.entry("plain", PLAIN), Map.entry("custom", CUSTOM), Map.entry("tar", TAR));

    private final String value;
    private final Value variant;

    private ManagedPostgresqlImportFormat(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ManagedPostgresqlImportFormat holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ManagedPostgresqlImportFormat of(String value) {
        ManagedPostgresqlImportFormat constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new ManagedPostgresqlImportFormat(value, Value._UNKNOWN);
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
                    "unknown ManagedPostgresqlImportFormat: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ManagedPostgresqlImportFormat
                && Objects.equals(value, ((ManagedPostgresqlImportFormat) o).value);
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
        /** The {@code PLAIN} constant. */
        PLAIN,
        /** The {@code CUSTOM} constant. */
        CUSTOM,
        /** The {@code TAR} constant. */
        TAR
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLAIN} constant. */
        PLAIN,
        /** The {@code CUSTOM} constant. */
        CUSTOM,
        /** The {@code TAR} constant. */
        TAR,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

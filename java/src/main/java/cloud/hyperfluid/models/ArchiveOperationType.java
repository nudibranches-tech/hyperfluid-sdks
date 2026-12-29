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
public final class ArchiveOperationType implements ToQueryParam {
    /** The value {@code "import"}. */
    public static final ArchiveOperationType IMPORT =
            new ArchiveOperationType("import", Value.IMPORT);

    /** The value {@code "export"}. */
    public static final ArchiveOperationType EXPORT =
            new ArchiveOperationType("export", Value.EXPORT);

    /** The value {@code "copy"}. */
    public static final ArchiveOperationType COPY = new ArchiveOperationType("copy", Value.COPY);

    /** The value {@code "move"}. */
    public static final ArchiveOperationType MOVE = new ArchiveOperationType("move", Value.MOVE);

    private static final Map<String, ArchiveOperationType> constants =
            Map.ofEntries(
                    Map.entry("import", IMPORT),
                    Map.entry("export", EXPORT),
                    Map.entry("copy", COPY),
                    Map.entry("move", MOVE));

    private final String value;
    private final Value variant;

    private ArchiveOperationType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ArchiveOperationType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ArchiveOperationType of(String value) {
        ArchiveOperationType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ArchiveOperationType(value, Value._UNKNOWN);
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
                    "unknown ArchiveOperationType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArchiveOperationType
                && Objects.equals(value, ((ArchiveOperationType) o).value);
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
        /** The {@code IMPORT} constant. */
        IMPORT,
        /** The {@code EXPORT} constant. */
        EXPORT,
        /** The {@code COPY} constant. */
        COPY,
        /** The {@code MOVE} constant. */
        MOVE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code IMPORT} constant. */
        IMPORT,
        /** The {@code EXPORT} constant. */
        EXPORT,
        /** The {@code COPY} constant. */
        COPY,
        /** The {@code MOVE} constant. */
        MOVE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

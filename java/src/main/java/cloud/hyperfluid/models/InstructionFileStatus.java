// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How a run changed a file.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InstructionFileStatus implements ToQueryParam {
    /** The value {@code "added"}. */
    public static final InstructionFileStatus ADDED =
            new InstructionFileStatus("added", Value.ADDED);

    /** The value {@code "modified"}. */
    public static final InstructionFileStatus MODIFIED =
            new InstructionFileStatus("modified", Value.MODIFIED);

    /** The value {@code "removed"}. */
    public static final InstructionFileStatus REMOVED =
            new InstructionFileStatus("removed", Value.REMOVED);

    /** The value {@code "renamed"}. */
    public static final InstructionFileStatus RENAMED =
            new InstructionFileStatus("renamed", Value.RENAMED);

    private static final Map<String, InstructionFileStatus> constants =
            Map.ofEntries(
                    Map.entry("added", ADDED),
                    Map.entry("modified", MODIFIED),
                    Map.entry("removed", REMOVED),
                    Map.entry("renamed", RENAMED));

    private final String value;
    private final Value variant;

    private InstructionFileStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InstructionFileStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InstructionFileStatus of(String value) {
        InstructionFileStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InstructionFileStatus(value, Value._UNKNOWN);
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
                    "unknown InstructionFileStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InstructionFileStatus
                && Objects.equals(value, ((InstructionFileStatus) o).value);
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
        /** The {@code ADDED} constant. */
        ADDED,
        /** The {@code MODIFIED} constant. */
        MODIFIED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** The {@code RENAMED} constant. */
        RENAMED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ADDED} constant. */
        ADDED,
        /** The {@code MODIFIED} constant. */
        MODIFIED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** The {@code RENAMED} constant. */
        RENAMED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

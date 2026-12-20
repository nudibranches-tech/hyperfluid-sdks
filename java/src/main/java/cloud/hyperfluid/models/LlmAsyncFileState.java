// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * State of a file row.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LlmAsyncFileState implements ToQueryParam {
    /** The value {@code "uploading"}. */
    public static final LlmAsyncFileState UPLOADING =
            new LlmAsyncFileState("uploading", Value.UPLOADING);

    /** The value {@code "uploaded"}. */
    public static final LlmAsyncFileState UPLOADED =
            new LlmAsyncFileState("uploaded", Value.UPLOADED);

    /** The value {@code "deleted"}. */
    public static final LlmAsyncFileState DELETED = new LlmAsyncFileState("deleted", Value.DELETED);

    private static final Map<String, LlmAsyncFileState> constants =
            Map.ofEntries(
                    Map.entry("uploading", UPLOADING),
                    Map.entry("uploaded", UPLOADED),
                    Map.entry("deleted", DELETED));

    private final String value;
    private final Value variant;

    private LlmAsyncFileState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LlmAsyncFileState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LlmAsyncFileState of(String value) {
        LlmAsyncFileState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LlmAsyncFileState(value, Value._UNKNOWN);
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
                    "unknown LlmAsyncFileState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LlmAsyncFileState
                && Objects.equals(value, ((LlmAsyncFileState) o).value);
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
        /** The {@code UPLOADING} constant. */
        UPLOADING,
        /** The {@code UPLOADED} constant. */
        UPLOADED,
        /** The {@code DELETED} constant. */
        DELETED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UPLOADING} constant. */
        UPLOADING,
        /** The {@code UPLOADED} constant. */
        UPLOADED,
        /** The {@code DELETED} constant. */
        DELETED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * <code>batch</code> for an upload, <code>batch_output</code> for a batch's output and error files.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LlmAsyncFilePurpose implements ToQueryParam {
    /** The value {@code "batch"}. */
    public static final LlmAsyncFilePurpose BATCH = new LlmAsyncFilePurpose("batch", Value.BATCH);

    /** The value {@code "batch_output"}. */
    public static final LlmAsyncFilePurpose BATCH_OUTPUT =
            new LlmAsyncFilePurpose("batch_output", Value.BATCH_OUTPUT);

    private static final Map<String, LlmAsyncFilePurpose> constants =
            Map.ofEntries(Map.entry("batch", BATCH), Map.entry("batch_output", BATCH_OUTPUT));

    private final String value;
    private final Value variant;

    private LlmAsyncFilePurpose(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LlmAsyncFilePurpose holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LlmAsyncFilePurpose of(String value) {
        LlmAsyncFilePurpose constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LlmAsyncFilePurpose(value, Value._UNKNOWN);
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
                    "unknown LlmAsyncFilePurpose: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LlmAsyncFilePurpose
                && Objects.equals(value, ((LlmAsyncFilePurpose) o).value);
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
        /** The {@code BATCH} constant. */
        BATCH,
        /** The {@code BATCH_OUTPUT} constant. */
        BATCH_OUTPUT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BATCH} constant. */
        BATCH,
        /** The {@code BATCH_OUTPUT} constant. */
        BATCH_OUTPUT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

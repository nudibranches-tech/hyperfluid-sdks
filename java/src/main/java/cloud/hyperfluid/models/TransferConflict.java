// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What to do with an object that already exists at the destination.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TransferConflict implements ToQueryParam {
    /** The value {@code "fail"}. */
    public static final TransferConflict FAIL = new TransferConflict("fail", Value.FAIL);

    /** The value {@code "skip"}. */
    public static final TransferConflict SKIP = new TransferConflict("skip", Value.SKIP);

    /** The value {@code "overwrite"}. */
    public static final TransferConflict OVERWRITE =
            new TransferConflict("overwrite", Value.OVERWRITE);

    private static final Map<String, TransferConflict> constants =
            Map.ofEntries(
                    Map.entry("fail", FAIL),
                    Map.entry("skip", SKIP),
                    Map.entry("overwrite", OVERWRITE));

    private final String value;
    private final Value variant;

    private TransferConflict(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TransferConflict holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TransferConflict of(String value) {
        TransferConflict constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TransferConflict(value, Value._UNKNOWN);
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
                    "unknown TransferConflict: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TransferConflict && Objects.equals(value, ((TransferConflict) o).value);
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
        /** The {@code FAIL} constant. */
        FAIL,
        /** The {@code SKIP} constant. */
        SKIP,
        /** The {@code OVERWRITE} constant. */
        OVERWRITE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FAIL} constant. */
        FAIL,
        /** The {@code SKIP} constant. */
        SKIP,
        /** The {@code OVERWRITE} constant. */
        OVERWRITE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a Change stands (ADR-0060 D13.2). The UI words are Draft, In review, Applied, Closed.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ChangeStatus implements ToQueryParam {
    /** The value {@code "draft"}. */
    public static final ChangeStatus DRAFT = new ChangeStatus("draft", Value.DRAFT);

    /** The value {@code "open"}. */
    public static final ChangeStatus OPEN = new ChangeStatus("open", Value.OPEN);

    /** The value {@code "merged"}. */
    public static final ChangeStatus MERGED = new ChangeStatus("merged", Value.MERGED);

    /** The value {@code "closed"}. */
    public static final ChangeStatus CLOSED = new ChangeStatus("closed", Value.CLOSED);

    private static final Map<String, ChangeStatus> constants =
            Map.ofEntries(
                    Map.entry("draft", DRAFT),
                    Map.entry("open", OPEN),
                    Map.entry("merged", MERGED),
                    Map.entry("closed", CLOSED));

    private final String value;
    private final Value variant;

    private ChangeStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ChangeStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ChangeStatus of(String value) {
        ChangeStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ChangeStatus(value, Value._UNKNOWN);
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
                    "unknown ChangeStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ChangeStatus && Objects.equals(value, ((ChangeStatus) o).value);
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
        /** The {@code DRAFT} constant. */
        DRAFT,
        /** The {@code OPEN} constant. */
        OPEN,
        /** The {@code MERGED} constant. */
        MERGED,
        /** The {@code CLOSED} constant. */
        CLOSED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DRAFT} constant. */
        DRAFT,
        /** The {@code OPEN} constant. */
        OPEN,
        /** The {@code MERGED} constant. */
        MERGED,
        /** The {@code CLOSED} constant. */
        CLOSED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

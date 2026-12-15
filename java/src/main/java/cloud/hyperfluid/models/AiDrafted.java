// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * An item the Builder drafted for a person's instruction (ADR-0060 D13.3): still <code>proposed
 * </code> (it waits for the person in the Change's proposal and is not in the branch yet), or
 * <code>kept</code> (the person kept it as the Builder wrote it; the mark goes once anyone rewrites
 * the item).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AiDrafted implements ToQueryParam {
    /** The value {@code "proposed"}. */
    public static final AiDrafted PROPOSED = new AiDrafted("proposed", Value.PROPOSED);

    /** The value {@code "kept"}. */
    public static final AiDrafted KEPT = new AiDrafted("kept", Value.KEPT);

    private static final Map<String, AiDrafted> constants =
            Map.ofEntries(Map.entry("proposed", PROPOSED), Map.entry("kept", KEPT));

    private final String value;
    private final Value variant;

    private AiDrafted(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AiDrafted holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AiDrafted of(String value) {
        AiDrafted constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AiDrafted(value, Value._UNKNOWN);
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
                    "unknown AiDrafted: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AiDrafted && Objects.equals(value, ((AiDrafted) o).value);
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
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code KEPT} constant. */
        KEPT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code KEPT} constant. */
        KEPT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

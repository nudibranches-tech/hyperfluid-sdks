// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a traffic series of an edge counts.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TrafficScope implements ToQueryParam {
    /** The value {@code "pair"}. */
    public static final TrafficScope PAIR = new TrafficScope("pair", Value.PAIR);

    /** The value {@code "source_to_world"}. */
    public static final TrafficScope SOURCE_TO_WORLD =
            new TrafficScope("source_to_world", Value.SOURCE_TO_WORLD);

    /** The value {@code "into_destination"}. */
    public static final TrafficScope INTO_DESTINATION =
            new TrafficScope("into_destination", Value.INTO_DESTINATION);

    /** The value {@code "unsupported"}. */
    public static final TrafficScope UNSUPPORTED =
            new TrafficScope("unsupported", Value.UNSUPPORTED);

    private static final Map<String, TrafficScope> constants =
            Map.ofEntries(
                    Map.entry("pair", PAIR),
                    Map.entry("source_to_world", SOURCE_TO_WORLD),
                    Map.entry("into_destination", INTO_DESTINATION),
                    Map.entry("unsupported", UNSUPPORTED));

    private final String value;
    private final Value variant;

    private TrafficScope(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TrafficScope holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TrafficScope of(String value) {
        TrafficScope constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TrafficScope(value, Value._UNKNOWN);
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
                    "unknown TrafficScope: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TrafficScope && Objects.equals(value, ((TrafficScope) o).value);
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
        /** The {@code PAIR} constant. */
        PAIR,
        /** The {@code SOURCE_TO_WORLD} constant. */
        SOURCE_TO_WORLD,
        /** The {@code INTO_DESTINATION} constant. */
        INTO_DESTINATION,
        /** The {@code UNSUPPORTED} constant. */
        UNSUPPORTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PAIR} constant. */
        PAIR,
        /** The {@code SOURCE_TO_WORLD} constant. */
        SOURCE_TO_WORLD,
        /** The {@code INTO_DESTINATION} constant. */
        INTO_DESTINATION,
        /** The {@code UNSUPPORTED} constant. */
        UNSUPPORTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

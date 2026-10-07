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
public final class AtlasAssistantStatus implements ToQueryParam {
    /** The value {@code "answered"}. */
    public static final AtlasAssistantStatus ANSWERED =
            new AtlasAssistantStatus("answered", Value.ANSWERED);

    /** The value {@code "no_sources"}. */
    public static final AtlasAssistantStatus NO_SOURCES =
            new AtlasAssistantStatus("no_sources", Value.NO_SOURCES);

    /** The value {@code "unavailable"}. */
    public static final AtlasAssistantStatus UNAVAILABLE =
            new AtlasAssistantStatus("unavailable", Value.UNAVAILABLE);

    private static final Map<String, AtlasAssistantStatus> constants =
            Map.ofEntries(
                    Map.entry("answered", ANSWERED),
                    Map.entry("no_sources", NO_SOURCES),
                    Map.entry("unavailable", UNAVAILABLE));

    private final String value;
    private final Value variant;

    private AtlasAssistantStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AtlasAssistantStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AtlasAssistantStatus of(String value) {
        AtlasAssistantStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AtlasAssistantStatus(value, Value._UNKNOWN);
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
                    "unknown AtlasAssistantStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AtlasAssistantStatus
                && Objects.equals(value, ((AtlasAssistantStatus) o).value);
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
        /** The {@code ANSWERED} constant. */
        ANSWERED,
        /** The {@code NO_SOURCES} constant. */
        NO_SOURCES,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ANSWERED} constant. */
        ANSWERED,
        /** The {@code NO_SOURCES} constant. */
        NO_SOURCES,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

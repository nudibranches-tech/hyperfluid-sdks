// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What the sandbox reaches whatever its profile says.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CodeAlwaysAllowedDto implements ToQueryParam {
    /** The value {@code "ai_gateway"}. */
    public static final CodeAlwaysAllowedDto AI_GATEWAY =
            new CodeAlwaysAllowedDto("ai_gateway", Value.AI_GATEWAY);

    /** The value {@code "platform_api"}. */
    public static final CodeAlwaysAllowedDto PLATFORM_API =
            new CodeAlwaysAllowedDto("platform_api", Value.PLATFORM_API);

    /** The value {@code "git_host"}. */
    public static final CodeAlwaysAllowedDto GIT_HOST =
            new CodeAlwaysAllowedDto("git_host", Value.GIT_HOST);

    private static final Map<String, CodeAlwaysAllowedDto> constants =
            Map.ofEntries(
                    Map.entry("ai_gateway", AI_GATEWAY),
                    Map.entry("platform_api", PLATFORM_API),
                    Map.entry("git_host", GIT_HOST));

    private final String value;
    private final Value variant;

    private CodeAlwaysAllowedDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CodeAlwaysAllowedDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CodeAlwaysAllowedDto of(String value) {
        CodeAlwaysAllowedDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CodeAlwaysAllowedDto(value, Value._UNKNOWN);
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
                    "unknown CodeAlwaysAllowedDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CodeAlwaysAllowedDto
                && Objects.equals(value, ((CodeAlwaysAllowedDto) o).value);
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
        /** The {@code AI_GATEWAY} constant. */
        AI_GATEWAY,
        /** The {@code PLATFORM_API} constant. */
        PLATFORM_API,
        /** The {@code GIT_HOST} constant. */
        GIT_HOST
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AI_GATEWAY} constant. */
        AI_GATEWAY,
        /** The {@code PLATFORM_API} constant. */
        PLATFORM_API,
        /** The {@code GIT_HOST} constant. */
        GIT_HOST,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

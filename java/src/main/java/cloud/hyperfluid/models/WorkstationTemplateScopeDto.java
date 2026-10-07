// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Visibility scope of a workstation template.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class WorkstationTemplateScopeDto implements ToQueryParam {
    /** The value {@code "platform"}. */
    public static final WorkstationTemplateScopeDto PLATFORM =
            new WorkstationTemplateScopeDto("platform", Value.PLATFORM);

    /** The value {@code "org"}. */
    public static final WorkstationTemplateScopeDto ORG =
            new WorkstationTemplateScopeDto("org", Value.ORG);

    /** The value {@code "user"}. */
    public static final WorkstationTemplateScopeDto USER =
            new WorkstationTemplateScopeDto("user", Value.USER);

    private static final Map<String, WorkstationTemplateScopeDto> constants =
            Map.ofEntries(
                    Map.entry("platform", PLATFORM),
                    Map.entry("org", ORG),
                    Map.entry("user", USER));

    private final String value;
    private final Value variant;

    private WorkstationTemplateScopeDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown WorkstationTemplateScopeDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WorkstationTemplateScopeDto of(String value) {
        WorkstationTemplateScopeDto constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new WorkstationTemplateScopeDto(value, Value._UNKNOWN);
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
                    "unknown WorkstationTemplateScopeDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof WorkstationTemplateScopeDto
                && Objects.equals(value, ((WorkstationTemplateScopeDto) o).value);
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
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code ORG} constant. */
        ORG,
        /** The {@code USER} constant. */
        USER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code ORG} constant. */
        ORG,
        /** The {@code USER} constant. */
        USER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Who would decide the request, as a label: never a name.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ApproverGroup implements ToQueryParam {
    /** The value {@code "environment_admins"}. */
    public static final ApproverGroup ENVIRONMENT_ADMINS =
            new ApproverGroup("environment_admins", Value.ENVIRONMENT_ADMINS);

    /** The value {@code "organization_admins"}. */
    public static final ApproverGroup ORGANIZATION_ADMINS =
            new ApproverGroup("organization_admins", Value.ORGANIZATION_ADMINS);

    /** The value {@code "platform_team"}. */
    public static final ApproverGroup PLATFORM_TEAM =
            new ApproverGroup("platform_team", Value.PLATFORM_TEAM);

    private static final Map<String, ApproverGroup> constants =
            Map.ofEntries(
                    Map.entry("environment_admins", ENVIRONMENT_ADMINS),
                    Map.entry("organization_admins", ORGANIZATION_ADMINS),
                    Map.entry("platform_team", PLATFORM_TEAM));

    private final String value;
    private final Value variant;

    private ApproverGroup(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ApproverGroup holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ApproverGroup of(String value) {
        ApproverGroup constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ApproverGroup(value, Value._UNKNOWN);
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
                    "unknown ApproverGroup: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ApproverGroup && Objects.equals(value, ((ApproverGroup) o).value);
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
        /** The {@code ENVIRONMENT_ADMINS} constant. */
        ENVIRONMENT_ADMINS,
        /** The {@code ORGANIZATION_ADMINS} constant. */
        ORGANIZATION_ADMINS,
        /** The {@code PLATFORM_TEAM} constant. */
        PLATFORM_TEAM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ENVIRONMENT_ADMINS} constant. */
        ENVIRONMENT_ADMINS,
        /** The {@code ORGANIZATION_ADMINS} constant. */
        ORGANIZATION_ADMINS,
        /** The {@code PLATFORM_TEAM} constant. */
        PLATFORM_TEAM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

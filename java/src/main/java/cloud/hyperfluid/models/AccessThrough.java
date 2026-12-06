// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How the principal holds the access.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AccessThrough implements ToQueryParam {
    /** The value {@code "org_role"}. */
    public static final AccessThrough ORG_ROLE = new AccessThrough("org_role", Value.ORG_ROLE);

    /** The value {@code "role_binding"}. */
    public static final AccessThrough ROLE_BINDING =
            new AccessThrough("role_binding", Value.ROLE_BINDING);

    /** The value {@code "direct"}. */
    public static final AccessThrough DIRECT = new AccessThrough("direct", Value.DIRECT);

    /** The value {@code "group"}. */
    public static final AccessThrough GROUP = new AccessThrough("group", Value.GROUP);

    private static final Map<String, AccessThrough> constants =
            Map.ofEntries(
                    Map.entry("org_role", ORG_ROLE),
                    Map.entry("role_binding", ROLE_BINDING),
                    Map.entry("direct", DIRECT),
                    Map.entry("group", GROUP));

    private final String value;
    private final Value variant;

    private AccessThrough(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AccessThrough holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AccessThrough of(String value) {
        AccessThrough constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AccessThrough(value, Value._UNKNOWN);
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
                    "unknown AccessThrough: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AccessThrough && Objects.equals(value, ((AccessThrough) o).value);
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
        /** The {@code ORG_ROLE} constant. */
        ORG_ROLE,
        /** The {@code ROLE_BINDING} constant. */
        ROLE_BINDING,
        /** The {@code DIRECT} constant. */
        DIRECT,
        /** The {@code GROUP} constant. */
        GROUP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ORG_ROLE} constant. */
        ORG_ROLE,
        /** The {@code ROLE_BINDING} constant. */
        ROLE_BINDING,
        /** The {@code DIRECT} constant. */
        DIRECT,
        /** The {@code GROUP} constant. */
        GROUP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

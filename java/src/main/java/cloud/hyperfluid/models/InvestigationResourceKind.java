// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The kind of resource an investigation's evidence or fix points at.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InvestigationResourceKind implements ToQueryParam {
    /** The value {@code "container_app"}. */
    public static final InvestigationResourceKind CONTAINER_APP =
            new InvestigationResourceKind("container_app", Value.CONTAINER_APP);

    /** The value {@code "managed_postgresql"}. */
    public static final InvestigationResourceKind MANAGED_POSTGRESQL =
            new InvestigationResourceKind("managed_postgresql", Value.MANAGED_POSTGRESQL);

    private static final Map<String, InvestigationResourceKind> constants =
            Map.ofEntries(
                    Map.entry("container_app", CONTAINER_APP),
                    Map.entry("managed_postgresql", MANAGED_POSTGRESQL));

    private final String value;
    private final Value variant;

    private InvestigationResourceKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InvestigationResourceKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InvestigationResourceKind of(String value) {
        InvestigationResourceKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InvestigationResourceKind(value, Value._UNKNOWN);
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
                    "unknown InvestigationResourceKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InvestigationResourceKind
                && Objects.equals(value, ((InvestigationResourceKind) o).value);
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
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code MANAGED_POSTGRESQL} constant. */
        MANAGED_POSTGRESQL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTAINER_APP} constant. */
        CONTAINER_APP,
        /** The {@code MANAGED_POSTGRESQL} constant. */
        MANAGED_POSTGRESQL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

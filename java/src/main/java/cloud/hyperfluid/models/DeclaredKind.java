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
public final class DeclaredKind implements ToQueryParam {
    /** The value {@code "service_link"}. */
    public static final DeclaredKind SERVICE_LINK =
            new DeclaredKind("service_link", Value.SERVICE_LINK);

    /** The value {@code "public_endpoint"}. */
    public static final DeclaredKind PUBLIC_ENDPOINT =
            new DeclaredKind("public_endpoint", Value.PUBLIC_ENDPOINT);

    /** The value {@code "internet_egress"}. */
    public static final DeclaredKind INTERNET_EGRESS =
            new DeclaredKind("internet_egress", Value.INTERNET_EGRESS);

    private static final Map<String, DeclaredKind> constants =
            Map.ofEntries(
                    Map.entry("service_link", SERVICE_LINK),
                    Map.entry("public_endpoint", PUBLIC_ENDPOINT),
                    Map.entry("internet_egress", INTERNET_EGRESS));

    private final String value;
    private final Value variant;

    private DeclaredKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DeclaredKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DeclaredKind of(String value) {
        DeclaredKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DeclaredKind(value, Value._UNKNOWN);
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
                    "unknown DeclaredKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DeclaredKind && Objects.equals(value, ((DeclaredKind) o).value);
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
        /** The {@code SERVICE_LINK} constant. */
        SERVICE_LINK,
        /** The {@code PUBLIC_ENDPOINT} constant. */
        PUBLIC_ENDPOINT,
        /** The {@code INTERNET_EGRESS} constant. */
        INTERNET_EGRESS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SERVICE_LINK} constant. */
        SERVICE_LINK,
        /** The {@code PUBLIC_ENDPOINT} constant. */
        PUBLIC_ENDPOINT,
        /** The {@code INTERNET_EGRESS} constant. */
        INTERNET_EGRESS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * OIDC client kind for a container app's auth integration.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OidcClientKind implements ToQueryParam {
    /** The value {@code "Confidential"}. */
    public static final OidcClientKind CONFIDENTIAL =
            new OidcClientKind("Confidential", Value.CONFIDENTIAL);

    /** The value {@code "Public"}. */
    public static final OidcClientKind PUBLIC = new OidcClientKind("Public", Value.PUBLIC);

    private static final Map<String, OidcClientKind> constants =
            Map.ofEntries(Map.entry("Confidential", CONFIDENTIAL), Map.entry("Public", PUBLIC));

    private final String value;
    private final Value variant;

    private OidcClientKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OidcClientKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OidcClientKind of(String value) {
        OidcClientKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OidcClientKind(value, Value._UNKNOWN);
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
                    "unknown OidcClientKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OidcClientKind && Objects.equals(value, ((OidcClientKind) o).value);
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
        /** The {@code CONFIDENTIAL} constant. */
        CONFIDENTIAL,
        /** The {@code PUBLIC} constant. */
        PUBLIC
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONFIDENTIAL} constant. */
        CONFIDENTIAL,
        /** The {@code PUBLIC} constant. */
        PUBLIC,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

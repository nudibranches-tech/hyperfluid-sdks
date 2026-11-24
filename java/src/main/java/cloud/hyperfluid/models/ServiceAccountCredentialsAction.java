// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How a service account's credentials left the console.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ServiceAccountCredentialsAction implements ToQueryParam {
    /** The value {@code "download"}. */
    public static final ServiceAccountCredentialsAction DOWNLOAD =
            new ServiceAccountCredentialsAction("download", Value.DOWNLOAD);

    /** The value {@code "rotate"}. */
    public static final ServiceAccountCredentialsAction ROTATE =
            new ServiceAccountCredentialsAction("rotate", Value.ROTATE);

    private static final Map<String, ServiceAccountCredentialsAction> constants =
            Map.ofEntries(Map.entry("download", DOWNLOAD), Map.entry("rotate", ROTATE));

    private final String value;
    private final Value variant;

    private ServiceAccountCredentialsAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ServiceAccountCredentialsAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ServiceAccountCredentialsAction of(String value) {
        ServiceAccountCredentialsAction constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new ServiceAccountCredentialsAction(value, Value._UNKNOWN);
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
                    "unknown ServiceAccountCredentialsAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ServiceAccountCredentialsAction
                && Objects.equals(value, ((ServiceAccountCredentialsAction) o).value);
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
        /** The {@code DOWNLOAD} constant. */
        DOWNLOAD,
        /** The {@code ROTATE} constant. */
        ROTATE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DOWNLOAD} constant. */
        DOWNLOAD,
        /** The {@code ROTATE} constant. */
        ROTATE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

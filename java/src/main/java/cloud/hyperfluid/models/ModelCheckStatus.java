// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What the check of a model came to.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ModelCheckStatus implements ToQueryParam {
    /** The value {@code "accepted"}. */
    public static final ModelCheckStatus ACCEPTED =
            new ModelCheckStatus("accepted", Value.ACCEPTED);

    /** The value {@code "refused"}. */
    public static final ModelCheckStatus REFUSED = new ModelCheckStatus("refused", Value.REFUSED);

    /** The value {@code "secret_missing"}. */
    public static final ModelCheckStatus SECRET_MISSING =
            new ModelCheckStatus("secret_missing", Value.SECRET_MISSING);

    /** The value {@code "not_ready"}. */
    public static final ModelCheckStatus NOT_READY =
            new ModelCheckStatus("not_ready", Value.NOT_READY);

    /** The value {@code "unsupported"}. */
    public static final ModelCheckStatus UNSUPPORTED =
            new ModelCheckStatus("unsupported", Value.UNSUPPORTED);

    /** The value {@code "unchecked"}. */
    public static final ModelCheckStatus UNCHECKED =
            new ModelCheckStatus("unchecked", Value.UNCHECKED);

    private static final Map<String, ModelCheckStatus> constants =
            Map.ofEntries(
                    Map.entry("accepted", ACCEPTED),
                    Map.entry("refused", REFUSED),
                    Map.entry("secret_missing", SECRET_MISSING),
                    Map.entry("not_ready", NOT_READY),
                    Map.entry("unsupported", UNSUPPORTED),
                    Map.entry("unchecked", UNCHECKED));

    private final String value;
    private final Value variant;

    private ModelCheckStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ModelCheckStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ModelCheckStatus of(String value) {
        ModelCheckStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ModelCheckStatus(value, Value._UNKNOWN);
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
                    "unknown ModelCheckStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ModelCheckStatus && Objects.equals(value, ((ModelCheckStatus) o).value);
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
        /** The {@code ACCEPTED} constant. */
        ACCEPTED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code SECRET_MISSING} constant. */
        SECRET_MISSING,
        /** The {@code NOT_READY} constant. */
        NOT_READY,
        /** The {@code UNSUPPORTED} constant. */
        UNSUPPORTED,
        /** The {@code UNCHECKED} constant. */
        UNCHECKED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ACCEPTED} constant. */
        ACCEPTED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code SECRET_MISSING} constant. */
        SECRET_MISSING,
        /** The {@code NOT_READY} constant. */
        NOT_READY,
        /** The {@code UNSUPPORTED} constant. */
        UNSUPPORTED,
        /** The {@code UNCHECKED} constant. */
        UNCHECKED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

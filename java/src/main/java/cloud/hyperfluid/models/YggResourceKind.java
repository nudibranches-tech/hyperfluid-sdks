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
public final class YggResourceKind implements ToQueryParam {
    /** The value {@code "postgres"}. */
    public static final YggResourceKind POSTGRES = new YggResourceKind("postgres", Value.POSTGRES);

    /** The value {@code "bucket"}. */
    public static final YggResourceKind BUCKET = new YggResourceKind("bucket", Value.BUCKET);

    /** The value {@code "secret"}. */
    public static final YggResourceKind SECRET = new YggResourceKind("secret", Value.SECRET);

    /** The value {@code "model"}. */
    public static final YggResourceKind MODEL = new YggResourceKind("model", Value.MODEL);

    private static final Map<String, YggResourceKind> constants =
            Map.ofEntries(
                    Map.entry("postgres", POSTGRES),
                    Map.entry("bucket", BUCKET),
                    Map.entry("secret", SECRET),
                    Map.entry("model", MODEL));

    private final String value;
    private final Value variant;

    private YggResourceKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown YggResourceKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static YggResourceKind of(String value) {
        YggResourceKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new YggResourceKind(value, Value._UNKNOWN);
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
                    "unknown YggResourceKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof YggResourceKind && Objects.equals(value, ((YggResourceKind) o).value);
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
        /** The {@code POSTGRES} constant. */
        POSTGRES,
        /** The {@code BUCKET} constant. */
        BUCKET,
        /** The {@code SECRET} constant. */
        SECRET,
        /** The {@code MODEL} constant. */
        MODEL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code POSTGRES} constant. */
        POSTGRES,
        /** The {@code BUCKET} constant. */
        BUCKET,
        /** The {@code SECRET} constant. */
        SECRET,
        /** The {@code MODEL} constant. */
        MODEL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

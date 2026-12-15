// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * One part of the organization's storage the tenant may see the state of.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class StorageCheckKind implements ToQueryParam {
    /** The value {@code "organization"}. */
    public static final StorageCheckKind ORGANIZATION =
            new StorageCheckKind("organization", Value.ORGANIZATION);

    /** The value {@code "storage"}. */
    public static final StorageCheckKind STORAGE = new StorageCheckKind("storage", Value.STORAGE);

    /** The value {@code "access_policy"}. */
    public static final StorageCheckKind ACCESS_POLICY =
            new StorageCheckKind("access_policy", Value.ACCESS_POLICY);

    /** The value {@code "access_tokens"}. */
    public static final StorageCheckKind ACCESS_TOKENS =
            new StorageCheckKind("access_tokens", Value.ACCESS_TOKENS);

    /** The value {@code "s3_gateway"}. */
    public static final StorageCheckKind S3_GATEWAY =
            new StorageCheckKind("s3_gateway", Value.S3_GATEWAY);

    /** The value {@code "encryption"}. */
    public static final StorageCheckKind ENCRYPTION =
            new StorageCheckKind("encryption", Value.ENCRYPTION);

    private static final Map<String, StorageCheckKind> constants =
            Map.ofEntries(
                    Map.entry("organization", ORGANIZATION),
                    Map.entry("storage", STORAGE),
                    Map.entry("access_policy", ACCESS_POLICY),
                    Map.entry("access_tokens", ACCESS_TOKENS),
                    Map.entry("s3_gateway", S3_GATEWAY),
                    Map.entry("encryption", ENCRYPTION));

    private final String value;
    private final Value variant;

    private StorageCheckKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown StorageCheckKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static StorageCheckKind of(String value) {
        StorageCheckKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new StorageCheckKind(value, Value._UNKNOWN);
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
                    "unknown StorageCheckKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof StorageCheckKind && Objects.equals(value, ((StorageCheckKind) o).value);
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
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** The {@code STORAGE} constant. */
        STORAGE,
        /** The {@code ACCESS_POLICY} constant. */
        ACCESS_POLICY,
        /** The {@code ACCESS_TOKENS} constant. */
        ACCESS_TOKENS,
        /** The {@code S3_GATEWAY} constant. */
        S3_GATEWAY,
        /** The {@code ENCRYPTION} constant. */
        ENCRYPTION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** The {@code STORAGE} constant. */
        STORAGE,
        /** The {@code ACCESS_POLICY} constant. */
        ACCESS_POLICY,
        /** The {@code ACCESS_TOKENS} constant. */
        ACCESS_TOKENS,
        /** The {@code S3_GATEWAY} constant. */
        S3_GATEWAY,
        /** The {@code ENCRYPTION} constant. */
        ENCRYPTION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

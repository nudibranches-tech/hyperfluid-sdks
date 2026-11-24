// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What Hyperfluid does about encryption at rest on a zone's new buckets. It says what the platform
 * adds, never what the disks do.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EncryptionAtRest implements ToQueryParam {
    /** The value {@code "platform_sse_s3"}. */
    public static final EncryptionAtRest PLATFORM_SSE_S3 =
            new EncryptionAtRest("platform_sse_s3", Value.PLATFORM_SSE_S3);

    /** The value {@code "not_added_by_platform"}. */
    public static final EncryptionAtRest NOT_ADDED_BY_PLATFORM =
            new EncryptionAtRest("not_added_by_platform", Value.NOT_ADDED_BY_PLATFORM);

    /** The value {@code "provider_managed"}. */
    public static final EncryptionAtRest PROVIDER_MANAGED =
            new EncryptionAtRest("provider_managed", Value.PROVIDER_MANAGED);

    private static final Map<String, EncryptionAtRest> constants =
            Map.ofEntries(
                    Map.entry("platform_sse_s3", PLATFORM_SSE_S3),
                    Map.entry("not_added_by_platform", NOT_ADDED_BY_PLATFORM),
                    Map.entry("provider_managed", PROVIDER_MANAGED));

    private final String value;
    private final Value variant;

    private EncryptionAtRest(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EncryptionAtRest holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EncryptionAtRest of(String value) {
        EncryptionAtRest constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EncryptionAtRest(value, Value._UNKNOWN);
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
                    "unknown EncryptionAtRest: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EncryptionAtRest && Objects.equals(value, ((EncryptionAtRest) o).value);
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
        /** The {@code PLATFORM_SSE_S3} constant. */
        PLATFORM_SSE_S3,
        /** The {@code NOT_ADDED_BY_PLATFORM} constant. */
        NOT_ADDED_BY_PLATFORM,
        /** The {@code PROVIDER_MANAGED} constant. */
        PROVIDER_MANAGED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLATFORM_SSE_S3} constant. */
        PLATFORM_SSE_S3,
        /** The {@code NOT_ADDED_BY_PLATFORM} constant. */
        NOT_ADDED_BY_PLATFORM,
        /** The {@code PROVIDER_MANAGED} constant. */
        PROVIDER_MANAGED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

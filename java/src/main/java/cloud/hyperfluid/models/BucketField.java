// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which fact about a bucket an environment variable receives.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BucketField implements ToQueryParam {
    /** The value {@code "endpoint"}. */
    public static final BucketField ENDPOINT = new BucketField("endpoint", Value.ENDPOINT);

    /** The value {@code "endpointHost"}. */
    public static final BucketField ENDPOINT_HOST =
            new BucketField("endpointHost", Value.ENDPOINT_HOST);

    /** The value {@code "useTls"}. */
    public static final BucketField USE_TLS = new BucketField("useTls", Value.USE_TLS);

    /** The value {@code "bucket"}. */
    public static final BucketField BUCKET = new BucketField("bucket", Value.BUCKET);

    /** The value {@code "accessKeyId"}. */
    public static final BucketField ACCESS_KEY_ID =
            new BucketField("accessKeyId", Value.ACCESS_KEY_ID);

    /** The value {@code "secretAccessKey"}. */
    public static final BucketField SECRET_ACCESS_KEY =
            new BucketField("secretAccessKey", Value.SECRET_ACCESS_KEY);

    /** The value {@code "region"}. */
    public static final BucketField REGION = new BucketField("region", Value.REGION);

    private static final Map<String, BucketField> constants =
            Map.ofEntries(
                    Map.entry("endpoint", ENDPOINT),
                    Map.entry("endpointHost", ENDPOINT_HOST),
                    Map.entry("useTls", USE_TLS),
                    Map.entry("bucket", BUCKET),
                    Map.entry("accessKeyId", ACCESS_KEY_ID),
                    Map.entry("secretAccessKey", SECRET_ACCESS_KEY),
                    Map.entry("region", REGION));

    private final String value;
    private final Value variant;

    private BucketField(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BucketField holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BucketField of(String value) {
        BucketField constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BucketField(value, Value._UNKNOWN);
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
                    "unknown BucketField: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BucketField && Objects.equals(value, ((BucketField) o).value);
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
        /** The {@code ENDPOINT} constant. */
        ENDPOINT,
        /** The {@code ENDPOINT_HOST} constant. */
        ENDPOINT_HOST,
        /** The {@code USE_TLS} constant. */
        USE_TLS,
        /** The {@code BUCKET} constant. */
        BUCKET,
        /** The {@code ACCESS_KEY_ID} constant. */
        ACCESS_KEY_ID,
        /** The {@code SECRET_ACCESS_KEY} constant. */
        SECRET_ACCESS_KEY,
        /** The {@code REGION} constant. */
        REGION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ENDPOINT} constant. */
        ENDPOINT,
        /** The {@code ENDPOINT_HOST} constant. */
        ENDPOINT_HOST,
        /** The {@code USE_TLS} constant. */
        USE_TLS,
        /** The {@code BUCKET} constant. */
        BUCKET,
        /** The {@code ACCESS_KEY_ID} constant. */
        ACCESS_KEY_ID,
        /** The {@code SECRET_ACCESS_KEY} constant. */
        SECRET_ACCESS_KEY,
        /** The {@code REGION} constant. */
        REGION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

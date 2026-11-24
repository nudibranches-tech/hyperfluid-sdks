// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a versioning write asks for. <code>unset</code> is the escape door of a versioning the
 * backend never held (a create-time setting the zone refused): it removes the setting, and is
 * refused once the backend holds versioning or the bucket is under Object Lock.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BucketVersioningRequestStatus implements ToQueryParam {
    /** The value {@code "enabled"}. */
    public static final BucketVersioningRequestStatus ENABLED =
            new BucketVersioningRequestStatus("enabled", Value.ENABLED);

    /** The value {@code "suspended"}. */
    public static final BucketVersioningRequestStatus SUSPENDED =
            new BucketVersioningRequestStatus("suspended", Value.SUSPENDED);

    /** The value {@code "unset"}. */
    public static final BucketVersioningRequestStatus UNSET =
            new BucketVersioningRequestStatus("unset", Value.UNSET);

    private static final Map<String, BucketVersioningRequestStatus> constants =
            Map.ofEntries(
                    Map.entry("enabled", ENABLED),
                    Map.entry("suspended", SUSPENDED),
                    Map.entry("unset", UNSET));

    private final String value;
    private final Value variant;

    private BucketVersioningRequestStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BucketVersioningRequestStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BucketVersioningRequestStatus of(String value) {
        BucketVersioningRequestStatus constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new BucketVersioningRequestStatus(value, Value._UNKNOWN);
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
                    "unknown BucketVersioningRequestStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BucketVersioningRequestStatus
                && Objects.equals(value, ((BucketVersioningRequestStatus) o).value);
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
        /** The {@code ENABLED} constant. */
        ENABLED,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code UNSET} constant. */
        UNSET
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ENABLED} constant. */
        ENABLED,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code UNSET} constant. */
        UNSET,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

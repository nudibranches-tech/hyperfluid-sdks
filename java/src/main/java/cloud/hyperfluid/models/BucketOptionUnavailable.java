// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why an option cannot be set on a bucket of a zone: one enum for every option, shared by the zone
 * listing, the create refusals and the bucket doors (the versioning door's answer included).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BucketOptionUnavailable implements ToQueryParam {
    /** The value {@code "backend_unsupported"}. */
    public static final BucketOptionUnavailable BACKEND_UNSUPPORTED =
            new BucketOptionUnavailable("backend_unsupported", Value.BACKEND_UNSUPPORTED);

    /** The value {@code "gateway_release"}. */
    public static final BucketOptionUnavailable GATEWAY_RELEASE =
            new BucketOptionUnavailable("gateway_release", Value.GATEWAY_RELEASE);

    /** The value {@code "capabilities_unknown"}. */
    public static final BucketOptionUnavailable CAPABILITIES_UNKNOWN =
            new BucketOptionUnavailable("capabilities_unknown", Value.CAPABILITIES_UNKNOWN);

    /** The value {@code "requires_versioning"}. */
    public static final BucketOptionUnavailable REQUIRES_VERSIONING =
            new BucketOptionUnavailable("requires_versioning", Value.REQUIRES_VERSIONING);

    /** The value {@code "not_proven_on_driver"}. */
    public static final BucketOptionUnavailable NOT_PROVEN_ON_DRIVER =
            new BucketOptionUnavailable("not_proven_on_driver", Value.NOT_PROVEN_ON_DRIVER);

    /** The value {@code "audit_disabled"}. */
    public static final BucketOptionUnavailable AUDIT_DISABLED =
            new BucketOptionUnavailable("audit_disabled", Value.AUDIT_DISABLED);

    private static final Map<String, BucketOptionUnavailable> constants =
            Map.ofEntries(
                    Map.entry("backend_unsupported", BACKEND_UNSUPPORTED),
                    Map.entry("gateway_release", GATEWAY_RELEASE),
                    Map.entry("capabilities_unknown", CAPABILITIES_UNKNOWN),
                    Map.entry("requires_versioning", REQUIRES_VERSIONING),
                    Map.entry("not_proven_on_driver", NOT_PROVEN_ON_DRIVER),
                    Map.entry("audit_disabled", AUDIT_DISABLED));

    private final String value;
    private final Value variant;

    private BucketOptionUnavailable(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BucketOptionUnavailable holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BucketOptionUnavailable of(String value) {
        BucketOptionUnavailable constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BucketOptionUnavailable(value, Value._UNKNOWN);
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
                    "unknown BucketOptionUnavailable: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BucketOptionUnavailable
                && Objects.equals(value, ((BucketOptionUnavailable) o).value);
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
        /** The {@code BACKEND_UNSUPPORTED} constant. */
        BACKEND_UNSUPPORTED,
        /** The {@code GATEWAY_RELEASE} constant. */
        GATEWAY_RELEASE,
        /** The {@code CAPABILITIES_UNKNOWN} constant. */
        CAPABILITIES_UNKNOWN,
        /** The {@code REQUIRES_VERSIONING} constant. */
        REQUIRES_VERSIONING,
        /** The {@code NOT_PROVEN_ON_DRIVER} constant. */
        NOT_PROVEN_ON_DRIVER,
        /** The {@code AUDIT_DISABLED} constant. */
        AUDIT_DISABLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BACKEND_UNSUPPORTED} constant. */
        BACKEND_UNSUPPORTED,
        /** The {@code GATEWAY_RELEASE} constant. */
        GATEWAY_RELEASE,
        /** The {@code CAPABILITIES_UNKNOWN} constant. */
        CAPABILITIES_UNKNOWN,
        /** The {@code REQUIRES_VERSIONING} constant. */
        REQUIRES_VERSIONING,
        /** The {@code NOT_PROVEN_ON_DRIVER} constant. */
        NOT_PROVEN_ON_DRIVER,
        /** The {@code AUDIT_DISABLED} constant. */
        AUDIT_DISABLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

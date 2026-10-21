// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a check produced no image. The app keeps running the last good one.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ResolveFailureReason implements ToQueryParam {
    /** The value {@code "FetchFailed"}. */
    public static final ResolveFailureReason FETCH_FAILED =
            new ResolveFailureReason("FetchFailed", Value.FETCH_FAILED);

    /** The value {@code "CredentialNotFound"}. */
    public static final ResolveFailureReason CREDENTIAL_NOT_FOUND =
            new ResolveFailureReason("CredentialNotFound", Value.CREDENTIAL_NOT_FOUND);

    /** The value {@code "CredentialRejected"}. */
    public static final ResolveFailureReason CREDENTIAL_REJECTED =
            new ResolveFailureReason("CredentialRejected", Value.CREDENTIAL_REJECTED);

    /** The value {@code "RateLimited"}. */
    public static final ResolveFailureReason RATE_LIMITED =
            new ResolveFailureReason("RateLimited", Value.RATE_LIMITED);

    /** The value {@code "InvalidSource"}. */
    public static final ResolveFailureReason INVALID_SOURCE =
            new ResolveFailureReason("InvalidSource", Value.INVALID_SOURCE);

    /** The value {@code "FileNotFound"}. */
    public static final ResolveFailureReason FILE_NOT_FOUND =
            new ResolveFailureReason("FileNotFound", Value.FILE_NOT_FOUND);

    /** The value {@code "InvalidFile"}. */
    public static final ResolveFailureReason INVALID_FILE =
            new ResolveFailureReason("InvalidFile", Value.INVALID_FILE);

    /** The value {@code "PullSecretNotFound"}. */
    public static final ResolveFailureReason PULL_SECRET_NOT_FOUND =
            new ResolveFailureReason("PullSecretNotFound", Value.PULL_SECRET_NOT_FOUND);

    /** The value {@code "TooManyTags"}. */
    public static final ResolveFailureReason TOO_MANY_TAGS =
            new ResolveFailureReason("TooManyTags", Value.TOO_MANY_TAGS);

    /** The value {@code "NoMatchingTag"}. */
    public static final ResolveFailureReason NO_MATCHING_TAG =
            new ResolveFailureReason("NoMatchingTag", Value.NO_MATCHING_TAG);

    private static final Map<String, ResolveFailureReason> constants =
            Map.ofEntries(
                    Map.entry("FetchFailed", FETCH_FAILED),
                    Map.entry("CredentialNotFound", CREDENTIAL_NOT_FOUND),
                    Map.entry("CredentialRejected", CREDENTIAL_REJECTED),
                    Map.entry("RateLimited", RATE_LIMITED),
                    Map.entry("InvalidSource", INVALID_SOURCE),
                    Map.entry("FileNotFound", FILE_NOT_FOUND),
                    Map.entry("InvalidFile", INVALID_FILE),
                    Map.entry("PullSecretNotFound", PULL_SECRET_NOT_FOUND),
                    Map.entry("TooManyTags", TOO_MANY_TAGS),
                    Map.entry("NoMatchingTag", NO_MATCHING_TAG));

    private final String value;
    private final Value variant;

    private ResolveFailureReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ResolveFailureReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ResolveFailureReason of(String value) {
        ResolveFailureReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ResolveFailureReason(value, Value._UNKNOWN);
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
                    "unknown ResolveFailureReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ResolveFailureReason
                && Objects.equals(value, ((ResolveFailureReason) o).value);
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
        /** The {@code FETCH_FAILED} constant. */
        FETCH_FAILED,
        /** The {@code CREDENTIAL_NOT_FOUND} constant. */
        CREDENTIAL_NOT_FOUND,
        /** The {@code CREDENTIAL_REJECTED} constant. */
        CREDENTIAL_REJECTED,
        /** The {@code RATE_LIMITED} constant. */
        RATE_LIMITED,
        /** The {@code INVALID_SOURCE} constant. */
        INVALID_SOURCE,
        /** The {@code FILE_NOT_FOUND} constant. */
        FILE_NOT_FOUND,
        /** The {@code INVALID_FILE} constant. */
        INVALID_FILE,
        /** The {@code PULL_SECRET_NOT_FOUND} constant. */
        PULL_SECRET_NOT_FOUND,
        /** The {@code TOO_MANY_TAGS} constant. */
        TOO_MANY_TAGS,
        /** The {@code NO_MATCHING_TAG} constant. */
        NO_MATCHING_TAG
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FETCH_FAILED} constant. */
        FETCH_FAILED,
        /** The {@code CREDENTIAL_NOT_FOUND} constant. */
        CREDENTIAL_NOT_FOUND,
        /** The {@code CREDENTIAL_REJECTED} constant. */
        CREDENTIAL_REJECTED,
        /** The {@code RATE_LIMITED} constant. */
        RATE_LIMITED,
        /** The {@code INVALID_SOURCE} constant. */
        INVALID_SOURCE,
        /** The {@code FILE_NOT_FOUND} constant. */
        FILE_NOT_FOUND,
        /** The {@code INVALID_FILE} constant. */
        INVALID_FILE,
        /** The {@code PULL_SECRET_NOT_FOUND} constant. */
        PULL_SECRET_NOT_FOUND,
        /** The {@code TOO_MANY_TAGS} constant. */
        TOO_MANY_TAGS,
        /** The {@code NO_MATCHING_TAG} constant. */
        NO_MATCHING_TAG,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

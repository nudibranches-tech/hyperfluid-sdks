// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The machine-readable reason of a refusal, stable across releases.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ArgocdErrorCode implements ToQueryParam {
    /** The value {@code "ARGOCD_NOT_CONNECTED"}. */
    public static final ArgocdErrorCode ARGOCD_NOT_CONNECTED =
            new ArgocdErrorCode("ARGOCD_NOT_CONNECTED", Value.ARGOCD_NOT_CONNECTED);

    /** The value {@code "ARGOCD_UNREACHABLE"}. */
    public static final ArgocdErrorCode ARGOCD_UNREACHABLE =
            new ArgocdErrorCode("ARGOCD_UNREACHABLE", Value.ARGOCD_UNREACHABLE);

    /** The value {@code "ARGOCD_TOKEN_REJECTED"}. */
    public static final ArgocdErrorCode ARGOCD_TOKEN_REJECTED =
            new ArgocdErrorCode("ARGOCD_TOKEN_REJECTED", Value.ARGOCD_TOKEN_REJECTED);

    /** The value {@code "ARGOCD_PROJECT_TOO_LARGE"}. */
    public static final ArgocdErrorCode ARGOCD_PROJECT_TOO_LARGE =
            new ArgocdErrorCode("ARGOCD_PROJECT_TOO_LARGE", Value.ARGOCD_PROJECT_TOO_LARGE);

    /** The value {@code "ARGOCD_BUSY"}. */
    public static final ArgocdErrorCode ARGOCD_BUSY =
            new ArgocdErrorCode("ARGOCD_BUSY", Value.ARGOCD_BUSY);

    /** The value {@code "ARGOCD_INVALID"}. */
    public static final ArgocdErrorCode ARGOCD_INVALID =
            new ArgocdErrorCode("ARGOCD_INVALID", Value.ARGOCD_INVALID);

    /** The value {@code "ARGOCD_PRECONDITION"}. */
    public static final ArgocdErrorCode ARGOCD_PRECONDITION =
            new ArgocdErrorCode("ARGOCD_PRECONDITION", Value.ARGOCD_PRECONDITION);

    /** The value {@code "ARGOCD_APP_NOT_IN_ENVIRONMENT"}. */
    public static final ArgocdErrorCode ARGOCD_APP_NOT_IN_ENVIRONMENT =
            new ArgocdErrorCode(
                    "ARGOCD_APP_NOT_IN_ENVIRONMENT", Value.ARGOCD_APP_NOT_IN_ENVIRONMENT);

    /** The value {@code "ARGOCD_APP_READ_ONLY"}. */
    public static final ArgocdErrorCode ARGOCD_APP_READ_ONLY =
            new ArgocdErrorCode("ARGOCD_APP_READ_ONLY", Value.ARGOCD_APP_READ_ONLY);

    /** The value {@code "ARGOCD_APP_GENERATED"}. */
    public static final ArgocdErrorCode ARGOCD_APP_GENERATED =
            new ArgocdErrorCode("ARGOCD_APP_GENERATED", Value.ARGOCD_APP_GENERATED);

    /** The value {@code "ARGOCD_REVISION_LOCKED"}. */
    public static final ArgocdErrorCode ARGOCD_REVISION_LOCKED =
            new ArgocdErrorCode("ARGOCD_REVISION_LOCKED", Value.ARGOCD_REVISION_LOCKED);

    /** The value {@code "ARGOCD_OPEN_RECORDS"}. */
    public static final ArgocdErrorCode ARGOCD_OPEN_RECORDS =
            new ArgocdErrorCode("ARGOCD_OPEN_RECORDS", Value.ARGOCD_OPEN_RECORDS);

    /** The value {@code "ARGOCD_URL_REFUSED"}. */
    public static final ArgocdErrorCode ARGOCD_URL_REFUSED =
            new ArgocdErrorCode("ARGOCD_URL_REFUSED", Value.ARGOCD_URL_REFUSED);

    /** The value {@code "ARGOCD_TOKEN_REQUIRED"}. */
    public static final ArgocdErrorCode ARGOCD_TOKEN_REQUIRED =
            new ArgocdErrorCode("ARGOCD_TOKEN_REQUIRED", Value.ARGOCD_TOKEN_REQUIRED);

    /** The value {@code "ARGOCD_VERSION_UNSUPPORTED"}. */
    public static final ArgocdErrorCode ARGOCD_VERSION_UNSUPPORTED =
            new ArgocdErrorCode("ARGOCD_VERSION_UNSUPPORTED", Value.ARGOCD_VERSION_UNSUPPORTED);

    private static final Map<String, ArgocdErrorCode> constants =
            Map.ofEntries(
                    Map.entry("ARGOCD_NOT_CONNECTED", ARGOCD_NOT_CONNECTED),
                    Map.entry("ARGOCD_UNREACHABLE", ARGOCD_UNREACHABLE),
                    Map.entry("ARGOCD_TOKEN_REJECTED", ARGOCD_TOKEN_REJECTED),
                    Map.entry("ARGOCD_PROJECT_TOO_LARGE", ARGOCD_PROJECT_TOO_LARGE),
                    Map.entry("ARGOCD_BUSY", ARGOCD_BUSY),
                    Map.entry("ARGOCD_INVALID", ARGOCD_INVALID),
                    Map.entry("ARGOCD_PRECONDITION", ARGOCD_PRECONDITION),
                    Map.entry("ARGOCD_APP_NOT_IN_ENVIRONMENT", ARGOCD_APP_NOT_IN_ENVIRONMENT),
                    Map.entry("ARGOCD_APP_READ_ONLY", ARGOCD_APP_READ_ONLY),
                    Map.entry("ARGOCD_APP_GENERATED", ARGOCD_APP_GENERATED),
                    Map.entry("ARGOCD_REVISION_LOCKED", ARGOCD_REVISION_LOCKED),
                    Map.entry("ARGOCD_OPEN_RECORDS", ARGOCD_OPEN_RECORDS),
                    Map.entry("ARGOCD_URL_REFUSED", ARGOCD_URL_REFUSED),
                    Map.entry("ARGOCD_TOKEN_REQUIRED", ARGOCD_TOKEN_REQUIRED),
                    Map.entry("ARGOCD_VERSION_UNSUPPORTED", ARGOCD_VERSION_UNSUPPORTED));

    private final String value;
    private final Value variant;

    private ArgocdErrorCode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ArgocdErrorCode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ArgocdErrorCode of(String value) {
        ArgocdErrorCode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ArgocdErrorCode(value, Value._UNKNOWN);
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
                    "unknown ArgocdErrorCode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArgocdErrorCode && Objects.equals(value, ((ArgocdErrorCode) o).value);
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
        /** The {@code ARGOCD_NOT_CONNECTED} constant. */
        ARGOCD_NOT_CONNECTED,
        /** The {@code ARGOCD_UNREACHABLE} constant. */
        ARGOCD_UNREACHABLE,
        /** The {@code ARGOCD_TOKEN_REJECTED} constant. */
        ARGOCD_TOKEN_REJECTED,
        /** The {@code ARGOCD_PROJECT_TOO_LARGE} constant. */
        ARGOCD_PROJECT_TOO_LARGE,
        /** The {@code ARGOCD_BUSY} constant. */
        ARGOCD_BUSY,
        /** The {@code ARGOCD_INVALID} constant. */
        ARGOCD_INVALID,
        /** The {@code ARGOCD_PRECONDITION} constant. */
        ARGOCD_PRECONDITION,
        /** The {@code ARGOCD_APP_NOT_IN_ENVIRONMENT} constant. */
        ARGOCD_APP_NOT_IN_ENVIRONMENT,
        /** The {@code ARGOCD_APP_READ_ONLY} constant. */
        ARGOCD_APP_READ_ONLY,
        /** The {@code ARGOCD_APP_GENERATED} constant. */
        ARGOCD_APP_GENERATED,
        /** The {@code ARGOCD_REVISION_LOCKED} constant. */
        ARGOCD_REVISION_LOCKED,
        /** The {@code ARGOCD_OPEN_RECORDS} constant. */
        ARGOCD_OPEN_RECORDS,
        /** The {@code ARGOCD_URL_REFUSED} constant. */
        ARGOCD_URL_REFUSED,
        /** The {@code ARGOCD_TOKEN_REQUIRED} constant. */
        ARGOCD_TOKEN_REQUIRED,
        /** The {@code ARGOCD_VERSION_UNSUPPORTED} constant. */
        ARGOCD_VERSION_UNSUPPORTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ARGOCD_NOT_CONNECTED} constant. */
        ARGOCD_NOT_CONNECTED,
        /** The {@code ARGOCD_UNREACHABLE} constant. */
        ARGOCD_UNREACHABLE,
        /** The {@code ARGOCD_TOKEN_REJECTED} constant. */
        ARGOCD_TOKEN_REJECTED,
        /** The {@code ARGOCD_PROJECT_TOO_LARGE} constant. */
        ARGOCD_PROJECT_TOO_LARGE,
        /** The {@code ARGOCD_BUSY} constant. */
        ARGOCD_BUSY,
        /** The {@code ARGOCD_INVALID} constant. */
        ARGOCD_INVALID,
        /** The {@code ARGOCD_PRECONDITION} constant. */
        ARGOCD_PRECONDITION,
        /** The {@code ARGOCD_APP_NOT_IN_ENVIRONMENT} constant. */
        ARGOCD_APP_NOT_IN_ENVIRONMENT,
        /** The {@code ARGOCD_APP_READ_ONLY} constant. */
        ARGOCD_APP_READ_ONLY,
        /** The {@code ARGOCD_APP_GENERATED} constant. */
        ARGOCD_APP_GENERATED,
        /** The {@code ARGOCD_REVISION_LOCKED} constant. */
        ARGOCD_REVISION_LOCKED,
        /** The {@code ARGOCD_OPEN_RECORDS} constant. */
        ARGOCD_OPEN_RECORDS,
        /** The {@code ARGOCD_URL_REFUSED} constant. */
        ARGOCD_URL_REFUSED,
        /** The {@code ARGOCD_TOKEN_REQUIRED} constant. */
        ARGOCD_TOKEN_REQUIRED,
        /** The {@code ARGOCD_VERSION_UNSUPPORTED} constant. */
        ARGOCD_VERSION_UNSUPPORTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What class of failure hit a catalog.
 *
 * <p>Carried separately from the message so the console can enrich the ones it has something to say
 * about (a trust failure earns the Data Dock's attached CA bundles) without parsing engine text
 * back out of a string, and so the UI can tell "this connector is misconfigured" from "this
 * connector is slow".
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CatalogFailureKind implements ToQueryParam {
    /** The value {@code "certificate_trust"}. */
    public static final CatalogFailureKind CERTIFICATE_TRUST =
            new CatalogFailureKind("certificate_trust", Value.CERTIFICATE_TRUST);

    /** The value {@code "timeout"}. */
    public static final CatalogFailureKind TIMEOUT =
            new CatalogFailureKind("timeout", Value.TIMEOUT);

    /** The value {@code "other"}. */
    public static final CatalogFailureKind OTHER = new CatalogFailureKind("other", Value.OTHER);

    private static final Map<String, CatalogFailureKind> constants =
            Map.ofEntries(
                    Map.entry("certificate_trust", CERTIFICATE_TRUST),
                    Map.entry("timeout", TIMEOUT),
                    Map.entry("other", OTHER));

    private final String value;
    private final Value variant;

    private CatalogFailureKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CatalogFailureKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CatalogFailureKind of(String value) {
        CatalogFailureKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CatalogFailureKind(value, Value._UNKNOWN);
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
                    "unknown CatalogFailureKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CatalogFailureKind
                && Objects.equals(value, ((CatalogFailureKind) o).value);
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
        /** The {@code CERTIFICATE_TRUST} constant. */
        CERTIFICATE_TRUST,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CERTIFICATE_TRUST} constant. */
        CERTIFICATE_TRUST,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

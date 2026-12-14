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
public final class CrawlStateKind implements ToQueryParam {
    /** The value {@code "not_requested"}. */
    public static final CrawlStateKind NOT_REQUESTED =
            new CrawlStateKind("not_requested", Value.NOT_REQUESTED);

    /** The value {@code "requested"}. */
    public static final CrawlStateKind REQUESTED = new CrawlStateKind("requested", Value.REQUESTED);

    /** The value {@code "captured"}. */
    public static final CrawlStateKind CAPTURED = new CrawlStateKind("captured", Value.CAPTURED);

    /** The value {@code "failed"}. */
    public static final CrawlStateKind FAILED = new CrawlStateKind("failed", Value.FAILED);

    private static final Map<String, CrawlStateKind> constants =
            Map.ofEntries(
                    Map.entry("not_requested", NOT_REQUESTED),
                    Map.entry("requested", REQUESTED),
                    Map.entry("captured", CAPTURED),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private CrawlStateKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CrawlStateKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CrawlStateKind of(String value) {
        CrawlStateKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CrawlStateKind(value, Value._UNKNOWN);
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
                    "unknown CrawlStateKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CrawlStateKind && Objects.equals(value, ((CrawlStateKind) o).value);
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
        /** The {@code NOT_REQUESTED} constant. */
        NOT_REQUESTED,
        /** The {@code REQUESTED} constant. */
        REQUESTED,
        /** The {@code CAPTURED} constant. */
        CAPTURED,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_REQUESTED} constant. */
        NOT_REQUESTED,
        /** The {@code REQUESTED} constant. */
        REQUESTED,
        /** The {@code CAPTURED} constant. */
        CAPTURED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Predefined resource tiers for container apps.
 *
 * <p>A tier sells ONE number — `entitlement_cpu_millis`, what the customer buys and is billed for
 * (ADR-0012 `requests × replicas`... except since #3628 the *billed* request is no longer the
 * *scheduled* request: see below). `request`/`limit`/`bonus` are all DERIVED from it via
 * [`CaasTierConfig`]'s ratios, never a hand-written per-tier pair:
 *
 * <p>```text vCPU sold = what the customer picks -&gt; quota, invoice request = reserved_ratio of
 * sold -&gt; scheduler, density limit = max(limit_ratio * sold, limit_floor_millis) -&gt; ceiling,
 * burst given away ```
 *
 * <p>The ratios are PLATFORM configuration ([`CaasTierConfig`]), not code — they were measured on
 * one cluster (chimera / `hyperfluid.cloud`) and must not silently apply to every deployment this
 * image ships to. Every method below that derives request/limit/bonus takes the deployment's
 * `CaasTierConfig` explicitly rather than reading a hardcoded constant.
 *
 * <p>Memory limits are always equal to memory requests — RAM does not get the ceiling's gift (it is
 * incompressible; granting headroom above the reservation would make the pod evictable under
 * pressure).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ResourceTier implements ToQueryParam {
    /** The value {@code "nano"}. */
    public static final ResourceTier NANO = new ResourceTier("nano", Value.NANO);

    /** The value {@code "micro"}. */
    public static final ResourceTier MICRO = new ResourceTier("micro", Value.MICRO);

    /** The value {@code "small"}. */
    public static final ResourceTier SMALL = new ResourceTier("small", Value.SMALL);

    /** The value {@code "medium"}. */
    public static final ResourceTier MEDIUM = new ResourceTier("medium", Value.MEDIUM);

    /** The value {@code "large"}. */
    public static final ResourceTier LARGE = new ResourceTier("large", Value.LARGE);

    /** The value {@code "xlarge"}. */
    public static final ResourceTier XLARGE = new ResourceTier("xlarge", Value.XLARGE);

    /** The value {@code "2xlarge"}. */
    public static final ResourceTier VALUE_2XLARGE =
            new ResourceTier("2xlarge", Value.VALUE_2XLARGE);

    /** The value {@code "4xlarge"}. */
    public static final ResourceTier VALUE_4XLARGE =
            new ResourceTier("4xlarge", Value.VALUE_4XLARGE);

    private static final Map<String, ResourceTier> constants =
            Map.ofEntries(
                    Map.entry("nano", NANO),
                    Map.entry("micro", MICRO),
                    Map.entry("small", SMALL),
                    Map.entry("medium", MEDIUM),
                    Map.entry("large", LARGE),
                    Map.entry("xlarge", XLARGE),
                    Map.entry("2xlarge", VALUE_2XLARGE),
                    Map.entry("4xlarge", VALUE_4XLARGE));

    private final String value;
    private final Value variant;

    private ResourceTier(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ResourceTier holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ResourceTier of(String value) {
        ResourceTier constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ResourceTier(value, Value._UNKNOWN);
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
                    "unknown ResourceTier: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ResourceTier && Objects.equals(value, ((ResourceTier) o).value);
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
        /** The {@code NANO} constant. */
        NANO,
        /** The {@code MICRO} constant. */
        MICRO,
        /** The {@code SMALL} constant. */
        SMALL,
        /** The {@code MEDIUM} constant. */
        MEDIUM,
        /** The {@code LARGE} constant. */
        LARGE,
        /** The {@code XLARGE} constant. */
        XLARGE,
        /** The {@code VALUE_2XLARGE} constant. */
        VALUE_2XLARGE,
        /** The {@code VALUE_4XLARGE} constant. */
        VALUE_4XLARGE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NANO} constant. */
        NANO,
        /** The {@code MICRO} constant. */
        MICRO,
        /** The {@code SMALL} constant. */
        SMALL,
        /** The {@code MEDIUM} constant. */
        MEDIUM,
        /** The {@code LARGE} constant. */
        LARGE,
        /** The {@code XLARGE} constant. */
        XLARGE,
        /** The {@code VALUE_2XLARGE} constant. */
        VALUE_2XLARGE,
        /** The {@code VALUE_4XLARGE} constant. */
        VALUE_4XLARGE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

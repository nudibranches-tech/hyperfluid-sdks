// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The level that answered.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ResolutionSource implements ToQueryParam {
    /** The value {@code "Explicit"}. */
    public static final ResolutionSource EXPLICIT =
            new ResolutionSource("Explicit", Value.EXPLICIT);

    /** The value {@code "HarborDefault"}. */
    public static final ResolutionSource HARBOR_DEFAULT =
            new ResolutionSource("HarborDefault", Value.HARBOR_DEFAULT);

    /** The value {@code "OrganizationDefault"}. */
    public static final ResolutionSource ORGANIZATION_DEFAULT =
            new ResolutionSource("OrganizationDefault", Value.ORGANIZATION_DEFAULT);

    /** The value {@code "PlatformDefault"}. */
    public static final ResolutionSource PLATFORM_DEFAULT =
            new ResolutionSource("PlatformDefault", Value.PLATFORM_DEFAULT);

    /** The value {@code "HelmFallback"}. */
    public static final ResolutionSource HELM_FALLBACK =
            new ResolutionSource("HelmFallback", Value.HELM_FALLBACK);

    /** The value {@code "ClusterDefault"}. */
    public static final ResolutionSource CLUSTER_DEFAULT =
            new ResolutionSource("ClusterDefault", Value.CLUSTER_DEFAULT);

    private static final Map<String, ResolutionSource> constants =
            Map.ofEntries(
                    Map.entry("Explicit", EXPLICIT),
                    Map.entry("HarborDefault", HARBOR_DEFAULT),
                    Map.entry("OrganizationDefault", ORGANIZATION_DEFAULT),
                    Map.entry("PlatformDefault", PLATFORM_DEFAULT),
                    Map.entry("HelmFallback", HELM_FALLBACK),
                    Map.entry("ClusterDefault", CLUSTER_DEFAULT));

    private final String value;
    private final Value variant;

    private ResolutionSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ResolutionSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ResolutionSource of(String value) {
        ResolutionSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ResolutionSource(value, Value._UNKNOWN);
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
                    "unknown ResolutionSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ResolutionSource && Objects.equals(value, ((ResolutionSource) o).value);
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
        /** The {@code EXPLICIT} constant. */
        EXPLICIT,
        /** The {@code HARBOR_DEFAULT} constant. */
        HARBOR_DEFAULT,
        /** The {@code ORGANIZATION_DEFAULT} constant. */
        ORGANIZATION_DEFAULT,
        /** The {@code PLATFORM_DEFAULT} constant. */
        PLATFORM_DEFAULT,
        /** The {@code HELM_FALLBACK} constant. */
        HELM_FALLBACK,
        /** The {@code CLUSTER_DEFAULT} constant. */
        CLUSTER_DEFAULT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EXPLICIT} constant. */
        EXPLICIT,
        /** The {@code HARBOR_DEFAULT} constant. */
        HARBOR_DEFAULT,
        /** The {@code ORGANIZATION_DEFAULT} constant. */
        ORGANIZATION_DEFAULT,
        /** The {@code PLATFORM_DEFAULT} constant. */
        PLATFORM_DEFAULT,
        /** The {@code HELM_FALLBACK} constant. */
        HELM_FALLBACK,
        /** The {@code CLUSTER_DEFAULT} constant. */
        CLUSTER_DEFAULT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

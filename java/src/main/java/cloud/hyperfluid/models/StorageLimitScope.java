// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The level a cell sits at.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class StorageLimitScope implements ToQueryParam {
    /** The value {@code "backend"}. */
    public static final StorageLimitScope BACKEND = new StorageLimitScope("backend", Value.BACKEND);

    /** The value {@code "product"}. */
    public static final StorageLimitScope PRODUCT = new StorageLimitScope("product", Value.PRODUCT);

    /** The value {@code "backend_product"}. */
    public static final StorageLimitScope BACKEND_PRODUCT =
            new StorageLimitScope("backend_product", Value.BACKEND_PRODUCT);

    /** The value {@code "max_volume_gb"}. */
    public static final StorageLimitScope MAX_VOLUME_GB =
            new StorageLimitScope("max_volume_gb", Value.MAX_VOLUME_GB);

    /** The value {@code "max_volumes"}. */
    public static final StorageLimitScope MAX_VOLUMES =
            new StorageLimitScope("max_volumes", Value.MAX_VOLUMES);

    /** The value {@code "total"}. */
    public static final StorageLimitScope TOTAL = new StorageLimitScope("total", Value.TOTAL);

    private static final Map<String, StorageLimitScope> constants =
            Map.ofEntries(
                    Map.entry("backend", BACKEND),
                    Map.entry("product", PRODUCT),
                    Map.entry("backend_product", BACKEND_PRODUCT),
                    Map.entry("max_volume_gb", MAX_VOLUME_GB),
                    Map.entry("max_volumes", MAX_VOLUMES),
                    Map.entry("total", TOTAL));

    private final String value;
    private final Value variant;

    private StorageLimitScope(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown StorageLimitScope holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static StorageLimitScope of(String value) {
        StorageLimitScope constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new StorageLimitScope(value, Value._UNKNOWN);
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
                    "unknown StorageLimitScope: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof StorageLimitScope
                && Objects.equals(value, ((StorageLimitScope) o).value);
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
        /** The {@code BACKEND} constant. */
        BACKEND,
        /** The {@code PRODUCT} constant. */
        PRODUCT,
        /** The {@code BACKEND_PRODUCT} constant. */
        BACKEND_PRODUCT,
        /** The {@code MAX_VOLUME_GB} constant. */
        MAX_VOLUME_GB,
        /** The {@code MAX_VOLUMES} constant. */
        MAX_VOLUMES,
        /** The {@code TOTAL} constant. */
        TOTAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BACKEND} constant. */
        BACKEND,
        /** The {@code PRODUCT} constant. */
        PRODUCT,
        /** The {@code BACKEND_PRODUCT} constant. */
        BACKEND_PRODUCT,
        /** The {@code MAX_VOLUME_GB} constant. */
        MAX_VOLUME_GB,
        /** The {@code MAX_VOLUMES} constant. */
        MAX_VOLUMES,
        /** The {@code TOTAL} constant. */
        TOTAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

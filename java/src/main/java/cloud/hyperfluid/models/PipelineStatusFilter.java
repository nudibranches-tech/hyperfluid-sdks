// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Server-side status filter for <code>GET .../pipelines</code>, over the <code>suspended</code>
 * column (persisted from the CRD — see the <code>pipelines.suspended</code> migration).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PipelineStatusFilter implements ToQueryParam {
    /** The value {@code "active"}. */
    public static final PipelineStatusFilter ACTIVE =
            new PipelineStatusFilter("active", Value.ACTIVE);

    /** The value {@code "suspended"}. */
    public static final PipelineStatusFilter SUSPENDED =
            new PipelineStatusFilter("suspended", Value.SUSPENDED);

    /** The value {@code "all"}. */
    public static final PipelineStatusFilter ALL = new PipelineStatusFilter("all", Value.ALL);

    private static final Map<String, PipelineStatusFilter> constants =
            Map.ofEntries(
                    Map.entry("active", ACTIVE),
                    Map.entry("suspended", SUSPENDED),
                    Map.entry("all", ALL));

    private final String value;
    private final Value variant;

    private PipelineStatusFilter(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PipelineStatusFilter holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PipelineStatusFilter of(String value) {
        PipelineStatusFilter constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PipelineStatusFilter(value, Value._UNKNOWN);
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
                    "unknown PipelineStatusFilter: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PipelineStatusFilter
                && Objects.equals(value, ((PipelineStatusFilter) o).value);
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
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code ALL} constant. */
        ALL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code ALL} constant. */
        ALL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

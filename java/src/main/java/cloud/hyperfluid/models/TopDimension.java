// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Grouping dimension for <code>GET .../bifrost/top</code> (ADR-0022). <code>Tier</code> is NOT a
 * LogsQL grouping field — Bifrost events carry no <code>sensitivity_tier</code> (classification
 * lives in Console/Vauban, not Bifrost). The inbound handler serves it by running the <code>Table
 * </code> grouping and joining each table's tier from <code>table_classifications_service</code> at
 * read time (see <code>handlers::monitoring::bifrost::get_bifrost_top</code>), which is why the
 * domain-level [<code>super::ports::BifrostConsumptionService::top</code>] method takes the
 * narrower [<code>TopGroupBy</code>] instead of this wire enum.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TopDimension implements ToQueryParam {
    /** The value {@code "table"}. */
    public static final TopDimension TABLE = new TopDimension("table", Value.TABLE);

    /** The value {@code "principal"}. */
    public static final TopDimension PRINCIPAL = new TopDimension("principal", Value.PRINCIPAL);

    /** The value {@code "protocol"}. */
    public static final TopDimension PROTOCOL = new TopDimension("protocol", Value.PROTOCOL);

    /** The value {@code "tier"}. */
    public static final TopDimension TIER = new TopDimension("tier", Value.TIER);

    private static final Map<String, TopDimension> constants =
            Map.ofEntries(
                    Map.entry("table", TABLE),
                    Map.entry("principal", PRINCIPAL),
                    Map.entry("protocol", PROTOCOL),
                    Map.entry("tier", TIER));

    private final String value;
    private final Value variant;

    private TopDimension(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TopDimension holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TopDimension of(String value) {
        TopDimension constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TopDimension(value, Value._UNKNOWN);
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
                    "unknown TopDimension: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TopDimension && Objects.equals(value, ((TopDimension) o).value);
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
        /** The {@code TABLE} constant. */
        TABLE,
        /** The {@code PRINCIPAL} constant. */
        PRINCIPAL,
        /** The {@code PROTOCOL} constant. */
        PROTOCOL,
        /** The {@code TIER} constant. */
        TIER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TABLE} constant. */
        TABLE,
        /** The {@code PRINCIPAL} constant. */
        PRINCIPAL,
        /** The {@code PROTOCOL} constant. */
        PROTOCOL,
        /** The {@code TIER} constant. */
        TIER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * One reason a permission is risky. A permission carries zero or more; none means an ordinary
 * action.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RiskTag implements ToQueryParam {
    /** The value {@code "reads_data"}. */
    public static final RiskTag READS_DATA = new RiskTag("reads_data", Value.READS_DATA);

    /** The value {@code "reads_secrets"}. */
    public static final RiskTag READS_SECRETS = new RiskTag("reads_secrets", Value.READS_SECRETS);

    /** The value {@code "deletes"}. */
    public static final RiskTag DELETES = new RiskTag("deletes", Value.DELETES);

    /** The value {@code "owner_level"}. */
    public static final RiskTag OWNER_LEVEL = new RiskTag("owner_level", Value.OWNER_LEVEL);

    /** The value {@code "billable"}. */
    public static final RiskTag BILLABLE = new RiskTag("billable", Value.BILLABLE);

    /** The value {@code "mints_durable"}. */
    public static final RiskTag MINTS_DURABLE = new RiskTag("mints_durable", Value.MINTS_DURABLE);

    /** The value {@code "changes_access"}. */
    public static final RiskTag CHANGES_ACCESS =
            new RiskTag("changes_access", Value.CHANGES_ACCESS);

    private static final Map<String, RiskTag> constants =
            Map.ofEntries(
                    Map.entry("reads_data", READS_DATA),
                    Map.entry("reads_secrets", READS_SECRETS),
                    Map.entry("deletes", DELETES),
                    Map.entry("owner_level", OWNER_LEVEL),
                    Map.entry("billable", BILLABLE),
                    Map.entry("mints_durable", MINTS_DURABLE),
                    Map.entry("changes_access", CHANGES_ACCESS));

    private final String value;
    private final Value variant;

    private RiskTag(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RiskTag holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RiskTag of(String value) {
        RiskTag constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RiskTag(value, Value._UNKNOWN);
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
            throw new cloud.hyperfluid.exceptions.InvalidDataException("unknown RiskTag: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RiskTag && Objects.equals(value, ((RiskTag) o).value);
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
        /** The {@code READS_DATA} constant. */
        READS_DATA,
        /** The {@code READS_SECRETS} constant. */
        READS_SECRETS,
        /** The {@code DELETES} constant. */
        DELETES,
        /** The {@code OWNER_LEVEL} constant. */
        OWNER_LEVEL,
        /** The {@code BILLABLE} constant. */
        BILLABLE,
        /** The {@code MINTS_DURABLE} constant. */
        MINTS_DURABLE,
        /** The {@code CHANGES_ACCESS} constant. */
        CHANGES_ACCESS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READS_DATA} constant. */
        READS_DATA,
        /** The {@code READS_SECRETS} constant. */
        READS_SECRETS,
        /** The {@code DELETES} constant. */
        DELETES,
        /** The {@code OWNER_LEVEL} constant. */
        OWNER_LEVEL,
        /** The {@code BILLABLE} constant. */
        BILLABLE,
        /** The {@code MINTS_DURABLE} constant. */
        MINTS_DURABLE,
        /** The {@code CHANGES_ACCESS} constant. */
        CHANGES_ACCESS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

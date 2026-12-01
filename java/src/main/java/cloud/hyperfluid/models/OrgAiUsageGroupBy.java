// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What an organization's usage is split on.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OrgAiUsageGroupBy implements ToQueryParam {
    /** The value {@code "model"}. */
    public static final OrgAiUsageGroupBy MODEL = new OrgAiUsageGroupBy("model", Value.MODEL);

    /** The value {@code "principal"}. */
    public static final OrgAiUsageGroupBy PRINCIPAL =
            new OrgAiUsageGroupBy("principal", Value.PRINCIPAL);

    private static final Map<String, OrgAiUsageGroupBy> constants =
            Map.ofEntries(Map.entry("model", MODEL), Map.entry("principal", PRINCIPAL));

    private final String value;
    private final Value variant;

    private OrgAiUsageGroupBy(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OrgAiUsageGroupBy holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OrgAiUsageGroupBy of(String value) {
        OrgAiUsageGroupBy constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OrgAiUsageGroupBy(value, Value._UNKNOWN);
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
                    "unknown OrgAiUsageGroupBy: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OrgAiUsageGroupBy
                && Objects.equals(value, ((OrgAiUsageGroupBy) o).value);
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
        /** The {@code MODEL} constant. */
        MODEL,
        /** The {@code PRINCIPAL} constant. */
        PRINCIPAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MODEL} constant. */
        MODEL,
        /** The {@code PRINCIPAL} constant. */
        PRINCIPAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

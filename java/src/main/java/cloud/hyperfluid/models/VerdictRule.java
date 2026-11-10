// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The detector that produced a verdict. The wire names are the <code>rule</code> column and what
 * OPA reports in <code>agent_verdicts[&lt;subject&gt;].rule</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VerdictRule implements ToQueryParam {
    /** The value {@code "looping_agent"}. */
    public static final VerdictRule LOOPING_AGENT =
            new VerdictRule("looping_agent", Value.LOOPING_AGENT);

    /** The value {@code "catalogue_sweep"}. */
    public static final VerdictRule CATALOGUE_SWEEP =
            new VerdictRule("catalogue_sweep", Value.CATALOGUE_SWEEP);

    private static final Map<String, VerdictRule> constants =
            Map.ofEntries(
                    Map.entry("looping_agent", LOOPING_AGENT),
                    Map.entry("catalogue_sweep", CATALOGUE_SWEEP));

    private final String value;
    private final Value variant;

    private VerdictRule(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VerdictRule holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VerdictRule of(String value) {
        VerdictRule constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VerdictRule(value, Value._UNKNOWN);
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
                    "unknown VerdictRule: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VerdictRule && Objects.equals(value, ((VerdictRule) o).value);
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
        /** The {@code LOOPING_AGENT} constant. */
        LOOPING_AGENT,
        /** The {@code CATALOGUE_SWEEP} constant. */
        CATALOGUE_SWEEP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code LOOPING_AGENT} constant. */
        LOOPING_AGENT,
        /** The {@code CATALOGUE_SWEEP} constant. */
        CATALOGUE_SWEEP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

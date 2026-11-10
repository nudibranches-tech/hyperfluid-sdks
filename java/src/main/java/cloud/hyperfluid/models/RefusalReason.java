// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why the dock's policy refuses a request.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RefusalReason implements ToQueryParam {
    /** The value {@code "grant"}. */
    public static final RefusalReason GRANT = new RefusalReason("grant", Value.GRANT);

    /** The value {@code "read_only"}. */
    public static final RefusalReason READ_ONLY = new RefusalReason("read_only", Value.READ_ONLY);

    /** The value {@code "exposure"}. */
    public static final RefusalReason EXPOSURE = new RefusalReason("exposure", Value.EXPOSURE);

    /** The value {@code "sensitivity"}. */
    public static final RefusalReason SENSITIVITY =
            new RefusalReason("sensitivity", Value.SENSITIVITY);

    /** The value {@code "labels"}. */
    public static final RefusalReason LABELS = new RefusalReason("labels", Value.LABELS);

    /** The value {@code "office_hours"}. */
    public static final RefusalReason OFFICE_HOURS =
            new RefusalReason("office_hours", Value.OFFICE_HOURS);

    /** The value {@code "impersonation"}. */
    public static final RefusalReason IMPERSONATION =
            new RefusalReason("impersonation", Value.IMPERSONATION);

    /** The value {@code "maintenance"}. */
    public static final RefusalReason MAINTENANCE =
            new RefusalReason("maintenance", Value.MAINTENANCE);

    /** The value {@code "agent_scope"}. */
    public static final RefusalReason AGENT_SCOPE =
            new RefusalReason("agent_scope", Value.AGENT_SCOPE);

    /** The value {@code "agent_verdict"}. */
    public static final RefusalReason AGENT_VERDICT =
            new RefusalReason("agent_verdict", Value.AGENT_VERDICT);

    private static final Map<String, RefusalReason> constants =
            Map.ofEntries(
                    Map.entry("grant", GRANT),
                    Map.entry("read_only", READ_ONLY),
                    Map.entry("exposure", EXPOSURE),
                    Map.entry("sensitivity", SENSITIVITY),
                    Map.entry("labels", LABELS),
                    Map.entry("office_hours", OFFICE_HOURS),
                    Map.entry("impersonation", IMPERSONATION),
                    Map.entry("maintenance", MAINTENANCE),
                    Map.entry("agent_scope", AGENT_SCOPE),
                    Map.entry("agent_verdict", AGENT_VERDICT));

    private final String value;
    private final Value variant;

    private RefusalReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RefusalReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RefusalReason of(String value) {
        RefusalReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RefusalReason(value, Value._UNKNOWN);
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
                    "unknown RefusalReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RefusalReason && Objects.equals(value, ((RefusalReason) o).value);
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
        /** The {@code GRANT} constant. */
        GRANT,
        /** The {@code READ_ONLY} constant. */
        READ_ONLY,
        /** The {@code EXPOSURE} constant. */
        EXPOSURE,
        /** The {@code SENSITIVITY} constant. */
        SENSITIVITY,
        /** The {@code LABELS} constant. */
        LABELS,
        /** The {@code OFFICE_HOURS} constant. */
        OFFICE_HOURS,
        /** The {@code IMPERSONATION} constant. */
        IMPERSONATION,
        /** The {@code MAINTENANCE} constant. */
        MAINTENANCE,
        /** The {@code AGENT_SCOPE} constant. */
        AGENT_SCOPE,
        /** The {@code AGENT_VERDICT} constant. */
        AGENT_VERDICT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code GRANT} constant. */
        GRANT,
        /** The {@code READ_ONLY} constant. */
        READ_ONLY,
        /** The {@code EXPOSURE} constant. */
        EXPOSURE,
        /** The {@code SENSITIVITY} constant. */
        SENSITIVITY,
        /** The {@code LABELS} constant. */
        LABELS,
        /** The {@code OFFICE_HOURS} constant. */
        OFFICE_HOURS,
        /** The {@code IMPERSONATION} constant. */
        IMPERSONATION,
        /** The {@code MAINTENANCE} constant. */
        MAINTENANCE,
        /** The {@code AGENT_SCOPE} constant. */
        AGENT_SCOPE,
        /** The {@code AGENT_VERDICT} constant. */
        AGENT_VERDICT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

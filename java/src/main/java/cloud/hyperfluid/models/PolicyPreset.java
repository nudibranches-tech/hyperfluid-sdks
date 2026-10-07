// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A named, one-click permission policy. <code>Default</code> mirrors the workstation's provisioned
 * policy (write-class → ask, read-class → allow); <code>AllowAll</code> is the live equivalent of
 * <code>WS_OPENCODE_AUTOAPPROVE</code> (skip every prompt); <code>ReadOnly</code> denies all
 * write-class tools while keeping reads silent. <code>Custom</code> is reported (never sent) when
 * the live per-tool policy matches none of the presets.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PolicyPreset implements ToQueryParam {
    /** The value {@code "default"}. */
    public static final PolicyPreset DEFAULT = new PolicyPreset("default", Value.DEFAULT);

    /** The value {@code "allow_all"}. */
    public static final PolicyPreset ALLOW_ALL = new PolicyPreset("allow_all", Value.ALLOW_ALL);

    /** The value {@code "read_only"}. */
    public static final PolicyPreset READ_ONLY = new PolicyPreset("read_only", Value.READ_ONLY);

    /** The value {@code "custom"}. */
    public static final PolicyPreset CUSTOM = new PolicyPreset("custom", Value.CUSTOM);

    private static final Map<String, PolicyPreset> constants =
            Map.ofEntries(
                    Map.entry("default", DEFAULT),
                    Map.entry("allow_all", ALLOW_ALL),
                    Map.entry("read_only", READ_ONLY),
                    Map.entry("custom", CUSTOM));

    private final String value;
    private final Value variant;

    private PolicyPreset(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PolicyPreset holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PolicyPreset of(String value) {
        PolicyPreset constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PolicyPreset(value, Value._UNKNOWN);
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
                    "unknown PolicyPreset: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PolicyPreset && Objects.equals(value, ((PolicyPreset) o).value);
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
        /** The {@code DEFAULT} constant. */
        DEFAULT,
        /** The {@code ALLOW_ALL} constant. */
        ALLOW_ALL,
        /** The {@code READ_ONLY} constant. */
        READ_ONLY,
        /** The {@code CUSTOM} constant. */
        CUSTOM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DEFAULT} constant. */
        DEFAULT,
        /** The {@code ALLOW_ALL} constant. */
        ALLOW_ALL,
        /** The {@code READ_ONLY} constant. */
        READ_ONLY,
        /** The {@code CUSTOM} constant. */
        CUSTOM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

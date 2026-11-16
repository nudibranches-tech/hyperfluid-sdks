// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class ScmRepoAccess implements ToQueryParam {
    /** The value {@code "push"}. */
    public static final ScmRepoAccess PUSH = new ScmRepoAccess("push", Value.PUSH);

    /** The value {@code "read"}. */
    public static final ScmRepoAccess READ = new ScmRepoAccess("read", Value.READ);

    /** The value {@code "none"}. */
    public static final ScmRepoAccess NONE = new ScmRepoAccess("none", Value.NONE);

    /** The value {@code "unknown"}. */
    public static final ScmRepoAccess UNKNOWN = new ScmRepoAccess("unknown", Value.UNKNOWN);

    private static final Map<String, ScmRepoAccess> constants =
            Map.ofEntries(
                    Map.entry("push", PUSH),
                    Map.entry("read", READ),
                    Map.entry("none", NONE),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private ScmRepoAccess(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ScmRepoAccess holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ScmRepoAccess of(String value) {
        ScmRepoAccess constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ScmRepoAccess(value, Value._UNKNOWN);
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
                    "unknown ScmRepoAccess: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ScmRepoAccess && Objects.equals(value, ((ScmRepoAccess) o).value);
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
        /** The {@code PUSH} constant. */
        PUSH,
        /** The {@code READ} constant. */
        READ,
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PUSH} constant. */
        PUSH,
        /** The {@code READ} constant. */
        READ,
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

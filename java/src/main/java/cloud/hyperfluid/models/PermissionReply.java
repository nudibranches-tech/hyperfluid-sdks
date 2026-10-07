// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How the user answered an opencode permission prompt. Mirrors opencode's reply endpoint contract:
 * <code>once</code> allows this single invocation, <code>always</code> allows future invocations of
 * the same action, <code>reject</code> denies it. Invalid values are rejected at deserialize time
 * so the BFF never forwards garbage.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PermissionReply implements ToQueryParam {
    /** The value {@code "once"}. */
    public static final PermissionReply ONCE = new PermissionReply("once", Value.ONCE);

    /** The value {@code "always"}. */
    public static final PermissionReply ALWAYS = new PermissionReply("always", Value.ALWAYS);

    /** The value {@code "reject"}. */
    public static final PermissionReply REJECT = new PermissionReply("reject", Value.REJECT);

    private static final Map<String, PermissionReply> constants =
            Map.ofEntries(
                    Map.entry("once", ONCE),
                    Map.entry("always", ALWAYS),
                    Map.entry("reject", REJECT));

    private final String value;
    private final Value variant;

    private PermissionReply(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PermissionReply holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PermissionReply of(String value) {
        PermissionReply constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PermissionReply(value, Value._UNKNOWN);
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
                    "unknown PermissionReply: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PermissionReply && Objects.equals(value, ((PermissionReply) o).value);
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
        /** The {@code ONCE} constant. */
        ONCE,
        /** The {@code ALWAYS} constant. */
        ALWAYS,
        /** The {@code REJECT} constant. */
        REJECT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ONCE} constant. */
        ONCE,
        /** The {@code ALWAYS} constant. */
        ALWAYS,
        /** The {@code REJECT} constant. */
        REJECT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

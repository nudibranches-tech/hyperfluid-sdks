// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether a discovered target is a GitHub organization or a user account.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class GithubConnectionTargetKind implements ToQueryParam {
    /** The value {@code "organization"}. */
    public static final GithubConnectionTargetKind ORGANIZATION =
            new GithubConnectionTargetKind("organization", Value.ORGANIZATION);

    /** The value {@code "user"}. */
    public static final GithubConnectionTargetKind USER =
            new GithubConnectionTargetKind("user", Value.USER);

    private static final Map<String, GithubConnectionTargetKind> constants =
            Map.ofEntries(Map.entry("organization", ORGANIZATION), Map.entry("user", USER));

    private final String value;
    private final Value variant;

    private GithubConnectionTargetKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown GithubConnectionTargetKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static GithubConnectionTargetKind of(String value) {
        GithubConnectionTargetKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new GithubConnectionTargetKind(value, Value._UNKNOWN);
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
                    "unknown GithubConnectionTargetKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof GithubConnectionTargetKind
                && Objects.equals(value, ((GithubConnectionTargetKind) o).value);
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
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** The {@code USER} constant. */
        USER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** The {@code USER} constant. */
        USER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

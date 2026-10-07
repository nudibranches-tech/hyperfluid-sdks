// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How the pool's <code>CiliumNetworkPolicy</code> treats egress the built-in preset and the
 * allow-list do not cover.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class GithubRunnerEgressModeDto implements ToQueryParam {
    /** The value {@code "allowlist"}. */
    public static final GithubRunnerEgressModeDto ALLOWLIST =
            new GithubRunnerEgressModeDto("allowlist", Value.ALLOWLIST);

    /** The value {@code "unrestricted"}. */
    public static final GithubRunnerEgressModeDto UNRESTRICTED =
            new GithubRunnerEgressModeDto("unrestricted", Value.UNRESTRICTED);

    private static final Map<String, GithubRunnerEgressModeDto> constants =
            Map.ofEntries(
                    Map.entry("allowlist", ALLOWLIST), Map.entry("unrestricted", UNRESTRICTED));

    private final String value;
    private final Value variant;

    private GithubRunnerEgressModeDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown GithubRunnerEgressModeDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static GithubRunnerEgressModeDto of(String value) {
        GithubRunnerEgressModeDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new GithubRunnerEgressModeDto(value, Value._UNKNOWN);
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
                    "unknown GithubRunnerEgressModeDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof GithubRunnerEgressModeDto
                && Objects.equals(value, ((GithubRunnerEgressModeDto) o).value);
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
        /** The {@code ALLOWLIST} constant. */
        ALLOWLIST,
        /** The {@code UNRESTRICTED} constant. */
        UNRESTRICTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALLOWLIST} constant. */
        ALLOWLIST,
        /** The {@code UNRESTRICTED} constant. */
        UNRESTRICTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

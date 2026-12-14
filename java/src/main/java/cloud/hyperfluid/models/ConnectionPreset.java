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
public final class ConnectionPreset implements ToQueryParam {
    /** The value {@code "Google"}. */
    public static final ConnectionPreset GOOGLE = new ConnectionPreset("Google", Value.GOOGLE);

    /** The value {@code "Microsoft"}. */
    public static final ConnectionPreset MICROSOFT =
            new ConnectionPreset("Microsoft", Value.MICROSOFT);

    /** The value {@code "Apple"}. */
    public static final ConnectionPreset APPLE = new ConnectionPreset("Apple", Value.APPLE);

    /** The value {@code "GitHub"}. */
    public static final ConnectionPreset GIT_HUB = new ConnectionPreset("GitHub", Value.GIT_HUB);

    /** The value {@code "HyperfluidOrganization"}. */
    public static final ConnectionPreset HYPERFLUID_ORGANIZATION =
            new ConnectionPreset("HyperfluidOrganization", Value.HYPERFLUID_ORGANIZATION);

    /** The value {@code "Oidc"}. */
    public static final ConnectionPreset OIDC = new ConnectionPreset("Oidc", Value.OIDC);

    private static final Map<String, ConnectionPreset> constants =
            Map.ofEntries(
                    Map.entry("Google", GOOGLE),
                    Map.entry("Microsoft", MICROSOFT),
                    Map.entry("Apple", APPLE),
                    Map.entry("GitHub", GIT_HUB),
                    Map.entry("HyperfluidOrganization", HYPERFLUID_ORGANIZATION),
                    Map.entry("Oidc", OIDC));

    private final String value;
    private final Value variant;

    private ConnectionPreset(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ConnectionPreset holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ConnectionPreset of(String value) {
        ConnectionPreset constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ConnectionPreset(value, Value._UNKNOWN);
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
                    "unknown ConnectionPreset: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ConnectionPreset && Objects.equals(value, ((ConnectionPreset) o).value);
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
        /** The {@code GOOGLE} constant. */
        GOOGLE,
        /** The {@code MICROSOFT} constant. */
        MICROSOFT,
        /** The {@code APPLE} constant. */
        APPLE,
        /** The {@code GIT_HUB} constant. */
        GIT_HUB,
        /** The {@code HYPERFLUID_ORGANIZATION} constant. */
        HYPERFLUID_ORGANIZATION,
        /** The {@code OIDC} constant. */
        OIDC
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code GOOGLE} constant. */
        GOOGLE,
        /** The {@code MICROSOFT} constant. */
        MICROSOFT,
        /** The {@code APPLE} constant. */
        APPLE,
        /** The {@code GIT_HUB} constant. */
        GIT_HUB,
        /** The {@code HYPERFLUID_ORGANIZATION} constant. */
        HYPERFLUID_ORGANIZATION,
        /** The {@code OIDC} constant. */
        OIDC,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

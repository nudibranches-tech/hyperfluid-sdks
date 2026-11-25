// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Delivery kinds, all delivered end to end. The webhook kinds share one transport (an HTTPS POST to
 * a capability URL) and differ only in payload shape, so they differ here only by the hosts their
 * URL must be on.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ChannelKind implements ToQueryParam {
    /** The value {@code "email"}. */
    public static final ChannelKind EMAIL = new ChannelKind("email", Value.EMAIL);

    /** The value {@code "slack_webhook"}. */
    public static final ChannelKind SLACK_WEBHOOK =
            new ChannelKind("slack_webhook", Value.SLACK_WEBHOOK);

    /** The value {@code "discord_webhook"}. */
    public static final ChannelKind DISCORD_WEBHOOK =
            new ChannelKind("discord_webhook", Value.DISCORD_WEBHOOK);

    /** The value {@code "teams_webhook"}. */
    public static final ChannelKind TEAMS_WEBHOOK =
            new ChannelKind("teams_webhook", Value.TEAMS_WEBHOOK);

    /** The value {@code "matrix"}. */
    public static final ChannelKind MATRIX = new ChannelKind("matrix", Value.MATRIX);

    private static final Map<String, ChannelKind> constants =
            Map.ofEntries(
                    Map.entry("email", EMAIL),
                    Map.entry("slack_webhook", SLACK_WEBHOOK),
                    Map.entry("discord_webhook", DISCORD_WEBHOOK),
                    Map.entry("teams_webhook", TEAMS_WEBHOOK),
                    Map.entry("matrix", MATRIX));

    private final String value;
    private final Value variant;

    private ChannelKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ChannelKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ChannelKind of(String value) {
        ChannelKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ChannelKind(value, Value._UNKNOWN);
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
                    "unknown ChannelKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ChannelKind && Objects.equals(value, ((ChannelKind) o).value);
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
        /** The {@code EMAIL} constant. */
        EMAIL,
        /** The {@code SLACK_WEBHOOK} constant. */
        SLACK_WEBHOOK,
        /** The {@code DISCORD_WEBHOOK} constant. */
        DISCORD_WEBHOOK,
        /** The {@code TEAMS_WEBHOOK} constant. */
        TEAMS_WEBHOOK,
        /** The {@code MATRIX} constant. */
        MATRIX
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EMAIL} constant. */
        EMAIL,
        /** The {@code SLACK_WEBHOOK} constant. */
        SLACK_WEBHOOK,
        /** The {@code DISCORD_WEBHOOK} constant. */
        DISCORD_WEBHOOK,
        /** The {@code TEAMS_WEBHOOK} constant. */
        TEAMS_WEBHOOK,
        /** The {@code MATRIX} constant. */
        MATRIX,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

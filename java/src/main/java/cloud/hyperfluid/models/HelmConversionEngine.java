// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Who converts (plan README, V6). <code>openCode</code> is the opencode v2 runner with an
 * OpenRouter key behind the key proxy. <code>local</code> is reserved: the console and the operator
 * both refuse it (<code>engine_not_available</code>). <code>claudeCode</code> (the Claude Code CLI)
 * is retired with the <code>ws-base/default</code> image (ADR-0074, #6032). It is read and never
 * written: a request naming it is refused, and a CR an earlier release created still parses, so the
 * controller keeps watching it and fails it at its next reconcile. It is in no schema, the CRD's
 * and the API's alike.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class HelmConversionEngine implements ToQueryParam {
    /** The value {@code "openCode"}. */
    public static final HelmConversionEngine OPEN_CODE =
            new HelmConversionEngine("openCode", Value.OPEN_CODE);

    /** The value {@code "local"}. */
    public static final HelmConversionEngine LOCAL = new HelmConversionEngine("local", Value.LOCAL);

    private static final Map<String, HelmConversionEngine> constants =
            Map.ofEntries(Map.entry("openCode", OPEN_CODE), Map.entry("local", LOCAL));

    private final String value;
    private final Value variant;

    private HelmConversionEngine(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown HelmConversionEngine holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static HelmConversionEngine of(String value) {
        HelmConversionEngine constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new HelmConversionEngine(value, Value._UNKNOWN);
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
                    "unknown HelmConversionEngine: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof HelmConversionEngine
                && Objects.equals(value, ((HelmConversionEngine) o).value);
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
        /** The {@code OPEN_CODE} constant. */
        OPEN_CODE,
        /** The {@code LOCAL} constant. */
        LOCAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OPEN_CODE} constant. */
        OPEN_CODE,
        /** The {@code LOCAL} constant. */
        LOCAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

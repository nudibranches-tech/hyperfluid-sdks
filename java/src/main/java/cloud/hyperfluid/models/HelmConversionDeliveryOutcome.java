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
public final class HelmConversionDeliveryOutcome implements ToQueryParam {
    /** The value {@code "opened"}. */
    public static final HelmConversionDeliveryOutcome OPENED =
            new HelmConversionDeliveryOutcome("opened", Value.OPENED);

    /** The value {@code "existing"}. */
    public static final HelmConversionDeliveryOutcome EXISTING =
            new HelmConversionDeliveryOutcome("existing", Value.EXISTING);

    /** The value {@code "skipped"}. */
    public static final HelmConversionDeliveryOutcome SKIPPED =
            new HelmConversionDeliveryOutcome("skipped", Value.SKIPPED);

    /** The value {@code "failed"}. */
    public static final HelmConversionDeliveryOutcome FAILED =
            new HelmConversionDeliveryOutcome("failed", Value.FAILED);

    private static final Map<String, HelmConversionDeliveryOutcome> constants =
            Map.ofEntries(
                    Map.entry("opened", OPENED),
                    Map.entry("existing", EXISTING),
                    Map.entry("skipped", SKIPPED),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private HelmConversionDeliveryOutcome(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown HelmConversionDeliveryOutcome holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static HelmConversionDeliveryOutcome of(String value) {
        HelmConversionDeliveryOutcome constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new HelmConversionDeliveryOutcome(value, Value._UNKNOWN);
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
                    "unknown HelmConversionDeliveryOutcome: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof HelmConversionDeliveryOutcome
                && Objects.equals(value, ((HelmConversionDeliveryOutcome) o).value);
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
        /** The {@code OPENED} constant. */
        OPENED,
        /** The {@code EXISTING} constant. */
        EXISTING,
        /** The {@code SKIPPED} constant. */
        SKIPPED,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OPENED} constant. */
        OPENED,
        /** The {@code EXISTING} constant. */
        EXISTING,
        /** The {@code SKIPPED} constant. */
        SKIPPED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

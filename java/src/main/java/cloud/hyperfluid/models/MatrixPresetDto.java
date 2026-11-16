// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * <code>tchap</code> (hosts derived from the MXID; decrypted messages stay in the cluster unless
 * <code>allow_external_inference</code>) or <code>generic</code> (any homeserver: <code>
 * homeserver_url</code> and an allowlist are required).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class MatrixPresetDto implements ToQueryParam {
    /** The value {@code "tchap"}. */
    public static final MatrixPresetDto TCHAP = new MatrixPresetDto("tchap", Value.TCHAP);

    /** The value {@code "generic"}. */
    public static final MatrixPresetDto GENERIC = new MatrixPresetDto("generic", Value.GENERIC);

    private static final Map<String, MatrixPresetDto> constants =
            Map.ofEntries(Map.entry("tchap", TCHAP), Map.entry("generic", GENERIC));

    private final String value;
    private final Value variant;

    private MatrixPresetDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown MatrixPresetDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static MatrixPresetDto of(String value) {
        MatrixPresetDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new MatrixPresetDto(value, Value._UNKNOWN);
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
                    "unknown MatrixPresetDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MatrixPresetDto && Objects.equals(value, ((MatrixPresetDto) o).value);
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
        /** The {@code TCHAP} constant. */
        TCHAP,
        /** The {@code GENERIC} constant. */
        GENERIC
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TCHAP} constant. */
        TCHAP,
        /** The {@code GENERIC} constant. */
        GENERIC,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether a schema / table was declared via a Hyperfluid CRD (<code>TrinoSchema</code>, <code>
 * TrinoTable</code>) or materialized ad-hoc through Trino DDL.
 *
 * <p>Lives here (domain layer) rather than in the HTTP DTO layer because both domain models and
 * HTTP responses carry this label.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ResourceSource implements ToQueryParam {
    /** The value {@code "crd"}. */
    public static final ResourceSource CRD = new ResourceSource("crd", Value.CRD);

    /** The value {@code "adhoc"}. */
    public static final ResourceSource ADHOC = new ResourceSource("adhoc", Value.ADHOC);

    private static final Map<String, ResourceSource> constants =
            Map.ofEntries(Map.entry("crd", CRD), Map.entry("adhoc", ADHOC));

    private final String value;
    private final Value variant;

    private ResourceSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ResourceSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ResourceSource of(String value) {
        ResourceSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ResourceSource(value, Value._UNKNOWN);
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
                    "unknown ResourceSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ResourceSource && Objects.equals(value, ((ResourceSource) o).value);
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
        /** The {@code CRD} constant. */
        CRD,
        /** The {@code ADHOC} constant. */
        ADHOC
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CRD} constant. */
        CRD,
        /** The {@code ADHOC} constant. */
        ADHOC,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

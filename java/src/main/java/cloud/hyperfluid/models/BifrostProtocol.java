// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Bifrost protocol path (ADR-0022 event contract <code>protocol</code> field).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BifrostProtocol implements ToQueryParam {
    /** The value {@code "pgwire"}. */
    public static final BifrostProtocol PGWIRE = new BifrostProtocol("pgwire", Value.PGWIRE);

    /** The value {@code "sql"}. */
    public static final BifrostProtocol SQL = new BifrostProtocol("sql", Value.SQL);

    /** The value {@code "graphql"}. */
    public static final BifrostProtocol GRAPHQL = new BifrostProtocol("graphql", Value.GRAPHQL);

    /** The value {@code "openapi"}. */
    public static final BifrostProtocol OPENAPI = new BifrostProtocol("openapi", Value.OPENAPI);

    /** The value {@code "vector"}. */
    public static final BifrostProtocol VECTOR = new BifrostProtocol("vector", Value.VECTOR);

    /** The value {@code "fts"}. */
    public static final BifrostProtocol FTS = new BifrostProtocol("fts", Value.FTS);

    private static final Map<String, BifrostProtocol> constants =
            Map.ofEntries(
                    Map.entry("pgwire", PGWIRE),
                    Map.entry("sql", SQL),
                    Map.entry("graphql", GRAPHQL),
                    Map.entry("openapi", OPENAPI),
                    Map.entry("vector", VECTOR),
                    Map.entry("fts", FTS));

    private final String value;
    private final Value variant;

    private BifrostProtocol(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BifrostProtocol holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BifrostProtocol of(String value) {
        BifrostProtocol constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BifrostProtocol(value, Value._UNKNOWN);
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
                    "unknown BifrostProtocol: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BifrostProtocol && Objects.equals(value, ((BifrostProtocol) o).value);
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
        /** The {@code PGWIRE} constant. */
        PGWIRE,
        /** The {@code SQL} constant. */
        SQL,
        /** The {@code GRAPHQL} constant. */
        GRAPHQL,
        /** The {@code OPENAPI} constant. */
        OPENAPI,
        /** The {@code VECTOR} constant. */
        VECTOR,
        /** The {@code FTS} constant. */
        FTS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PGWIRE} constant. */
        PGWIRE,
        /** The {@code SQL} constant. */
        SQL,
        /** The {@code GRAPHQL} constant. */
        GRAPHQL,
        /** The {@code OPENAPI} constant. */
        OPENAPI,
        /** The {@code VECTOR} constant. */
        VECTOR,
        /** The {@code FTS} constant. */
        FTS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

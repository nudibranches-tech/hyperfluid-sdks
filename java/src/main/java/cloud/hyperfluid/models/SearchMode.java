// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How to interpret the free-text <code>search</code> term (logs explorer).
 *
 * <p>- <code>Text</code> (default): a case-insensitive SUBSTRING match. The term is RE2-escaped so
 * every metacharacter is literal — <code>health</code> matches <code>GET /healthz</code>, <code>a.b
 * </code> matches only a literal <code>a.b</code>. - <code>Regex</code>: the term is a
 * user-authored RE2 pattern, validated to compile before it is embedded. Still forced
 * case-insensitive (a power user can override with an inline <code>(?-i)</code>).
 *
 * <p>Both modes render to the same <code>~"(?i)…"</code> LogsQL regex filter on <code>_msg</code>;
 * the only difference is whether the term is escaped (Text) or passed through (Regex). The term is
 * always wrapped in a length-capped, quote/backslash escaped LogsQL string — never raw query
 * syntax.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SearchMode implements ToQueryParam {
    /** The value {@code "text"}. */
    public static final SearchMode TEXT = new SearchMode("text", Value.TEXT);

    /** The value {@code "regex"}. */
    public static final SearchMode REGEX = new SearchMode("regex", Value.REGEX);

    private static final Map<String, SearchMode> constants =
            Map.ofEntries(Map.entry("text", TEXT), Map.entry("regex", REGEX));

    private final String value;
    private final Value variant;

    private SearchMode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SearchMode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SearchMode of(String value) {
        SearchMode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SearchMode(value, Value._UNKNOWN);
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
                    "unknown SearchMode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SearchMode && Objects.equals(value, ((SearchMode) o).value);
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
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code REGEX} constant. */
        REGEX
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code REGEX} constant. */
        REGEX,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

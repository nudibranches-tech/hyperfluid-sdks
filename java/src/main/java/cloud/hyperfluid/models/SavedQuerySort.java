// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of the saved-queries list. A closed vocabulary rather than a free-text column
 * name: the repository maps each variant to a fixed <code>ORDER BY</code> fragment, so caller input
 * never reaches the SQL string.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SavedQuerySort implements ToQueryParam {
    /** The value {@code "next_run"}. */
    public static final SavedQuerySort NEXT_RUN = new SavedQuerySort("next_run", Value.NEXT_RUN);

    /** The value {@code "last_run"}. */
    public static final SavedQuerySort LAST_RUN = new SavedQuerySort("last_run", Value.LAST_RUN);

    /** The value {@code "title"}. */
    public static final SavedQuerySort TITLE = new SavedQuerySort("title", Value.TITLE);

    /** The value {@code "failures"}. */
    public static final SavedQuerySort FAILURES = new SavedQuerySort("failures", Value.FAILURES);

    /** The value {@code "updated_at"}. */
    public static final SavedQuerySort UPDATED_AT =
            new SavedQuerySort("updated_at", Value.UPDATED_AT);

    private static final Map<String, SavedQuerySort> constants =
            Map.ofEntries(
                    Map.entry("next_run", NEXT_RUN),
                    Map.entry("last_run", LAST_RUN),
                    Map.entry("title", TITLE),
                    Map.entry("failures", FAILURES),
                    Map.entry("updated_at", UPDATED_AT));

    private final String value;
    private final Value variant;

    private SavedQuerySort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SavedQuerySort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SavedQuerySort of(String value) {
        SavedQuerySort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SavedQuerySort(value, Value._UNKNOWN);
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
                    "unknown SavedQuerySort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SavedQuerySort && Objects.equals(value, ((SavedQuerySort) o).value);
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
        /** The {@code NEXT_RUN} constant. */
        NEXT_RUN,
        /** The {@code LAST_RUN} constant. */
        LAST_RUN,
        /** The {@code TITLE} constant. */
        TITLE,
        /** The {@code FAILURES} constant. */
        FAILURES,
        /** The {@code UPDATED_AT} constant. */
        UPDATED_AT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NEXT_RUN} constant. */
        NEXT_RUN,
        /** The {@code LAST_RUN} constant. */
        LAST_RUN,
        /** The {@code TITLE} constant. */
        TITLE,
        /** The {@code FAILURES} constant. */
        FAILURES,
        /** The {@code UPDATED_AT} constant. */
        UPDATED_AT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

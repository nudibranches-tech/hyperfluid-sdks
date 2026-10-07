// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The kinds of trouble a layout measurement can reveal.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TableHealthFindingKind implements ToQueryParam {
    /** The value {@code "small_files"}. */
    public static final TableHealthFindingKind SMALL_FILES =
            new TableHealthFindingKind("small_files", Value.SMALL_FILES);

    /** The value {@code "delete_debt"}. */
    public static final TableHealthFindingKind DELETE_DEBT =
            new TableHealthFindingKind("delete_debt", Value.DELETE_DEBT);

    /** The value {@code "history_bloat"}. */
    public static final TableHealthFindingKind HISTORY_BLOAT =
            new TableHealthFindingKind("history_bloat", Value.HISTORY_BLOAT);

    private static final Map<String, TableHealthFindingKind> constants =
            Map.ofEntries(
                    Map.entry("small_files", SMALL_FILES),
                    Map.entry("delete_debt", DELETE_DEBT),
                    Map.entry("history_bloat", HISTORY_BLOAT));

    private final String value;
    private final Value variant;

    private TableHealthFindingKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TableHealthFindingKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TableHealthFindingKind of(String value) {
        TableHealthFindingKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TableHealthFindingKind(value, Value._UNKNOWN);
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
                    "unknown TableHealthFindingKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TableHealthFindingKind
                && Objects.equals(value, ((TableHealthFindingKind) o).value);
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
        /** The {@code SMALL_FILES} constant. */
        SMALL_FILES,
        /** The {@code DELETE_DEBT} constant. */
        DELETE_DEBT,
        /** The {@code HISTORY_BLOAT} constant. */
        HISTORY_BLOAT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SMALL_FILES} constant. */
        SMALL_FILES,
        /** The {@code DELETE_DEBT} constant. */
        DELETE_DEBT,
        /** The {@code HISTORY_BLOAT} constant. */
        HISTORY_BLOAT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a rewrite does to the tags it names.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TagRewriteAction implements ToQueryParam {
    /** The value {@code "rename"}. */
    public static final TagRewriteAction RENAME = new TagRewriteAction("rename", Value.RENAME);

    /** The value {@code "merge"}. */
    public static final TagRewriteAction MERGE = new TagRewriteAction("merge", Value.MERGE);

    /** The value {@code "delete"}. */
    public static final TagRewriteAction DELETE = new TagRewriteAction("delete", Value.DELETE);

    private static final Map<String, TagRewriteAction> constants =
            Map.ofEntries(
                    Map.entry("rename", RENAME),
                    Map.entry("merge", MERGE),
                    Map.entry("delete", DELETE));

    private final String value;
    private final Value variant;

    private TagRewriteAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TagRewriteAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TagRewriteAction of(String value) {
        TagRewriteAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TagRewriteAction(value, Value._UNKNOWN);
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
                    "unknown TagRewriteAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TagRewriteAction && Objects.equals(value, ((TagRewriteAction) o).value);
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
        /** The {@code RENAME} constant. */
        RENAME,
        /** The {@code MERGE} constant. */
        MERGE,
        /** The {@code DELETE} constant. */
        DELETE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RENAME} constant. */
        RENAME,
        /** The {@code MERGE} constant. */
        MERGE,
        /** The {@code DELETE} constant. */
        DELETE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

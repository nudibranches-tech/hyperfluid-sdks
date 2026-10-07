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
public final class AtlasStatus implements ToQueryParam {
    /** The value {@code "draft"}. */
    public static final AtlasStatus DRAFT = new AtlasStatus("draft", Value.DRAFT);

    /** The value {@code "published"}. */
    public static final AtlasStatus PUBLISHED = new AtlasStatus("published", Value.PUBLISHED);

    /** The value {@code "in_progress"}. */
    public static final AtlasStatus IN_PROGRESS = new AtlasStatus("in_progress", Value.IN_PROGRESS);

    /** The value {@code "completed"}. */
    public static final AtlasStatus COMPLETED = new AtlasStatus("completed", Value.COMPLETED);

    private static final Map<String, AtlasStatus> constants =
            Map.ofEntries(
                    Map.entry("draft", DRAFT),
                    Map.entry("published", PUBLISHED),
                    Map.entry("in_progress", IN_PROGRESS),
                    Map.entry("completed", COMPLETED));

    private final String value;
    private final Value variant;

    private AtlasStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AtlasStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AtlasStatus of(String value) {
        AtlasStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AtlasStatus(value, Value._UNKNOWN);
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
                    "unknown AtlasStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AtlasStatus && Objects.equals(value, ((AtlasStatus) o).value);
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
        /** The {@code DRAFT} constant. */
        DRAFT,
        /** The {@code PUBLISHED} constant. */
        PUBLISHED,
        /** The {@code IN_PROGRESS} constant. */
        IN_PROGRESS,
        /** The {@code COMPLETED} constant. */
        COMPLETED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DRAFT} constant. */
        DRAFT,
        /** The {@code PUBLISHED} constant. */
        PUBLISHED,
        /** The {@code IN_PROGRESS} constant. */
        IN_PROGRESS,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

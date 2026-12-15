// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a Task is for.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TaskKind implements ToQueryParam {
    /** The value {@code "implement"}. */
    public static final TaskKind IMPLEMENT = new TaskKind("implement", Value.IMPLEMENT);

    /** The value {@code "update_consumer"}. */
    public static final TaskKind UPDATE_CONSUMER =
            new TaskKind("update_consumer", Value.UPDATE_CONSUMER);

    /** The value {@code "migrate"}. */
    public static final TaskKind MIGRATE = new TaskKind("migrate", Value.MIGRATE);

    /** The value {@code "infra"}. */
    public static final TaskKind INFRA = new TaskKind("infra", Value.INFRA);

    /** The value {@code "review"}. */
    public static final TaskKind REVIEW = new TaskKind("review", Value.REVIEW);

    private static final Map<String, TaskKind> constants =
            Map.ofEntries(
                    Map.entry("implement", IMPLEMENT),
                    Map.entry("update_consumer", UPDATE_CONSUMER),
                    Map.entry("migrate", MIGRATE),
                    Map.entry("infra", INFRA),
                    Map.entry("review", REVIEW));

    private final String value;
    private final Value variant;

    private TaskKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TaskKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TaskKind of(String value) {
        TaskKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TaskKind(value, Value._UNKNOWN);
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
                    "unknown TaskKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TaskKind && Objects.equals(value, ((TaskKind) o).value);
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
        /** The {@code IMPLEMENT} constant. */
        IMPLEMENT,
        /** The {@code UPDATE_CONSUMER} constant. */
        UPDATE_CONSUMER,
        /** The {@code MIGRATE} constant. */
        MIGRATE,
        /** The {@code INFRA} constant. */
        INFRA,
        /** The {@code REVIEW} constant. */
        REVIEW
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code IMPLEMENT} constant. */
        IMPLEMENT,
        /** The {@code UPDATE_CONSUMER} constant. */
        UPDATE_CONSUMER,
        /** The {@code MIGRATE} constant. */
        MIGRATE,
        /** The {@code INFRA} constant. */
        INFRA,
        /** The {@code REVIEW} constant. */
        REVIEW,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

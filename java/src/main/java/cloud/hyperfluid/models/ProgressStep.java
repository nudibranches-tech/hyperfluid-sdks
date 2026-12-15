// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * One step of a long action, in the order the work takes them.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ProgressStep implements ToQueryParam {
    /** The value {@code "checking"}. */
    public static final ProgressStep CHECKING = new ProgressStep("checking", Value.CHECKING);

    /** The value {@code "team"}. */
    public static final ProgressStep TEAM = new ProgressStep("team", Value.TEAM);

    /** The value {@code "repository"}. */
    public static final ProgressStep REPOSITORY = new ProgressStep("repository", Value.REPOSITORY);

    /** The value {@code "starting_files"}. */
    public static final ProgressStep STARTING_FILES =
            new ProgressStep("starting_files", Value.STARTING_FILES);

    /** The value {@code "first_version"}. */
    public static final ProgressStep FIRST_VERSION =
            new ProgressStep("first_version", Value.FIRST_VERSION);

    /** The value {@code "plan"}. */
    public static final ProgressStep PLAN = new ProgressStep("plan", Value.PLAN);

    /** The value {@code "builder"}. */
    public static final ProgressStep BUILDER = new ProgressStep("builder", Value.BUILDER);

    private static final Map<String, ProgressStep> constants =
            Map.ofEntries(
                    Map.entry("checking", CHECKING),
                    Map.entry("team", TEAM),
                    Map.entry("repository", REPOSITORY),
                    Map.entry("starting_files", STARTING_FILES),
                    Map.entry("first_version", FIRST_VERSION),
                    Map.entry("plan", PLAN),
                    Map.entry("builder", BUILDER));

    private final String value;
    private final Value variant;

    private ProgressStep(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ProgressStep holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ProgressStep of(String value) {
        ProgressStep constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ProgressStep(value, Value._UNKNOWN);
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
                    "unknown ProgressStep: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ProgressStep && Objects.equals(value, ((ProgressStep) o).value);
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
        /** The {@code CHECKING} constant. */
        CHECKING,
        /** The {@code TEAM} constant. */
        TEAM,
        /** The {@code REPOSITORY} constant. */
        REPOSITORY,
        /** The {@code STARTING_FILES} constant. */
        STARTING_FILES,
        /** The {@code FIRST_VERSION} constant. */
        FIRST_VERSION,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code BUILDER} constant. */
        BUILDER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CHECKING} constant. */
        CHECKING,
        /** The {@code TEAM} constant. */
        TEAM,
        /** The {@code REPOSITORY} constant. */
        REPOSITORY,
        /** The {@code STARTING_FILES} constant. */
        STARTING_FILES,
        /** The {@code FIRST_VERSION} constant. */
        FIRST_VERSION,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code BUILDER} constant. */
        BUILDER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

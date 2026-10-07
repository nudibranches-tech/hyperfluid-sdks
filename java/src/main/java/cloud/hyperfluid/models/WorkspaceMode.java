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
public final class WorkspaceMode implements ToQueryParam {
    /** The value {@code "repository"}. */
    public static final WorkspaceMode REPOSITORY =
            new WorkspaceMode("repository", Value.REPOSITORY);

    /** The value {@code "new_worktree"}. */
    public static final WorkspaceMode NEW_WORKTREE =
            new WorkspaceMode("new_worktree", Value.NEW_WORKTREE);

    /** The value {@code "existing_worktree"}. */
    public static final WorkspaceMode EXISTING_WORKTREE =
            new WorkspaceMode("existing_worktree", Value.EXISTING_WORKTREE);

    /** The value {@code "branch"}. */
    public static final WorkspaceMode BRANCH = new WorkspaceMode("branch", Value.BRANCH);

    private static final Map<String, WorkspaceMode> constants =
            Map.ofEntries(
                    Map.entry("repository", REPOSITORY),
                    Map.entry("new_worktree", NEW_WORKTREE),
                    Map.entry("existing_worktree", EXISTING_WORKTREE),
                    Map.entry("branch", BRANCH));

    private final String value;
    private final Value variant;

    private WorkspaceMode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown WorkspaceMode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WorkspaceMode of(String value) {
        WorkspaceMode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new WorkspaceMode(value, Value._UNKNOWN);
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
                    "unknown WorkspaceMode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof WorkspaceMode && Objects.equals(value, ((WorkspaceMode) o).value);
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
        /** The {@code REPOSITORY} constant. */
        REPOSITORY,
        /** The {@code NEW_WORKTREE} constant. */
        NEW_WORKTREE,
        /** The {@code EXISTING_WORKTREE} constant. */
        EXISTING_WORKTREE,
        /** The {@code BRANCH} constant. */
        BRANCH
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REPOSITORY} constant. */
        REPOSITORY,
        /** The {@code NEW_WORKTREE} constant. */
        NEW_WORKTREE,
        /** The {@code EXISTING_WORKTREE} constant. */
        EXISTING_WORKTREE,
        /** The {@code BRANCH} constant. */
        BRANCH,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

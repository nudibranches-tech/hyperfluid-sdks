// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Role of a pod inside a Nextflow environment's task namespace (ADR-0050 §3), the value of the
 * <code>hyperfluid.nudibranches.tech/nextflow-role</code> pod label the operator (head, cleanup)
 * and the platform <code>k8s.pod</code> config (tasks) stamp. A closed enum mapped to a static
 * label value, so narrowing a Nextflow run's logs to one role adds no user text to the LogsQL
 * filter.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class NextflowPodRole implements ToQueryParam {
    /** The value {@code "head"}. */
    public static final NextflowPodRole HEAD = new NextflowPodRole("head", Value.HEAD);

    /** The value {@code "task"}. */
    public static final NextflowPodRole TASK = new NextflowPodRole("task", Value.TASK);

    /** The value {@code "cleanup"}. */
    public static final NextflowPodRole CLEANUP = new NextflowPodRole("cleanup", Value.CLEANUP);

    private static final Map<String, NextflowPodRole> constants =
            Map.ofEntries(
                    Map.entry("head", HEAD),
                    Map.entry("task", TASK),
                    Map.entry("cleanup", CLEANUP));

    private final String value;
    private final Value variant;

    private NextflowPodRole(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown NextflowPodRole holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static NextflowPodRole of(String value) {
        NextflowPodRole constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new NextflowPodRole(value, Value._UNKNOWN);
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
                    "unknown NextflowPodRole: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof NextflowPodRole && Objects.equals(value, ((NextflowPodRole) o).value);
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
        /** The {@code HEAD} constant. */
        HEAD,
        /** The {@code TASK} constant. */
        TASK,
        /** The {@code CLEANUP} constant. */
        CLEANUP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HEAD} constant. */
        HEAD,
        /** The {@code TASK} constant. */
        TASK,
        /** The {@code CLEANUP} constant. */
        CLEANUP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

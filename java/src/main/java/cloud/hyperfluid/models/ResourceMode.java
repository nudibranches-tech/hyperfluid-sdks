// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Governs what happens with the CPU rightsizing recommendation (#3635) computed for this app every
 * 6h from its measured p95 CPU usage.
 *
 * <p>This is a display/action policy read by the console — the operator never reads it, and it
 * changes nothing about what gets rendered into the Deployment. <code>workload.resources</code>
 * (request/limit/entitlement) remains the only spec the scheduler and the operator act on.
 *
 * <p>- <code>Manual</code> — the recommendation is measured (see <code>
 * container_app_rightsizing_recommendations</code>) but never surfaced. - <code>Advisory</code>
 * (default) — the console shows a banner with the measured value and, for an under-sized app, a
 * one-click path to the next tier; the customer decides whether to apply it. - <code>Managed</code>
 * — reserved for #3637 (the platform applies the recommendation automatically). Not implemented
 * yet: the console currently treats <code>Managed</code> the same as <code>Manual</code> (no
 * surface) rather than pretending to manage something no job acts on.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ResourceMode implements ToQueryParam {
    /** The value {@code "manual"}. */
    public static final ResourceMode MANUAL = new ResourceMode("manual", Value.MANUAL);

    /** The value {@code "advisory"}. */
    public static final ResourceMode ADVISORY = new ResourceMode("advisory", Value.ADVISORY);

    /** The value {@code "managed"}. */
    public static final ResourceMode MANAGED = new ResourceMode("managed", Value.MANAGED);

    private static final Map<String, ResourceMode> constants =
            Map.ofEntries(
                    Map.entry("manual", MANUAL),
                    Map.entry("advisory", ADVISORY),
                    Map.entry("managed", MANAGED));

    private final String value;
    private final Value variant;

    private ResourceMode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ResourceMode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ResourceMode of(String value) {
        ResourceMode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ResourceMode(value, Value._UNKNOWN);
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
                    "unknown ResourceMode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ResourceMode && Objects.equals(value, ((ResourceMode) o).value);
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
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code ADVISORY} constant. */
        ADVISORY,
        /** The {@code MANAGED} constant. */
        MANAGED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code ADVISORY} constant. */
        ADVISORY,
        /** The {@code MANAGED} constant. */
        MANAGED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

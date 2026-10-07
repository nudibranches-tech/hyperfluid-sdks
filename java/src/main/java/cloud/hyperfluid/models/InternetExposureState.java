// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a Data Dock's Trino stands between the exposure its spec asks for and the one the operator
 * has actually enforced.
 *
 * <p>The distinction is the whole point: the Trino strategy provisions a Keycloak service account,
 * writes to the secret store, calls the console API three times and applies the
 * OPA/coordinator/worker objects BEFORE it reaches the ingress-prune step, and the status is only
 * written once the whole pass succeeds — so a spec that says "private" can sit in front of a live
 * public Ingress indefinitely if any of that fails. A reader that only looks at the spec would
 * announce a security posture nobody has verified.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InternetExposureState implements ToQueryParam {
    /** The value {@code "exposed"}. */
    public static final InternetExposureState EXPOSED =
            new InternetExposureState("exposed", Value.EXPOSED);

    /** The value {@code "private"}. */
    public static final InternetExposureState PRIVATE =
            new InternetExposureState("private", Value.PRIVATE);

    /** The value {@code "publishing"}. */
    public static final InternetExposureState PUBLISHING =
            new InternetExposureState("publishing", Value.PUBLISHING);

    /** The value {@code "removing"}. */
    public static final InternetExposureState REMOVING =
            new InternetExposureState("removing", Value.REMOVING);

    private static final Map<String, InternetExposureState> constants =
            Map.ofEntries(
                    Map.entry("exposed", EXPOSED),
                    Map.entry("private", PRIVATE),
                    Map.entry("publishing", PUBLISHING),
                    Map.entry("removing", REMOVING));

    private final String value;
    private final Value variant;

    private InternetExposureState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InternetExposureState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InternetExposureState of(String value) {
        InternetExposureState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InternetExposureState(value, Value._UNKNOWN);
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
                    "unknown InternetExposureState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InternetExposureState
                && Objects.equals(value, ((InternetExposureState) o).value);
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
        /** The {@code EXPOSED} constant. */
        EXPOSED,
        /** The {@code PRIVATE} constant. */
        PRIVATE,
        /** The {@code PUBLISHING} constant. */
        PUBLISHING,
        /** The {@code REMOVING} constant. */
        REMOVING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EXPOSED} constant. */
        EXPOSED,
        /** The {@code PRIVATE} constant. */
        PRIVATE,
        /** The {@code PUBLISHING} constant. */
        PUBLISHING,
        /** The {@code REMOVING} constant. */
        REMOVING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

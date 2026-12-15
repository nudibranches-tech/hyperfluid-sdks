// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why an apply was sent back.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BounceCode implements ToQueryParam {
    /** The value {@code "code_conflict"}. */
    public static final BounceCode CODE_CONFLICT =
            new BounceCode("code_conflict", Value.CODE_CONFLICT);

    /** The value {@code "build_failed"}. */
    public static final BounceCode BUILD_FAILED =
            new BounceCode("build_failed", Value.BUILD_FAILED);

    /** The value {@code "checks_failed"}. */
    public static final BounceCode CHECKS_FAILED =
            new BounceCode("checks_failed", Value.CHECKS_FAILED);

    /** The value {@code "item_conflict"}. */
    public static final BounceCode ITEM_CONFLICT =
            new BounceCode("item_conflict", Value.ITEM_CONFLICT);

    /** The value {@code "approvals_moved"}. */
    public static final BounceCode APPROVALS_MOVED =
            new BounceCode("approvals_moved", Value.APPROVALS_MOVED);

    /** The value {@code "not_applicable"}. */
    public static final BounceCode NOT_APPLICABLE =
            new BounceCode("not_applicable", Value.NOT_APPLICABLE);

    private static final Map<String, BounceCode> constants =
            Map.ofEntries(
                    Map.entry("code_conflict", CODE_CONFLICT),
                    Map.entry("build_failed", BUILD_FAILED),
                    Map.entry("checks_failed", CHECKS_FAILED),
                    Map.entry("item_conflict", ITEM_CONFLICT),
                    Map.entry("approvals_moved", APPROVALS_MOVED),
                    Map.entry("not_applicable", NOT_APPLICABLE));

    private final String value;
    private final Value variant;

    private BounceCode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BounceCode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BounceCode of(String value) {
        BounceCode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BounceCode(value, Value._UNKNOWN);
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
                    "unknown BounceCode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BounceCode && Objects.equals(value, ((BounceCode) o).value);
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
        /** The {@code CODE_CONFLICT} constant. */
        CODE_CONFLICT,
        /** The {@code BUILD_FAILED} constant. */
        BUILD_FAILED,
        /** The {@code CHECKS_FAILED} constant. */
        CHECKS_FAILED,
        /** The {@code ITEM_CONFLICT} constant. */
        ITEM_CONFLICT,
        /** The {@code APPROVALS_MOVED} constant. */
        APPROVALS_MOVED,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CODE_CONFLICT} constant. */
        CODE_CONFLICT,
        /** The {@code BUILD_FAILED} constant. */
        BUILD_FAILED,
        /** The {@code CHECKS_FAILED} constant. */
        CHECKS_FAILED,
        /** The {@code ITEM_CONFLICT} constant. */
        ITEM_CONFLICT,
        /** The {@code APPROVALS_MOVED} constant. */
        APPROVALS_MOVED,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

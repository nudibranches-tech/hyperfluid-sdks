// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The kind of traffic an edge carries, computed on the nodes the caller sees, so it never reveals
 * what a hidden end is. Clients decode it tolerantly.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EdgeClass implements ToQueryParam {
    /** The value {@code "between_apps"}. */
    public static final EdgeClass BETWEEN_APPS = new EdgeClass("between_apps", Value.BETWEEN_APPS);

    /** The value {@code "public_entry"}. */
    public static final EdgeClass PUBLIC_ENTRY = new EdgeClass("public_entry", Value.PUBLIC_ENTRY);

    /** The value {@code "internet_egress"}. */
    public static final EdgeClass INTERNET_EGRESS =
            new EdgeClass("internet_egress", Value.INTERNET_EGRESS);

    /** The value {@code "platform"}. */
    public static final EdgeClass PLATFORM = new EdgeClass("platform", Value.PLATFORM);

    /** The value {@code "restricted"}. */
    public static final EdgeClass RESTRICTED = new EdgeClass("restricted", Value.RESTRICTED);

    private static final Map<String, EdgeClass> constants =
            Map.ofEntries(
                    Map.entry("between_apps", BETWEEN_APPS),
                    Map.entry("public_entry", PUBLIC_ENTRY),
                    Map.entry("internet_egress", INTERNET_EGRESS),
                    Map.entry("platform", PLATFORM),
                    Map.entry("restricted", RESTRICTED));

    private final String value;
    private final Value variant;

    private EdgeClass(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EdgeClass holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EdgeClass of(String value) {
        EdgeClass constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EdgeClass(value, Value._UNKNOWN);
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
                    "unknown EdgeClass: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EdgeClass && Objects.equals(value, ((EdgeClass) o).value);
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
        /** The {@code BETWEEN_APPS} constant. */
        BETWEEN_APPS,
        /** The {@code PUBLIC_ENTRY} constant. */
        PUBLIC_ENTRY,
        /** The {@code INTERNET_EGRESS} constant. */
        INTERNET_EGRESS,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code RESTRICTED} constant. */
        RESTRICTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BETWEEN_APPS} constant. */
        BETWEEN_APPS,
        /** The {@code PUBLIC_ENTRY} constant. */
        PUBLIC_ENTRY,
        /** The {@code INTERNET_EGRESS} constant. */
        INTERNET_EGRESS,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code RESTRICTED} constant. */
        RESTRICTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

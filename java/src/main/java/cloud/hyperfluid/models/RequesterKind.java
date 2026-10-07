// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Who is requesting a trial (public signup form). Stored as the matching lowercase/snake_case
 * string in <code>signup_requests.requester_kind</code> (see the table's CHECK constraint) — <code>
 * as_str</code>/<code>parse_str</code> are the single source of truth for that mapping.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RequesterKind implements ToQueryParam {
    /** The value {@code "personal"}. */
    public static final RequesterKind PERSONAL = new RequesterKind("personal", Value.PERSONAL);

    /** The value {@code "company"}. */
    public static final RequesterKind COMPANY = new RequesterKind("company", Value.COMPANY);

    /** The value {@code "public_institution"}. */
    public static final RequesterKind PUBLIC_INSTITUTION =
            new RequesterKind("public_institution", Value.PUBLIC_INSTITUTION);

    private static final Map<String, RequesterKind> constants =
            Map.ofEntries(
                    Map.entry("personal", PERSONAL),
                    Map.entry("company", COMPANY),
                    Map.entry("public_institution", PUBLIC_INSTITUTION));

    private final String value;
    private final Value variant;

    private RequesterKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RequesterKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RequesterKind of(String value) {
        RequesterKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RequesterKind(value, Value._UNKNOWN);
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
                    "unknown RequesterKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RequesterKind && Objects.equals(value, ((RequesterKind) o).value);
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
        /** The {@code PERSONAL} constant. */
        PERSONAL,
        /** The {@code COMPANY} constant. */
        COMPANY,
        /** The {@code PUBLIC_INSTITUTION} constant. */
        PUBLIC_INSTITUTION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PERSONAL} constant. */
        PERSONAL,
        /** The {@code COMPANY} constant. */
        COMPANY,
        /** The {@code PUBLIC_INSTITUTION} constant. */
        PUBLIC_INSTITUTION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

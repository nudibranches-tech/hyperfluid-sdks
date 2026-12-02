// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What happened to one document.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ManifestOutcome implements ToQueryParam {
    /** The value {@code "created"}. */
    public static final ManifestOutcome CREATED = new ManifestOutcome("created", Value.CREATED);

    /** The value {@code "exists"}. */
    public static final ManifestOutcome EXISTS = new ManifestOutcome("exists", Value.EXISTS);

    /** The value {@code "would_create"}. */
    public static final ManifestOutcome WOULD_CREATE =
            new ManifestOutcome("would_create", Value.WOULD_CREATE);

    /** The value {@code "refused"}. */
    public static final ManifestOutcome REFUSED = new ManifestOutcome("refused", Value.REFUSED);

    private static final Map<String, ManifestOutcome> constants =
            Map.ofEntries(
                    Map.entry("created", CREATED),
                    Map.entry("exists", EXISTS),
                    Map.entry("would_create", WOULD_CREATE),
                    Map.entry("refused", REFUSED));

    private final String value;
    private final Value variant;

    private ManifestOutcome(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ManifestOutcome holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ManifestOutcome of(String value) {
        ManifestOutcome constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ManifestOutcome(value, Value._UNKNOWN);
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
                    "unknown ManifestOutcome: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ManifestOutcome && Objects.equals(value, ((ManifestOutcome) o).value);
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
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code EXISTS} constant. */
        EXISTS,
        /** The {@code WOULD_CREATE} constant. */
        WOULD_CREATE,
        /** The {@code REFUSED} constant. */
        REFUSED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code EXISTS} constant. */
        EXISTS,
        /** The {@code WOULD_CREATE} constant. */
        WOULD_CREATE,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a proposal was read.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OriginSource implements ToQueryParam {
    /** The value {@code "file"}. */
    public static final OriginSource FILE = new OriginSource("file", Value.FILE);

    /** The value {@code "template"}. */
    public static final OriginSource TEMPLATE = new OriginSource("template", Value.TEMPLATE);

    /** The value {@code "access"}. */
    public static final OriginSource ACCESS = new OriginSource("access", Value.ACCESS);

    /** The value {@code "crawl"}. */
    public static final OriginSource CRAWL = new OriginSource("crawl", Value.CRAWL);

    /** The value {@code "assistant"}. */
    public static final OriginSource ASSISTANT = new OriginSource("assistant", Value.ASSISTANT);

    private static final Map<String, OriginSource> constants =
            Map.ofEntries(
                    Map.entry("file", FILE),
                    Map.entry("template", TEMPLATE),
                    Map.entry("access", ACCESS),
                    Map.entry("crawl", CRAWL),
                    Map.entry("assistant", ASSISTANT));

    private final String value;
    private final Value variant;

    private OriginSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OriginSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OriginSource of(String value) {
        OriginSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OriginSource(value, Value._UNKNOWN);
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
                    "unknown OriginSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OriginSource && Objects.equals(value, ((OriginSource) o).value);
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
        /** The {@code FILE} constant. */
        FILE,
        /** The {@code TEMPLATE} constant. */
        TEMPLATE,
        /** The {@code ACCESS} constant. */
        ACCESS,
        /** The {@code CRAWL} constant. */
        CRAWL,
        /** The {@code ASSISTANT} constant. */
        ASSISTANT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FILE} constant. */
        FILE,
        /** The {@code TEMPLATE} constant. */
        TEMPLATE,
        /** The {@code ACCESS} constant. */
        ACCESS,
        /** The {@code CRAWL} constant. */
        CRAWL,
        /** The {@code ASSISTANT} constant. */
        ASSISTANT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

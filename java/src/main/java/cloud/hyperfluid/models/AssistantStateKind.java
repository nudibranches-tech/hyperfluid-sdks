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
public final class AssistantStateKind implements ToQueryParam {
    /** The value {@code "not_asked"}. */
    public static final AssistantStateKind NOT_ASKED =
            new AssistantStateKind("not_asked", Value.NOT_ASKED);

    /** The value {@code "waiting_crawl"}. */
    public static final AssistantStateKind WAITING_CRAWL =
            new AssistantStateKind("waiting_crawl", Value.WAITING_CRAWL);

    /** The value {@code "reading"}. */
    public static final AssistantStateKind READING =
            new AssistantStateKind("reading", Value.READING);

    /** The value {@code "done"}. */
    public static final AssistantStateKind DONE = new AssistantStateKind("done", Value.DONE);

    /** The value {@code "failed"}. */
    public static final AssistantStateKind FAILED = new AssistantStateKind("failed", Value.FAILED);

    /** The value {@code "stopped"}. */
    public static final AssistantStateKind STOPPED =
            new AssistantStateKind("stopped", Value.STOPPED);

    private static final Map<String, AssistantStateKind> constants =
            Map.ofEntries(
                    Map.entry("not_asked", NOT_ASKED),
                    Map.entry("waiting_crawl", WAITING_CRAWL),
                    Map.entry("reading", READING),
                    Map.entry("done", DONE),
                    Map.entry("failed", FAILED),
                    Map.entry("stopped", STOPPED));

    private final String value;
    private final Value variant;

    private AssistantStateKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AssistantStateKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AssistantStateKind of(String value) {
        AssistantStateKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AssistantStateKind(value, Value._UNKNOWN);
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
                    "unknown AssistantStateKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AssistantStateKind
                && Objects.equals(value, ((AssistantStateKind) o).value);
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
        /** The {@code NOT_ASKED} constant. */
        NOT_ASKED,
        /** The {@code WAITING_CRAWL} constant. */
        WAITING_CRAWL,
        /** The {@code READING} constant. */
        READING,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code STOPPED} constant. */
        STOPPED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_ASKED} constant. */
        NOT_ASKED,
        /** The {@code WAITING_CRAWL} constant. */
        WAITING_CRAWL,
        /** The {@code READING} constant. */
        READING,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

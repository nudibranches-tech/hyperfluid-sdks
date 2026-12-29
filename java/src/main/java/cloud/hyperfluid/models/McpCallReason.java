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
public final class McpCallReason implements ToQueryParam {
    /** The value {@code "write_tools_off"}. */
    public static final McpCallReason WRITE_TOOLS_OFF =
            new McpCallReason("write_tools_off", Value.WRITE_TOOLS_OFF);

    /** The value {@code "needs_review"}. */
    public static final McpCallReason NEEDS_REVIEW =
            new McpCallReason("needs_review", Value.NEEDS_REVIEW);

    /** The value {@code "tool_not_approved"}. */
    public static final McpCallReason TOOL_NOT_APPROVED =
            new McpCallReason("tool_not_approved", Value.TOOL_NOT_APPROVED);

    /** The value {@code "tool_not_enabled"}. */
    public static final McpCallReason TOOL_NOT_ENABLED =
            new McpCallReason("tool_not_enabled", Value.TOOL_NOT_ENABLED);

    /** The value {@code "caller_not_allowed"}. */
    public static final McpCallReason CALLER_NOT_ALLOWED =
            new McpCallReason("caller_not_allowed", Value.CALLER_NOT_ALLOWED);

    /** The value {@code "certification_missing"}. */
    public static final McpCallReason CERTIFICATION_MISSING =
            new McpCallReason("certification_missing", Value.CERTIFICATION_MISSING);

    /** The value {@code "limit_reached"}. */
    public static final McpCallReason LIMIT_REACHED =
            new McpCallReason("limit_reached", Value.LIMIT_REACHED);

    /** The value {@code "arguments_too_large"}. */
    public static final McpCallReason ARGUMENTS_TOO_LARGE =
            new McpCallReason("arguments_too_large", Value.ARGUMENTS_TOO_LARGE);

    /** The value {@code "request_not_accepted"}. */
    public static final McpCallReason REQUEST_NOT_ACCEPTED =
            new McpCallReason("request_not_accepted", Value.REQUEST_NOT_ACCEPTED);

    /** The value {@code "data_tags_not_accepted"}. */
    public static final McpCallReason DATA_TAGS_NOT_ACCEPTED =
            new McpCallReason("data_tags_not_accepted", Value.DATA_TAGS_NOT_ACCEPTED);

    /** The value {@code "server_suspended"}. */
    public static final McpCallReason SERVER_SUSPENDED =
            new McpCallReason("server_suspended", Value.SERVER_SUSPENDED);

    /** The value {@code "server_not_ready"}. */
    public static final McpCallReason SERVER_NOT_READY =
            new McpCallReason("server_not_ready", Value.SERVER_NOT_READY);

    /** The value {@code "gateway_unavailable"}. */
    public static final McpCallReason GATEWAY_UNAVAILABLE =
            new McpCallReason("gateway_unavailable", Value.GATEWAY_UNAVAILABLE);

    /** The value {@code "gateway_stopped"}. */
    public static final McpCallReason GATEWAY_STOPPED =
            new McpCallReason("gateway_stopped", Value.GATEWAY_STOPPED);

    /** The value {@code "tool_error"}. */
    public static final McpCallReason TOOL_ERROR =
            new McpCallReason("tool_error", Value.TOOL_ERROR);

    /** The value {@code "server_error"}. */
    public static final McpCallReason SERVER_ERROR =
            new McpCallReason("server_error", Value.SERVER_ERROR);

    /** The value {@code "server_unreachable"}. */
    public static final McpCallReason SERVER_UNREACHABLE =
            new McpCallReason("server_unreachable", Value.SERVER_UNREACHABLE);

    /** The value {@code "connection_lost"}. */
    public static final McpCallReason CONNECTION_LOST =
            new McpCallReason("connection_lost", Value.CONNECTION_LOST);

    /** The value {@code "invalid_answer"}. */
    public static final McpCallReason INVALID_ANSWER =
            new McpCallReason("invalid_answer", Value.INVALID_ANSWER);

    /** The value {@code "result_too_large"}. */
    public static final McpCallReason RESULT_TOO_LARGE =
            new McpCallReason("result_too_large", Value.RESULT_TOO_LARGE);

    /** The value {@code "no_answer_in_time"}. */
    public static final McpCallReason NO_ANSWER_IN_TIME =
            new McpCallReason("no_answer_in_time", Value.NO_ANSWER_IN_TIME);

    /** The value {@code "caller_left"}. */
    public static final McpCallReason CALLER_LEFT =
            new McpCallReason("caller_left", Value.CALLER_LEFT);

    /** The value {@code "no_outcome_recorded"}. */
    public static final McpCallReason NO_OUTCOME_RECORDED =
            new McpCallReason("no_outcome_recorded", Value.NO_OUTCOME_RECORDED);

    /** The value {@code "other"}. */
    public static final McpCallReason OTHER = new McpCallReason("other", Value.OTHER);

    private static final Map<String, McpCallReason> constants =
            Map.ofEntries(
                    Map.entry("write_tools_off", WRITE_TOOLS_OFF),
                    Map.entry("needs_review", NEEDS_REVIEW),
                    Map.entry("tool_not_approved", TOOL_NOT_APPROVED),
                    Map.entry("tool_not_enabled", TOOL_NOT_ENABLED),
                    Map.entry("caller_not_allowed", CALLER_NOT_ALLOWED),
                    Map.entry("certification_missing", CERTIFICATION_MISSING),
                    Map.entry("limit_reached", LIMIT_REACHED),
                    Map.entry("arguments_too_large", ARGUMENTS_TOO_LARGE),
                    Map.entry("request_not_accepted", REQUEST_NOT_ACCEPTED),
                    Map.entry("data_tags_not_accepted", DATA_TAGS_NOT_ACCEPTED),
                    Map.entry("server_suspended", SERVER_SUSPENDED),
                    Map.entry("server_not_ready", SERVER_NOT_READY),
                    Map.entry("gateway_unavailable", GATEWAY_UNAVAILABLE),
                    Map.entry("gateway_stopped", GATEWAY_STOPPED),
                    Map.entry("tool_error", TOOL_ERROR),
                    Map.entry("server_error", SERVER_ERROR),
                    Map.entry("server_unreachable", SERVER_UNREACHABLE),
                    Map.entry("connection_lost", CONNECTION_LOST),
                    Map.entry("invalid_answer", INVALID_ANSWER),
                    Map.entry("result_too_large", RESULT_TOO_LARGE),
                    Map.entry("no_answer_in_time", NO_ANSWER_IN_TIME),
                    Map.entry("caller_left", CALLER_LEFT),
                    Map.entry("no_outcome_recorded", NO_OUTCOME_RECORDED),
                    Map.entry("other", OTHER));

    private final String value;
    private final Value variant;

    private McpCallReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown McpCallReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static McpCallReason of(String value) {
        McpCallReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new McpCallReason(value, Value._UNKNOWN);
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
                    "unknown McpCallReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof McpCallReason && Objects.equals(value, ((McpCallReason) o).value);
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
        /** The {@code WRITE_TOOLS_OFF} constant. */
        WRITE_TOOLS_OFF,
        /** The {@code NEEDS_REVIEW} constant. */
        NEEDS_REVIEW,
        /** The {@code TOOL_NOT_APPROVED} constant. */
        TOOL_NOT_APPROVED,
        /** The {@code TOOL_NOT_ENABLED} constant. */
        TOOL_NOT_ENABLED,
        /** The {@code CALLER_NOT_ALLOWED} constant. */
        CALLER_NOT_ALLOWED,
        /** The {@code CERTIFICATION_MISSING} constant. */
        CERTIFICATION_MISSING,
        /** The {@code LIMIT_REACHED} constant. */
        LIMIT_REACHED,
        /** The {@code ARGUMENTS_TOO_LARGE} constant. */
        ARGUMENTS_TOO_LARGE,
        /** The {@code REQUEST_NOT_ACCEPTED} constant. */
        REQUEST_NOT_ACCEPTED,
        /** The {@code DATA_TAGS_NOT_ACCEPTED} constant. */
        DATA_TAGS_NOT_ACCEPTED,
        /** The {@code SERVER_SUSPENDED} constant. */
        SERVER_SUSPENDED,
        /** The {@code SERVER_NOT_READY} constant. */
        SERVER_NOT_READY,
        /** The {@code GATEWAY_UNAVAILABLE} constant. */
        GATEWAY_UNAVAILABLE,
        /** The {@code GATEWAY_STOPPED} constant. */
        GATEWAY_STOPPED,
        /** The {@code TOOL_ERROR} constant. */
        TOOL_ERROR,
        /** The {@code SERVER_ERROR} constant. */
        SERVER_ERROR,
        /** The {@code SERVER_UNREACHABLE} constant. */
        SERVER_UNREACHABLE,
        /** The {@code CONNECTION_LOST} constant. */
        CONNECTION_LOST,
        /** The {@code INVALID_ANSWER} constant. */
        INVALID_ANSWER,
        /** The {@code RESULT_TOO_LARGE} constant. */
        RESULT_TOO_LARGE,
        /** The {@code NO_ANSWER_IN_TIME} constant. */
        NO_ANSWER_IN_TIME,
        /** The {@code CALLER_LEFT} constant. */
        CALLER_LEFT,
        /** The {@code NO_OUTCOME_RECORDED} constant. */
        NO_OUTCOME_RECORDED,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code WRITE_TOOLS_OFF} constant. */
        WRITE_TOOLS_OFF,
        /** The {@code NEEDS_REVIEW} constant. */
        NEEDS_REVIEW,
        /** The {@code TOOL_NOT_APPROVED} constant. */
        TOOL_NOT_APPROVED,
        /** The {@code TOOL_NOT_ENABLED} constant. */
        TOOL_NOT_ENABLED,
        /** The {@code CALLER_NOT_ALLOWED} constant. */
        CALLER_NOT_ALLOWED,
        /** The {@code CERTIFICATION_MISSING} constant. */
        CERTIFICATION_MISSING,
        /** The {@code LIMIT_REACHED} constant. */
        LIMIT_REACHED,
        /** The {@code ARGUMENTS_TOO_LARGE} constant. */
        ARGUMENTS_TOO_LARGE,
        /** The {@code REQUEST_NOT_ACCEPTED} constant. */
        REQUEST_NOT_ACCEPTED,
        /** The {@code DATA_TAGS_NOT_ACCEPTED} constant. */
        DATA_TAGS_NOT_ACCEPTED,
        /** The {@code SERVER_SUSPENDED} constant. */
        SERVER_SUSPENDED,
        /** The {@code SERVER_NOT_READY} constant. */
        SERVER_NOT_READY,
        /** The {@code GATEWAY_UNAVAILABLE} constant. */
        GATEWAY_UNAVAILABLE,
        /** The {@code GATEWAY_STOPPED} constant. */
        GATEWAY_STOPPED,
        /** The {@code TOOL_ERROR} constant. */
        TOOL_ERROR,
        /** The {@code SERVER_ERROR} constant. */
        SERVER_ERROR,
        /** The {@code SERVER_UNREACHABLE} constant. */
        SERVER_UNREACHABLE,
        /** The {@code CONNECTION_LOST} constant. */
        CONNECTION_LOST,
        /** The {@code INVALID_ANSWER} constant. */
        INVALID_ANSWER,
        /** The {@code RESULT_TOO_LARGE} constant. */
        RESULT_TOO_LARGE,
        /** The {@code NO_ANSWER_IN_TIME} constant. */
        NO_ANSWER_IN_TIME,
        /** The {@code CALLER_LEFT} constant. */
        CALLER_LEFT,
        /** The {@code NO_OUTCOME_RECORDED} constant. */
        NO_OUTCOME_RECORDED,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}

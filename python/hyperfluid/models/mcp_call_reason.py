# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpCallReason(StrEnum):
    """The values of `McpCallReason`; others are kept as received."""

    WRITE_TOOLS_OFF = "write_tools_off"
    NEEDS_REVIEW = "needs_review"
    TOOL_NOT_APPROVED = "tool_not_approved"
    TOOL_NOT_ENABLED = "tool_not_enabled"
    CALLER_NOT_ALLOWED = "caller_not_allowed"
    CERTIFICATION_MISSING = "certification_missing"
    LIMIT_REACHED = "limit_reached"
    ARGUMENTS_TOO_LARGE = "arguments_too_large"
    REQUEST_NOT_ACCEPTED = "request_not_accepted"
    DATA_TAGS_NOT_ACCEPTED = "data_tags_not_accepted"
    SERVER_SUSPENDED = "server_suspended"
    SERVER_NOT_READY = "server_not_ready"
    GATEWAY_UNAVAILABLE = "gateway_unavailable"
    GATEWAY_STOPPED = "gateway_stopped"
    TOOL_ERROR = "tool_error"
    SERVER_ERROR = "server_error"
    SERVER_UNREACHABLE = "server_unreachable"
    CONNECTION_LOST = "connection_lost"
    INVALID_ANSWER = "invalid_answer"
    RESULT_TOO_LARGE = "result_too_large"
    NO_ANSWER_IN_TIME = "no_answer_in_time"
    CALLER_LEFT = "caller_left"
    NO_OUTCOME_RECORDED = "no_outcome_recorded"
    OTHER = "other"


McpCallReasonLiteral: t.TypeAlias = t.Literal[
    "write_tools_off",
    "needs_review",
    "tool_not_approved",
    "tool_not_enabled",
    "caller_not_allowed",
    "certification_missing",
    "limit_reached",
    "arguments_too_large",
    "request_not_accepted",
    "data_tags_not_accepted",
    "server_suspended",
    "server_not_ready",
    "gateway_unavailable",
    "gateway_stopped",
    "tool_error",
    "server_error",
    "server_unreachable",
    "connection_lost",
    "invalid_answer",
    "result_too_large",
    "no_answer_in_time",
    "caller_left",
    "no_outcome_recorded",
    "other",
]
"""The values of :class:`McpCallReason`, which arguments take as plain strings too."""

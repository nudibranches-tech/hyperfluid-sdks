# this file is @generated
import typing as t

from ..serialization import StrEnum


class ToolErrorCode(StrEnum):
    """Why a step failed, as far as the model and the UI may know.

    There is no `not_found`, `out_of_scope` or `forbidden`: they are one code,
    `unavailable`, so the agent cannot tell a missing id from a denied one
    (ADR-0080 H5). The detail stays in the server logs and the audit trail."""

    UNAVAILABLE = "unavailable"
    INVALID_ARGS = "invalid_args"
    BACKEND_BUSY = "backend_busy"
    TIMEOUT = "timeout"


ToolErrorCodeLiteral: t.TypeAlias = t.Literal[
    "unavailable", "invalid_args", "backend_busy", "timeout"
]
"""The values of :class:`ToolErrorCode`, which arguments take as plain strings too."""

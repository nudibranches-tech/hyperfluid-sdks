# this file is @generated
import typing as t

from ..serialization import StrEnum


class ToolErrorCode(StrEnum):
    """Why a step failed, as far as the model and the UI may know."""

    UNAVAILABLE = "unavailable"
    INVALID_ARGS = "invalid_args"
    BACKEND_BUSY = "backend_busy"
    TIMEOUT = "timeout"


ToolErrorCodeLiteral: t.TypeAlias = t.Literal[
    "unavailable", "invalid_args", "backend_busy", "timeout"
]
"""The values of :class:`ToolErrorCode`, which arguments take as plain strings too."""

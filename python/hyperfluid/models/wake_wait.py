# this file is @generated
import typing as t

from ..serialization import StrEnum


class WakeWait(StrEnum):
    """Why an app is not awake yet."""

    SERVER_ERROR = "server_error"
    NO_ANSWER = "no_answer"
    UNREACHABLE = "unreachable"
    NO_ADDRESS = "no_address"
    UNREADABLE = "unreadable"


WakeWaitLiteral: t.TypeAlias = t.Literal[
    "server_error", "no_answer", "unreachable", "no_address", "unreadable"
]
"""The values of :class:`WakeWait`, which arguments take as plain strings too."""

# this file is @generated
import typing as t

from ..serialization import StrEnum


class AppHealthState(StrEnum):
    """How the version in use runs."""

    OK = "ok"
    DOWN = "down"
    UNKNOWN = "unknown"
    NOT_RUNNING = "not_running"


AppHealthStateLiteral: t.TypeAlias = t.Literal["ok", "down", "unknown", "not_running"]
"""The values of :class:`AppHealthState`, which arguments take as plain strings too."""

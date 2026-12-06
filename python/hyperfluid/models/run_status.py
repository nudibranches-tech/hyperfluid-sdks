# this file is @generated
import typing as t

from ..serialization import StrEnum


class RunStatus(StrEnum):
    """The values of `RunStatus`; others are kept as received."""

    RUNNING = "running"
    WAITING_FOR_SESSION = "waiting_for_session"
    PAUSED = "paused"
    FINISHED = "finished"


RunStatusLiteral: t.TypeAlias = t.Literal[
    "running", "waiting_for_session", "paused", "finished"
]
"""The values of :class:`RunStatus`, which arguments take as plain strings too."""

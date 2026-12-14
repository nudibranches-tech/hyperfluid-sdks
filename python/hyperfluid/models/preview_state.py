# this file is @generated
import typing as t

from ..serialization import StrEnum


class PreviewState(StrEnum):
    """The values of `PreviewState`; others are kept as received."""

    DEPLOYING = "deploying"
    READY = "ready"
    FAILED = "failed"
    STOPPED = "stopped"
    REMOVED = "removed"


PreviewStateLiteral: t.TypeAlias = t.Literal[
    "deploying", "ready", "failed", "stopped", "removed"
]
"""The values of :class:`PreviewState`, which arguments take as plain strings too."""

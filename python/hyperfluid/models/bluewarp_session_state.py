# this file is @generated
import typing as t

from ..serialization import StrEnum


class BluewarpSessionState(StrEnum):
    """The owner's desktop session unit in the guest."""

    RUNNING = "running"
    STARTING = "starting"
    FAILED = "failed"


BluewarpSessionStateLiteral: t.TypeAlias = t.Literal["running", "starting", "failed"]
"""The values of :class:`BluewarpSessionState`, which arguments take as plain strings too."""

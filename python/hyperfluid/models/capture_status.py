# this file is @generated
import typing as t

from ..serialization import StrEnum


class CaptureStatus(StrEnum):
    """The state of a Build's capture."""

    REQUESTED = "requested"
    CAPTURED = "captured"
    FAILED = "failed"
    SKIPPED = "skipped"


CaptureStatusLiteral: t.TypeAlias = t.Literal[
    "requested", "captured", "failed", "skipped"
]
"""The values of :class:`CaptureStatus`, which arguments take as plain strings too."""

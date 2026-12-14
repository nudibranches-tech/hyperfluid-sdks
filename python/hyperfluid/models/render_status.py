# this file is @generated
import typing as t

from ..serialization import StrEnum


class RenderStatus(StrEnum):
    """How one screen-state at one width came out."""

    CAPTURED = "captured"
    NOT_CAPTURED = "not_captured"
    NOT_APPLICABLE = "not_applicable"
    FAILED = "failed"


RenderStatusLiteral: t.TypeAlias = t.Literal[
    "captured", "not_captured", "not_applicable", "failed"
]
"""The values of :class:`RenderStatus`, which arguments take as plain strings too."""

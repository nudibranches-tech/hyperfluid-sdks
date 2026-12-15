# this file is @generated
import typing as t

from ..serialization import StrEnum


class ReleaseMode(StrEnum):
    """How releases are cut for a product (ADR-0060 D13.5)."""

    CONTINUOUS = "continuous"
    TRAIN = "train"


ReleaseModeLiteral: t.TypeAlias = t.Literal["continuous", "train"]
"""The values of :class:`ReleaseMode`, which arguments take as plain strings too."""

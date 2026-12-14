# this file is @generated
import typing as t

from ..serialization import StrEnum


class ChangeKind(StrEnum):
    """What a Change does (ADR-0060 D13.1): it sorts the release notes and the board; the gates are the
    same for every kind."""

    FEATURE = "feature"
    FIX = "fix"
    CHORE = "chore"
    REVERT = "revert"
    CONVENTION = "convention"
    DESCRIBE = "describe"


ChangeKindLiteral: t.TypeAlias = t.Literal[
    "feature", "fix", "chore", "revert", "convention", "describe"
]
"""The values of :class:`ChangeKind`, which arguments take as plain strings too."""

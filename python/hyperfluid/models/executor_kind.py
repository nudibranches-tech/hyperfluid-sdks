# this file is @generated
import typing as t

from ..serialization import StrEnum


class ExecutorKind(StrEnum):
    """The values of `ExecutorKind`; others are kept as received."""

    AI = "ai"
    HUMAN = "human"


ExecutorKindLiteral: t.TypeAlias = t.Literal["ai", "human"]
"""The values of :class:`ExecutorKind`, which arguments take as plain strings too."""

# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlanSource(StrEnum):
    """Where a Plan comes from."""

    AI = "ai"
    HUMAN = "human"


PlanSourceLiteral: t.TypeAlias = t.Literal["ai", "human"]
"""The values of :class:`PlanSource`, which arguments take as plain strings too."""

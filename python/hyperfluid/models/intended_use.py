# this file is @generated
import typing as t

from ..serialization import StrEnum


class IntendedUse(StrEnum):
    """What the requester intends to use the trial for."""

    PRODUCTION = "production"
    EVALUATION = "evaluation"


IntendedUseLiteral: t.TypeAlias = t.Literal["production", "evaluation"]
"""The values of :class:`IntendedUse`, which arguments take as plain strings too."""

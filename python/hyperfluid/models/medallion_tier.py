# this file is @generated
import typing as t

from ..serialization import StrEnum


class MedallionTier(StrEnum):
    """Medallion architecture tiers for data lake house governance"""

    BRONZE = "bronze"
    SILVER = "silver"
    GOLD = "gold"


MedallionTierLiteral: t.TypeAlias = t.Literal["bronze", "silver", "gold"]
"""The values of :class:`MedallionTier`, which arguments take as plain strings too."""

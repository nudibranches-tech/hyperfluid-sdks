# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamLineage(StrEnum):
    """Decided at admission and stored (D9)."""

    TRACKED = "tracked"
    AD_HOC = "ad_hoc"


RedTeamLineageLiteral: t.TypeAlias = t.Literal["tracked", "ad_hoc"]
"""The values of :class:`RedTeamLineage`, which arguments take as plain strings too."""

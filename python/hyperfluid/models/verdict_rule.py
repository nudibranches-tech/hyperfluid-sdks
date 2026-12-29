# this file is @generated
import typing as t

from ..serialization import StrEnum


class VerdictRule(StrEnum):
    """The detector that produced a verdict."""

    LOOPING_AGENT = "looping_agent"
    CATALOGUE_SWEEP = "catalogue_sweep"


VerdictRuleLiteral: t.TypeAlias = t.Literal["looping_agent", "catalogue_sweep"]
"""The values of :class:`VerdictRule`, which arguments take as plain strings too."""

# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlanScope(StrEnum):
    """How far a Plan reaches (ADR-0060 D13.3). A contained Plan is made and run in one action ("Build
    it") by the author; a cross-boundary one is made by the product's architect first, then built.
    Neither is approved: approvals are the catalog's rules', on the version."""

    CONTAINED = "contained"
    CROSS_BOUNDARY = "cross_boundary"


PlanScopeLiteral: t.TypeAlias = t.Literal["contained", "cross_boundary"]
"""The values of :class:`PlanScope`, which arguments take as plain strings too."""

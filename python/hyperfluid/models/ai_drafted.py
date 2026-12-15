# this file is @generated
import typing as t

from ..serialization import StrEnum


class AiDrafted(StrEnum):
    """An item the Builder drafted for a person's instruction (ADR-0060 D13.3): still `proposed` (it
    waits for the person in the Change's proposal and is not in the branch yet), or `kept` (the
    person kept it as the Builder wrote it; the mark goes once anyone rewrites the item)."""

    PROPOSED = "proposed"
    KEPT = "kept"


AiDraftedLiteral: t.TypeAlias = t.Literal["proposed", "kept"]
"""The values of :class:`AiDrafted`, which arguments take as plain strings too."""

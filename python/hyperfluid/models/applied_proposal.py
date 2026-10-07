# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AppliedProposal(BaseModel):
    """Result of persisting an [`OntologyProposal`] — counts only, not the
    created rows themselves (the caller re-lists if it needs them). An
    existing `api_name` (object type or link type) is skipped rather than
    failing the whole batch, so re-applying a proposal after editing it is
    safe."""

    link_types_created: int

    link_types_skipped: int

    object_types_created: int

    object_types_skipped: int

    properties_created: int

    properties_skipped: int
    """Properties dropped by the apply-side sanitation (invalid `api_name`,
    or belonging to a dropped object type)."""

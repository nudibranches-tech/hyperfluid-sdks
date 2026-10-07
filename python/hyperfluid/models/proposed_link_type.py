# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ProposedLinkType(BaseModel):
    """One proposed [`LinkType`], with its endpoints named by `api_name` (not
    `Uuid` — those don't exist yet) so it can only ever reference an object
    type present in the same proposal."""

    api_name: str

    cardinality: str
    """One of [`LINK_CARDINALITIES`] — re-validated by both
    `OntologyCopilotService::generate` and `apply_proposal`; an invalid
    value is dropped, never trusted as-is."""

    display_name: str

    source_object_type: str

    target_object_type: str

    description: str | None | Unset = UNSET

    source_property: str | None | Unset = UNSET

    target_property: str | None | Unset = UNSET

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .proposed_link_type import ProposedLinkType
    from .proposed_object_type import ProposedObjectType


@dataclasses.dataclass(kw_only=True)
class OntologyProposal(BaseModel):
    """The full AI-proposed semantic model, returned by `generate` and the
    request body `apply` persists (after the user has reviewed/edited it)."""

    object_types: list[ProposedObjectType]

    link_types: list[ProposedLinkType] | None = None

    notes: str | None | Unset = UNSET
    """Copilot commentary (assumptions, caveats), shown to the reviewer."""

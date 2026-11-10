# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .proposed_link_type import ProposedLinkType, ProposedLinkTypeParam
    from .proposed_object_type import ProposedObjectType, ProposedObjectTypeParam


@dataclasses.dataclass(kw_only=True)
class OntologyProposal(BaseModel):
    """The full AI-proposed semantic model, returned by `generate` and the
    request body `apply` persists (after the user has reviewed/edited it)."""

    object_types: list[ProposedObjectType]

    link_types: list[ProposedLinkType] | None = None

    notes: str | None = None
    """Copilot commentary (assumptions, caveats), shown to the reviewer."""


class _OntologyProposalParamRequired(t.TypedDict):
    object_types: t.Sequence[ProposedObjectType | ProposedObjectTypeParam]


class OntologyProposalParam(_OntologyProposalParamRequired, total=False):
    """The JSON of :class:`OntologyProposal` as a dict, keyed by its JSON names: methods take either."""

    link_types: t.Sequence[ProposedLinkType | ProposedLinkTypeParam]

    notes: str | None
    """Copilot commentary (assumptions, caveats), shown to the reviewer."""

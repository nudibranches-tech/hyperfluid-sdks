# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ontology_proposal import OntologyProposal


@dataclasses.dataclass(kw_only=True)
class ApplyOntologyProposalRequest(BaseModel):
    """Body for `POST /ontology/apply` — the reviewed proposal plus the
    grounding (data dock/catalog/schema) every object type it creates is
    stamped with."""

    catalog: str

    data_dock_id: UUID

    proposal: OntologyProposal

    schema: str

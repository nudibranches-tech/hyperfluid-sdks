# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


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

    description: str | None = None

    source_property: str | None = None

    target_property: str | None = None


class _ProposedLinkTypeParamRequired(t.TypedDict):
    api_name: str

    cardinality: str
    """One of [`LINK_CARDINALITIES`] — re-validated by both
    `OntologyCopilotService::generate` and `apply_proposal`; an invalid
    value is dropped, never trusted as-is."""

    display_name: str

    source_object_type: str

    target_object_type: str


class ProposedLinkTypeParam(_ProposedLinkTypeParamRequired, total=False):
    """The JSON of :class:`ProposedLinkType` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    source_property: str | None

    target_property: str | None

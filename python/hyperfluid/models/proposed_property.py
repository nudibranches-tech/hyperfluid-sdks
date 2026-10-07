# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ProposedProperty(BaseModel):
    """One proposed [`PropertyDefinition`] on a [`ProposedObjectType`]."""

    api_name: str

    data_type: str
    """One of string|integer|double|boolean|date|timestamp (open-ended like
    [`PropertyDefinition::data_type`] — not validated against a closed
    set, since the vocabulary is free-form by design)."""

    display_name: str

    source_column: str

    description: str | None | Unset = UNSET

    is_primary_key: bool | None = None

    is_title: bool | None = None

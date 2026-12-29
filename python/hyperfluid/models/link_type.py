# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LinkType(BaseModel):
    """A typed, directed relationship between two Object Types — the analogue of
    a JOIN between their backing tables. Relationships are modelled
    explicitly, never inferred."""

    api_name: str

    cardinality: str
    """`one_to_one`, `one_to_many` or `many_to_many`."""

    created_at: datetime

    display_name: str

    id: UUID

    organization_id: UUID

    source_object_type_id: UUID

    target_object_type_id: UUID

    updated_at: datetime

    description: str | None = None

    source_property: str | None = None

    target_property: str | None = None

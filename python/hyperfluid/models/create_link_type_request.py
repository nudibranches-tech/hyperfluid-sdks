# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateLinkTypeRequest(BaseModel):
    """The `CreateLinkTypeRequest` object."""

    api_name: str

    cardinality: str

    display_name: str

    source_object_type_id: UUID

    target_object_type_id: UUID

    description: str | None | Unset = UNSET

    source_property: str | None | Unset = UNSET

    target_property: str | None | Unset = UNSET

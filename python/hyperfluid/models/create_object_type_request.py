# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateObjectTypeRequest(BaseModel):
    """The `CreateObjectTypeRequest` object."""

    api_name: str

    display_name: str

    backing_catalog: str | None | Unset = UNSET

    backing_schema: str | None | Unset = UNSET

    backing_table: str | None | Unset = UNSET

    color: str | None | Unset = UNSET

    data_dock_id: UUID | None | Unset = UNSET

    description: str | None | Unset = UNSET

    icon: str | None | Unset = UNSET

    plural_display_name: str | None | Unset = UNSET

    primary_key_column: str | None | Unset = UNSET

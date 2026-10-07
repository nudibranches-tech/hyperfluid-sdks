# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateMedallionSchemaRequest(BaseModel):
    """The `CreateMedallionSchemaRequest` object."""

    name: str

    cdc_enabled: bool | None | Unset = UNSET

    description: str | None | Unset = UNSET

    tier: str | None | Unset = UNSET

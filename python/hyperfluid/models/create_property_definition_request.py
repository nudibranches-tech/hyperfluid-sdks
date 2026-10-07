# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreatePropertyDefinitionRequest(BaseModel):
    """The `CreatePropertyDefinitionRequest` object."""

    api_name: str

    data_type: str

    display_name: str

    description: str | None | Unset = UNSET

    is_primary_key: bool | None = None

    is_title: bool | None = None

    source_column: str | None | Unset = UNSET

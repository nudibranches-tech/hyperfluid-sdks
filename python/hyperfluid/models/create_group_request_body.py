# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateGroupRequestBody(BaseModel):
    """The `CreateGroupRequestBody` object."""

    name: str
    """Display name; unique within the organization."""

    description: str | None | Unset = UNSET

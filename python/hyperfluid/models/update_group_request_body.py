# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateGroupRequestBody(BaseModel):
    """The `UpdateGroupRequestBody` object."""

    name: str

    description: str | None | Unset = UNSET

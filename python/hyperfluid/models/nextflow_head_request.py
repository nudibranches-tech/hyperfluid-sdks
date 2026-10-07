# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class NextflowHeadRequest(BaseModel):
    """Head pod sizing. `None` fields resolve to the platform default."""

    cpu: str | None | Unset = UNSET

    memory: str | None | Unset = UNSET

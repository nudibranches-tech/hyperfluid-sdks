# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class NextflowTaskQuotaRequest(BaseModel):
    """Ceiling on the task namespace. `None` fields resolve to the platform
    defaults."""

    cpu: str | None | Unset = UNSET

    max_pods: int | None | Unset = UNSET

    memory: str | None | Unset = UNSET

# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AtlasSearchRequest(BaseModel):
    """The `AtlasSearchRequest` object."""

    query: str

    kind: str | None | Unset = UNSET
    """Filter before ranking and limiting results."""

    limit: int | None | Unset = UNSET

    locale: str | None | Unset = UNSET

    persona: str | None | Unset = UNSET

    service: str | None | Unset = UNSET

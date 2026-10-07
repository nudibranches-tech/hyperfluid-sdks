# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrRequest(BaseModel):
    """The `PrRequest` object."""

    title: str

    body: str | None = None

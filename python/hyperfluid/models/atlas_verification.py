# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AtlasVerification(BaseModel):
    """The `AtlasVerification` object."""

    reviewed_at: str

    runtime_verified: bool

    status: str

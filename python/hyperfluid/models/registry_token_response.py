# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RegistryTokenResponse(BaseModel):
    """Docker token-auth success body (returned by the real impl in #2294)."""

    access_token: str

    expires_in: int

    issued_at: str

    token: str

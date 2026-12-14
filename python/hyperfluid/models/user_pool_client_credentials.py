# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UserPoolClientCredentials(BaseModel):
    """The `UserPoolClientCredentials` object."""

    client_id: str

    client_secret: str | None = None

    issuer: str | None = None

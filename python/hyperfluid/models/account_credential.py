# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccountCredential(BaseModel):
    """The `AccountCredential` object."""

    id: str
    """Keycloak credential id, the argument of its `delete_credential` action."""

    created_at: datetime | None = None

    label: str | None = None

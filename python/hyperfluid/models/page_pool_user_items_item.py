# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PagePoolUserItemsItem(BaseModel):
    """The `PagePoolUserItemsItem` object."""

    connections: list[str]
    """Names of the connections the user signs in with, besides a password."""

    email_verified: bool

    enabled: bool

    id: str

    created_at: int | None = None
    """Milliseconds since the epoch."""

    email: str | None = None

    first_name: str | None = None

    last_name: str | None = None

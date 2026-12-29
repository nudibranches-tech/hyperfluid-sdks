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

    has_password: bool | None = None
    """Whether the user has a password credential. Only set when a single
    user is read; absent from list results, which would need one extra
    call per user."""

    last_name: str | None = None

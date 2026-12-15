# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PageMemberItemsItem(BaseModel):
    """The `PageMemberItemsItem` object."""

    connections: list[str]

    roles: list[str]

    user_id: str

    email: str | None = None

    first_name: str | None = None

    last_name: str | None = None

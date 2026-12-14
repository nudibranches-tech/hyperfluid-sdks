# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .inbox_change import InboxChange


@dataclasses.dataclass(kw_only=True)
class InboxUnread(BaseModel):
    """A Change whose next action could not be read, or a product whose Changes and releases could
    not be: listed, never silently left out."""

    product_id: UUID

    product_name: str

    change: InboxChange | None = None

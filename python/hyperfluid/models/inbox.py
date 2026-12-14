# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .inbox_item import InboxItem
    from .inbox_unread import InboxUnread


@dataclasses.dataclass(kw_only=True)
class Inbox(BaseModel):
    """What `GET inbox` returns."""

    items: list[InboxItem]
    """What waits on the caller, the oldest first."""

    next: list[InboxItem]
    """The first step of each product that waits on a person, the caller or not: the catalog's
    "Next" column. A product with none is absent."""

    unread: list[InboxUnread]
    """Changes, or whole products, whose state could not be read."""

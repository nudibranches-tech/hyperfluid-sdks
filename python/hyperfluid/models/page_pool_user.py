# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .page_pool_user_items_item import PagePoolUserItemsItem


@dataclasses.dataclass(kw_only=True)
class PagePoolUser(BaseModel):
    """The `Page_PoolUser` object."""

    items: list[PagePoolUserItemsItem]

    total: int

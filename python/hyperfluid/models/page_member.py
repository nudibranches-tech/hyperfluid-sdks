# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .page_member_items_item import PageMemberItemsItem


@dataclasses.dataclass(kw_only=True)
class PageMember(BaseModel):
    """The `Page_Member` object."""

    items: list[PageMemberItemsItem]

    total: int

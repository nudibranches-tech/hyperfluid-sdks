# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .page_customer_organization_items_item import PageCustomerOrganizationItemsItem


@dataclasses.dataclass(kw_only=True)
class PageCustomerOrganization(BaseModel):
    """The `Page_CustomerOrganization` object."""

    items: list[PageCustomerOrganizationItemsItem]

    total: int

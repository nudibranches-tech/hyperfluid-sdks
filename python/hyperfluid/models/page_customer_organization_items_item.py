# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .organization_connection import OrganizationConnection
    from .organization_domain import OrganizationDomain
    from .organization_policies import OrganizationPolicies


@dataclasses.dataclass(kw_only=True)
class PageCustomerOrganizationItemsItem(BaseModel):
    """The `PageCustomerOrganizationItemsItem` object."""

    domains: list[OrganizationDomain]

    id: str

    members: int

    name: str

    policies: OrganizationPolicies

    slug: str

    connection: OrganizationConnection | None = None

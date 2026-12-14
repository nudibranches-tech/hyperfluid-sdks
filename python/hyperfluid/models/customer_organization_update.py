# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .organization_policies import OrganizationPolicies, OrganizationPoliciesParam


@dataclasses.dataclass(kw_only=True)
class CustomerOrganizationUpdate(BaseModel):
    """The `CustomerOrganizationUpdate` object."""

    domains: list[str] | None | Unset = UNSET

    name: str | None | Unset = UNSET

    policies: OrganizationPolicies | OrganizationPoliciesParam | None | Unset = UNSET


class CustomerOrganizationUpdateParam(t.TypedDict, total=False):
    """The JSON of :class:`CustomerOrganizationUpdate` as a dict, keyed by its JSON names: methods take either."""

    domains: list[str] | None

    name: str | None

    policies: OrganizationPolicies | OrganizationPoliciesParam | None

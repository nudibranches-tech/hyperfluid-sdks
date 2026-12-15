# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OrganizationPolicies(BaseModel):
    """The `OrganizationPolicies` object."""

    mfa_required: bool

    sso_required: bool
    """Members at the organization's verified domains must use its connection."""


class OrganizationPoliciesParam(t.TypedDict):
    """The JSON of :class:`OrganizationPolicies` as a dict, keyed by its JSON names: methods take either."""

    mfa_required: bool

    sso_required: bool
    """Members at the organization's verified domains must use its connection."""

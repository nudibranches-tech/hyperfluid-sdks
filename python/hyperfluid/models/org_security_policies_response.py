# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .org_security_policy_state import OrgSecurityPolicyState


@dataclasses.dataclass(kw_only=True)
class OrgSecurityPoliciesResponse(BaseModel):
    """The `OrgSecurityPoliciesResponse` object."""

    policies: list[OrgSecurityPolicyState]

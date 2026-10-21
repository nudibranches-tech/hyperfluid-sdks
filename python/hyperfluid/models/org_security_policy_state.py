# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .security_policy import SecurityPolicy
    from .security_policy_value import SecurityPolicyValue


@dataclasses.dataclass(kw_only=True)
class OrgSecurityPolicyState(BaseModel):
    """The `OrgSecurityPolicyState` object."""

    policy: SecurityPolicy

    value: SecurityPolicyValue

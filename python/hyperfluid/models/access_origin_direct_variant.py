# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule_key import ApprovalRuleKey
    from .principal_ref import PrincipalRef


@dataclasses.dataclass(kw_only=True)
class AccessOriginDirectVariant(BaseModel):
    """Written by a member or a service account without a request."""

    kind: t.Literal["direct"] = "direct"

    at: datetime | None = None

    by: PrincipalRef | None = None

    bypassed_rule: ApprovalRuleKey | None = None

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule_key import ApprovalRuleKey
    from .approver_group import ApproverGroup
    from .person_ref import PersonRef
    from .preview_outcome import PreviewOutcome
    from .risk_tag import RiskTag


@dataclasses.dataclass(kw_only=True)
class AccessRequestPreview(BaseModel):
    """What opening a request would do, without opening it."""

    keys: list[str]
    """The permission keys the request would confer."""

    outcome: PreviewOutcome

    required_approvals: int
    """Approvers the request would need."""

    rule_key: ApprovalRuleKey

    sensitive_reasons: list[RiskTag]
    """Why the request counts as sensitive: the risks of the keys it asks for."""

    already_held: list[str] | None = None
    """The keys you already hold for the scope and the length asked. Absent on
    an environment you cannot read."""

    approver_group: ApproverGroup | None = None

    approver_names: list[PersonRef] | None = None
    """Who would decide it, by name: only for ordinary access on an
    environment (or the whole organization) you can read, when the
    organization lets it. Never an address."""

    eligible_approvers: int | None = None
    """Members other than you who could approve it: 0, 1, 2, or 3 for "3 or
    more". Counted at the chip duration (1, 8, 24, 168 or 720 hours) at or
    above the one asked. Absent on an environment you cannot read."""

    grant_ends_at: datetime | None = None
    """When the access would end, for a request with a duration. Absent on an
    environment you cannot read."""

    open_request_id: UUID | None = None
    """Your own open request that an `already_open` or `different_open`
    outcome points at."""

    refusal_code: str | None = None
    """The machine-readable reason, for `refused` and for the outcomes that
    stand for an error of `create`."""

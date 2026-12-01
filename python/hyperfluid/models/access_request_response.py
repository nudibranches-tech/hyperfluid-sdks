# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule_key import ApprovalRuleKey
    from .approval_view import ApprovalView
    from .person_view import PersonView
    from .request_closure import RequestClosure
    from .request_kind import RequestKind
    from .request_payload import RequestPayload
    from .request_state import RequestState


@dataclasses.dataclass(kw_only=True)
class AccessRequestResponse(BaseModel):
    """The `AccessRequestResponse` object."""

    approvals: list[ApprovalView]

    can_cancel: bool
    """The caller opened it and it still awaits a decision."""

    can_decide: bool
    """The caller may approve, reject or retry it."""

    created_at: datetime

    decided_by_platform: bool
    """The platform team made the decision (approved or rejected it)."""

    expires_at: datetime
    """When an open request expires (14 days after it was opened)."""

    folded: bool
    """An equal request was already open: this is that one."""

    id: UUID

    justification: str

    kind: RequestKind

    needs_platform: bool
    """The platform team decides it after the organization's endorsements: a
    product or a quota always, an API key limit when it asks for more than
    the platform's own ceiling."""

    organization_id: UUID

    payload: RequestPayload

    requester: PersonView

    required_approvals: int
    """Distinct approvers the request needs (the count taken at creation; a
    decision uses the stricter of it and the rule today)."""

    rule_key: ApprovalRuleKey

    state: RequestState

    updated_at: datetime

    closure: RequestClosure | None = None

    decided_at: datetime | None = None

    escalated_at: datetime | None = None
    """The organization's endorsements are in and the platform team decides
    (or decided) next; absent for a request that never went there."""

    last_error: str | None = None

    rejection_reason: str | None = None

    result: dict[str, t.Any] | None = None
    """What applying it produced, e.g. `{"grant_id": ...}` or `{"already_held": true}`."""

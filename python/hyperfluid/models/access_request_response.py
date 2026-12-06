# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .applied_effect import AppliedEffect
    from .approval_rule_key import ApprovalRuleKey
    from .approval_view import ApprovalView
    from .invalidated_approval_view import InvalidatedApprovalView
    from .permission_request import PermissionRequest
    from .person_ref import PersonRef
    from .person_view import PersonView
    from .request_channel import RequestChannel
    from .request_closure import RequestClosure
    from .request_kind import RequestKind
    from .request_payload import RequestPayload
    from .request_state import RequestState
    from .untrusted_text import UntrustedText


@dataclasses.dataclass(kw_only=True)
class AccessRequestResponse(BaseModel):
    """The `AccessRequestResponse` object."""

    approvals: list[ApprovalView]
    """Who approved, with their addresses. Empty when the caller is the
    requester: they get `approvals_count`, and `approver_names` where the
    organization lets them see names, never an address."""

    approvals_count: int
    """Approvals recorded so far, for every reader."""

    can_cancel: bool
    """The caller opened it and it still awaits a decision."""

    can_decide: bool
    """The caller may approve, reject or retry it."""

    can_narrow: bool
    """The caller may approve it for less than was asked."""

    can_relinquish: bool
    """The caller may give back the access this request, or a renewal chained
    to it, wrote and that nobody extended since (`POST .../relinquish`)."""

    can_remind: bool
    """The caller opened it, it still waits on the organization's approvers,
    and a reminder is due: a day after it was opened, then a day after each
    reminder. The daily cap across requests is checked when reminding."""

    can_renew: bool
    """The caller opened it, it was applied with an end, and a renewal may be
    asked: a new request linked to this one (`POST .../renew`). The slot's
    extension cap is checked when asking."""

    channel: RequestChannel

    created_at: datetime

    decided_by_platform: bool
    """The platform team made the decision (approved or rejected it)."""

    expires_at: datetime
    """When an open request expires (14 days after it was opened)."""

    folded: bool
    """An equal request was already open: this is that one."""

    id: UUID

    invalidated_approvals: list[InvalidatedApprovalView]
    """The approvals that stopped counting (a narrowing, a loss of access, a
    member who left), by name. Empty for the requester."""

    justification: str

    kind: RequestKind

    needs_platform: bool
    """The platform team decides it after the organization's endorsements: a
    product or a quota always, an API key limit when it asks for more than
    the platform's own ceiling."""

    organization_id: UUID

    payload: RequestPayload

    platform_second_approver: bool
    """The organization had fewer than two members who could approve it, so
    the platform team counts as its second approver: the organization's
    approvals stop one short of `required_approvals` and the platform team
    decides next."""

    read_only: bool
    """The caller reads it as an auditor (`request:audit`), not as a party:
    every `can_*` is false and nothing in it can be acted on."""

    requester: PersonView

    required_approvals: int
    """Distinct approvers the request needs (the count taken at creation; a
    decision uses the stricter of it and the rule today)."""

    rule_key: ApprovalRuleKey

    self_endorsed: bool
    """An approval on the request was given by the requester themselves."""

    state: RequestState

    untrusted_text: UntrustedText

    updated_at: datetime

    applied_at: datetime | None = None
    """When it was applied."""

    applied_effect: AppliedEffect | None = None

    approver_names: list[PersonRef] | None = None
    """The approvers who approved, by name and without an address. Only for the
    requester, only for ordinary access on an environment (or the whole
    organization) they can read, and only when the organization lets
    requesters see names."""

    asked_payload: RequestPayload | None = None

    closure: RequestClosure | None = None

    decided_at: datetime | None = None

    decided_by: PersonRef | None = None

    escalated_at: datetime | None = None
    """The organization's endorsements are in and the platform team decides
    (or decided) next; absent for a request that never went there."""

    grant_expires_at: datetime | None = None
    """When the grant the request wrote or lengthened ends, as stored when it
    was applied. Absent for a grant with no end, for a request that wrote
    no grant, and for one applied before the end was recorded."""

    last_error: str | None = None

    origin_path: str | None = None
    """The console path it was asked from, harbor-relative."""

    parent_request_id: UUID | None = None
    """The request this one extends (a renewal)."""

    rejection_reason: str | None = None

    result: dict[str, t.Any] | None = None
    """What applying it produced, e.g. `{"grant_id": ...}` or `{"already_held": true}`."""

    suggestion: PermissionRequest | None = None

    superseded_by: UUID | None = None
    """The request that replaced this one: it closed `cancelled` when the
    requester asked again with other terms."""

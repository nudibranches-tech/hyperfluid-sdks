# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .register_person import RegisterPerson
    from .register_route import RegisterRoute
    from .request_payload import RequestPayload


@dataclasses.dataclass(kw_only=True)
class AccessRequestRegisterItem(BaseModel):
    """One line of the register: a request, or a change of access made outside one."""

    approvals: int
    """Approvals that count."""

    approvers: list[RegisterPerson]

    created_at: datetime

    id: UUID

    kind: str
    """The request kind, or the kind of direct change."""

    route: RegisterRoute

    applied_at: datetime | None = None

    closure: str | None = None

    decided_at: datetime | None = None

    organization_name: str | None = None
    """The organization's name when the entry was recorded: it survives the
    organization's deletion."""

    payload: RequestPayload | None = None

    person: RegisterPerson | None = None

    required_approvals: int | None = None

    rule_key: str | None = None

    state: str | None = None
    """The request's state; absent for a direct change."""

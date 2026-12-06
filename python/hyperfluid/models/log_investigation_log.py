# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .log_investigation_action import LogInvestigationAction


@dataclasses.dataclass(kw_only=True)
class LogInvestigationLog(BaseModel):
    """One audited step of a log investigation run."""

    action: LogInvestigationAction

    organization_id: UUID

    count: int | None = None
    """Runs deleted by a purge; steps or lines for the other actions."""

    detail: str | None = None
    """The outcome of a `finished` run, the filters of a purge, the target of a
    model call: a short machine key, never free text from a log."""

    owner_id: str | None = None
    """`users.id` or OIDC subject of whoever acted, as the audit entry's
    `oauth_id` names them; the run's owner for a run-scoped action."""

    run_id: UUID | None = None
    """`None` for a purge, which names no single run."""

    subject_kind: str | None = None
    """`container_app`, `managed_postgresql`, `organization`."""

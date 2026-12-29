# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .audit_actor import AuditActor
    from .audit_actor_kind import AuditActorKind
    from .audit_log_event import AuditLogEvent


@dataclasses.dataclass(kw_only=True)
class AuditLogPageListAuditLogItemDataItem(BaseModel):
    """The `AuditLogPageListAuditLogItemDataItem` object."""

    actor_kind: AuditActorKind

    created_at: datetime

    event: AuditLogEvent

    id: UUID

    oauth_id: UUID

    organization_id: UUID

    original_timestamp: datetime

    platform_client_id: str | None = None
    """Set only when `actor_kind` is `platform`: the client id of the platform component."""

    service_account_id: UUID | None = None
    """Set only when `actor_kind` is `service_account`."""

    service_account_name: str | None = None

    user: AuditActor | None = None

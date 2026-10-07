# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .audit_actor_kind import AuditActorKind
    from .audit_log_event import AuditLogEvent
    from .user import User


@dataclasses.dataclass(kw_only=True)
class PaginatedResponseListAuditLogItemDataItem(BaseModel):
    """The `PaginatedResponseListAuditLogItemDataItem` object."""

    actor_kind: AuditActorKind

    created_at: datetime

    event: AuditLogEvent

    id: UUID

    oauth_id: UUID

    organization_id: UUID

    original_timestamp: datetime

    platform_client_id: str | None = None
    """Set only when `actor_kind` is `platform` — see `AuditEntry::platform_client_id`."""

    service_account_id: UUID | None = None
    """Set only when `actor_kind` is `service_account`."""

    service_account_name: str | None = None

    user: User | None = None

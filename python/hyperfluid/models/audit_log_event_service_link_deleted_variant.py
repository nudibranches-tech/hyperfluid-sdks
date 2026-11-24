# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_link_audit_log import ServiceLinkAuditLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventServiceLinkDeletedVariant(BaseModel):
    """A principal closed such a path."""

    data: ServiceLinkAuditLog

    type: t.Literal["service_link_deleted"] = "service_link_deleted"

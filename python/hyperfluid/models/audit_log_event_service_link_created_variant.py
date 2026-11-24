# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_link_audit_log import ServiceLinkAuditLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventServiceLinkCreatedVariant(BaseModel):
    """A principal opened a path between two services of an environment by
    creating a ServiceLink through the console (ADR-0061 D-Z). The decision
    log alone cannot tell a create from a delete, nor who the grant named."""

    data: ServiceLinkAuditLog

    type: t.Literal["service_link_created"] = "service_link_created"

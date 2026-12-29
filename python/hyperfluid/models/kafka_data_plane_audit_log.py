# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaDataPlaneAuditLog(BaseModel):
    """Audit payload for an action through the Kafka data plane. The caller is the enclosing request's
    `oauth_id`."""

    actor: str
    """The caller as `<kind>:<console id>` (`user:<uuid>`, `service_account:<uuid>`)."""

    details: dict[str, t.Any]

    event: str
    """The stable event name, e.g. `kafka.messages.read`."""

    harbor_id: UUID

    organization_id: UUID

    resource: str
    """What was touched: the topic, the consumer group or the schema subject."""

    service_id: UUID
    """The Kafka service the action went through."""

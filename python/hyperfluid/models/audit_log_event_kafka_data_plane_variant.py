# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_data_plane_audit_log import KafkaDataPlaneAuditLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventKafkaDataPlaneVariant(BaseModel):
    """A change or a read made through the console's Kafka data plane: records read or
    produced, an offset reset, a consumer group deleted, a schema registered, a topic
    adopted. Ids, names and counts only: never a key, a value, a header or a schema text."""

    data: KafkaDataPlaneAuditLog

    type: t.Literal["kafka_data_plane"] = "kafka_data_plane"

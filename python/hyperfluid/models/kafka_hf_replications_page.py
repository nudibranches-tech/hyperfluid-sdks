# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_hf_replication_response import KafkaHfReplicationResponse


@dataclasses.dataclass(kw_only=True)
class KafkaHfReplicationsPage(BaseModel):
    """The `KafkaHfReplicationsPage` object."""

    data: list[KafkaHfReplicationResponse]

    limit: int

    page: int

    total: int
    """Replications matching the search, across every page."""

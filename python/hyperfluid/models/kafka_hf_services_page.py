# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_hf_service_response import KafkaHfServiceResponse


@dataclasses.dataclass(kw_only=True)
class KafkaHfServicesPage(BaseModel):
    """One page of clusters, with the total matching the same search."""

    data: list[KafkaHfServiceResponse]

    limit: int

    page: int

    total: int
    """Clusters matching the search across every page."""

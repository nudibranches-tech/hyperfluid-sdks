# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_hf_client_response import KafkaHfClientResponse


@dataclasses.dataclass(kw_only=True)
class KafkaHfClientsPage(BaseModel):
    """The `KafkaHfClientsPage` object."""

    data: list[KafkaHfClientResponse]

    limit: int

    page: int

    total: int
    """Clients matching the search, across every page."""

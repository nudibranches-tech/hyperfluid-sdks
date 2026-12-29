# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_hf_access_response import KafkaHfAccessResponse


@dataclasses.dataclass(kw_only=True)
class KafkaHfAccessesPage(BaseModel):
    """The `KafkaHfAccessesPage` object."""

    data: list[KafkaHfAccessResponse]

    limit: int

    page: int

    total: int
    """Accesses matching the filters, across every page."""

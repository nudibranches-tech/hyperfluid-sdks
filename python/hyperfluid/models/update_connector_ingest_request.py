# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UpdateConnectorIngestRequest(BaseModel):
    """Edit an open data import run by a connector."""

    connector_slug: str

    data_container_id: UUID

    params: dict[str, t.Any]

    schema_name: str

    table_name: str

    schedule: str | None = None

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_source import ResourceSource


@dataclasses.dataclass(kw_only=True)
class FakerSchemaOverview(BaseModel):
    """The `FakerSchemaOverview` object."""

    created_at: datetime

    data_container_id: UUID

    id: UUID

    name: str

    updated_at: datetime

    annotations: dict[str, str] | None = None
    """Annotations of the schema when `source = Crd`. Empty otherwise."""

    source: ResourceSource | None = None

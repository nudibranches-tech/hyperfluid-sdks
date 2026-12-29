# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .faker_table_fields import FakerTableFields
    from .resource_source import ResourceSource


@dataclasses.dataclass(kw_only=True)
class FakerTableOverview(BaseModel):
    """The `FakerTableOverview` object."""

    created_at: datetime

    data_container_id: UUID

    fields: list[FakerTableFields]

    id: UUID

    name: str

    updated_at: datetime

    annotations: dict[str, str] | None = None
    """Annotations of the table when `source = Crd`. Empty otherwise."""

    raw_sql: str | None = None

    source: ResourceSource | None = None

# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PropertyDefinition(BaseModel):
    """A typed attribute of an Object Type, optionally mapped to a physical
    column of the backing table. `data_type` is a free-form semantic type
    (string/integer/double/boolean/date/timestamp/geo/array/struct/...),
    intentionally not a Rust enum — same posture as the migration's own
    comment: the vocabulary must evolve without a schema migration."""

    api_name: str

    created_at: datetime

    data_type: str

    display_name: str

    id: UUID

    is_primary_key: bool

    is_title: bool

    object_type_id: UUID

    updated_at: datetime

    description: str | None = None

    source_column: str | None = None

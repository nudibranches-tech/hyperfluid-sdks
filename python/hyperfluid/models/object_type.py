# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ObjectType(BaseModel):
    """A class of business entity (Customer, Invoice, Flight...), optionally
    grounded to one Iceberg table (`backing_*`, all nullable — a type can be
    authored as a pure concept first)."""

    api_name: str
    """Stable machine name, unique per org — the identity consumers/SDKs bind
    to. Immutable after creation (mirrors why `Label.key`/`value` are
    mutable but an Object Type's `api_name` is not: renaming it would
    break every Link Type and external SDK reference to it)."""

    created_at: datetime

    creator_id: UUID

    display_name: str

    id: UUID

    organization_id: UUID

    updated_at: datetime

    backing_catalog: str | None = None

    backing_schema: str | None = None

    backing_table: str | None = None

    color: str | None = None

    data_dock_id: UUID | None = None

    description: str | None = None

    icon: str | None = None

    plural_display_name: str | None = None

    primary_key_column: str | None = None

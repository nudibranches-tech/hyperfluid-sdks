# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .action_parameter import ActionParameter


@dataclasses.dataclass(kw_only=True)
class ActionType(BaseModel):
    """A governed, parameterized write-back to an object type's backing Iceberg
    table — the Kinetic layer's unit. Never arbitrary DML."""

    api_name: str
    """Stable machine name, unique per org. Immutable after creation."""

    created_at: datetime

    creator_id: UUID

    display_name: str

    id: UUID

    object_type_id: UUID

    operation: str
    """`create`, `modify` or `delete`."""

    organization_id: UUID

    parameters: list[ActionParameter]
    """Decoded straight from the JSONB `parameters` column."""

    updated_at: datetime

    description: str | None = None

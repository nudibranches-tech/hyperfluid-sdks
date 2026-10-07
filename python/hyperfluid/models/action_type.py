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
    table — the Kinetic layer's unit. Declares WHAT a write may do (target,
    operation, parameter shape); executing it builds ONE constrained DML
    statement run through the caller's JWT (Vauban/OPA + Trino authorize the
    actual write, and it is recorded in query history). Never arbitrary DML."""

    api_name: str
    """Stable machine name, unique per org. Immutable after creation (same
    rationale as [`ObjectType::api_name`])."""

    created_at: datetime

    creator_id: UUID

    display_name: str

    id: UUID

    object_type_id: UUID

    operation: str
    """One of [`ACTION_OPERATIONS`]."""

    organization_id: UUID

    parameters: list[ActionParameter]
    """Decoded straight from the JSONB `parameters` column."""

    updated_at: datetime

    description: str | None = None

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .action_parameter import ActionParameter


@dataclasses.dataclass(kw_only=True)
class CreateActionTypeRequest(BaseModel):
    """The `CreateActionTypeRequest` object."""

    api_name: str

    display_name: str

    object_type_id: UUID

    operation: str
    """One of [`ACTION_OPERATIONS`] (validated by the service)."""

    description: str | None | Unset = UNSET

    parameters: list[ActionParameter] | None = None

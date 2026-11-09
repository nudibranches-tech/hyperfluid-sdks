# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .action_parameter import ActionParameter, ActionParameterParam


@dataclasses.dataclass(kw_only=True)
class CreateActionTypeRequest(BaseModel):
    """The `CreateActionTypeRequest` object."""

    api_name: str

    display_name: str

    object_type_id: UUID

    operation: str
    """One of [`ACTION_OPERATIONS`] (validated by the service)."""

    description: str | None | Unset = UNSET

    parameters: t.Sequence[ActionParameter | ActionParameterParam] | None = None


class _CreateActionTypeRequestParamRequired(t.TypedDict):
    api_name: str

    display_name: str

    object_type_id: UUID

    operation: str
    """One of [`ACTION_OPERATIONS`] (validated by the service)."""


class CreateActionTypeRequestParam(_CreateActionTypeRequestParamRequired, total=False):
    """The JSON of :class:`CreateActionTypeRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    parameters: t.Sequence[ActionParameter | ActionParameterParam]

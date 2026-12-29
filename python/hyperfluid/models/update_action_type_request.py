# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .action_parameter import ActionParameter, ActionParameterParam


@dataclasses.dataclass(kw_only=True)
class UpdateActionTypeRequest(BaseModel):
    """Update of an action type. `api_name` and `object_type_id` cannot change: delete the action type
    and create another."""

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    operation: str | None | Unset = UNSET
    """`create`, `modify` or `delete`, when present."""

    parameters: t.Sequence[ActionParameter | ActionParameterParam] | None | Unset = (
        UNSET
    )


class UpdateActionTypeRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateActionTypeRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    display_name: str | None

    operation: str | None
    """`create`, `modify` or `delete`, when present."""

    parameters: t.Sequence[ActionParameter | ActionParameterParam] | None

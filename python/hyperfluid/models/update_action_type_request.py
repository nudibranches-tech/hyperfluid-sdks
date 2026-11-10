# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .action_parameter import ActionParameter, ActionParameterParam


@dataclasses.dataclass(kw_only=True)
class UpdateActionTypeRequest(BaseModel):
    """`api_name` and `object_type_id` are deliberately absent — like
    [`ObjectType::api_name`] and a link's endpoints, they are the action's
    structural identity; retargeting is modelled as delete+recreate.

    PATCH semantics are COALESCE-based: an absent/`null` field is left
    unchanged, and the nullable `description` cannot be cleared back to
    `NULL` via PATCH (`parameters` is not nullable — send `[]` to empty it)."""

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    operation: str | None | Unset = UNSET
    """One of [`ACTION_OPERATIONS`] when present (validated by the service)."""

    parameters: t.Sequence[ActionParameter | ActionParameterParam] | None | Unset = (
        UNSET
    )


class UpdateActionTypeRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateActionTypeRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    display_name: str | None

    operation: str | None
    """One of [`ACTION_OPERATIONS`] when present (validated by the service)."""

    parameters: t.Sequence[ActionParameter | ActionParameterParam] | None

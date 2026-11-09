# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateContextualRestrictionBody(BaseModel):
    """Request to create a contextual restriction."""

    data_selector: t.Any

    name: str

    user_requirement: t.Any

    description: str | None | Unset = UNSET

    enabled: bool | None | Unset = UNSET

    priority: int | None | Unset = UNSET


class _CreateContextualRestrictionBodyParamRequired(t.TypedDict):
    data_selector: t.Any

    name: str

    user_requirement: t.Any


class CreateContextualRestrictionBodyParam(
    _CreateContextualRestrictionBodyParamRequired, total=False
):
    """The JSON of :class:`CreateContextualRestrictionBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    enabled: bool | None

    priority: int | None

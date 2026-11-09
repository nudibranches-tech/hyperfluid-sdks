# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateContextualRestrictionBody(BaseModel):
    """Request to update a contextual restriction."""

    data_selector: t.Any = None

    description: str | None | Unset = UNSET

    enabled: bool | None | Unset = UNSET

    name: str | None | Unset = UNSET

    priority: int | None | Unset = UNSET

    user_requirement: t.Any = None


class UpdateContextualRestrictionBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateContextualRestrictionBody` as a dict, keyed by its JSON names: methods take either."""

    data_selector: t.Any

    description: str | None

    enabled: bool | None

    name: str | None

    priority: int | None

    user_requirement: t.Any

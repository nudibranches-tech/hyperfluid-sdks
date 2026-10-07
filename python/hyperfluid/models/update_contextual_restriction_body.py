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

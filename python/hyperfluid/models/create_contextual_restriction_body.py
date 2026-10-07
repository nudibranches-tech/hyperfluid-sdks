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

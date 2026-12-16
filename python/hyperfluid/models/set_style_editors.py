# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SetStyleEditors(BaseModel):
    """The `SetStyleEditors` object."""

    revision: int

    group_id: UUID | None | Unset = UNSET


class _SetStyleEditorsParamRequired(t.TypedDict):
    revision: int


class SetStyleEditorsParam(_SetStyleEditorsParamRequired, total=False):
    """The JSON of :class:`SetStyleEditors` as a dict, keyed by its JSON names: methods take either."""

    group_id: UUID | None

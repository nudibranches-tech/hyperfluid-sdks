# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateGroupRequestBody(BaseModel):
    """The `UpdateGroupRequestBody` object."""

    name: str

    description: str | None | Unset = UNSET


class _UpdateGroupRequestBodyParamRequired(t.TypedDict):
    name: str


class UpdateGroupRequestBodyParam(_UpdateGroupRequestBodyParamRequired, total=False):
    """The JSON of :class:`UpdateGroupRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

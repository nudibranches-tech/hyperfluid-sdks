# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateRoleRequestBody(BaseModel):
    """The `UpdateRoleRequestBody` object."""

    name: str

    color: str | None | Unset = UNSET

    description: str | None | Unset = UNSET


class _UpdateRoleRequestBodyParamRequired(t.TypedDict):
    name: str


class UpdateRoleRequestBodyParam(_UpdateRoleRequestBodyParamRequired, total=False):
    """The JSON of :class:`UpdateRoleRequestBody` as a dict, keyed by its JSON names: methods take either."""

    color: str | None

    description: str | None

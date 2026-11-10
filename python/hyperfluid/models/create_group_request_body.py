# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateGroupRequestBody(BaseModel):
    """The `CreateGroupRequestBody` object."""

    name: str
    """Display name; unique within the organization."""

    description: str | None | Unset = UNSET


class _CreateGroupRequestBodyParamRequired(t.TypedDict):
    name: str
    """Display name; unique within the organization."""


class CreateGroupRequestBodyParam(_CreateGroupRequestBodyParamRequired, total=False):
    """The JSON of :class:`CreateGroupRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

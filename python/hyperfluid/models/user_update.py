# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UserUpdate(BaseModel):
    """The `UserUpdate` object."""

    enabled: bool | None | Unset = UNSET


class UserUpdateParam(t.TypedDict, total=False):
    """The JSON of :class:`UserUpdate` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool | None

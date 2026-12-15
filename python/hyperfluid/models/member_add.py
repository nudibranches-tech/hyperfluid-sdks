# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MemberAdd(BaseModel):
    """The `MemberAdd` object."""

    user_id: str

    roles: list[str] | None = None


class _MemberAddParamRequired(t.TypedDict):
    user_id: str


class MemberAddParam(_MemberAddParamRequired, total=False):
    """The JSON of :class:`MemberAdd` as a dict, keyed by its JSON names: methods take either."""

    roles: list[str]

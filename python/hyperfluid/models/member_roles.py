# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MemberRoles(BaseModel):
    """The `MemberRoles` object."""

    roles: list[str]


class MemberRolesParam(t.TypedDict):
    """The JSON of :class:`MemberRoles` as a dict, keyed by its JSON names: methods take either."""

    roles: list[str]

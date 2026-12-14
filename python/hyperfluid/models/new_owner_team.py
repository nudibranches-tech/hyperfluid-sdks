# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NewOwnerTeam(BaseModel):
    """The team created with a node: the caller is its first member, others are invited later."""

    name: str
    """1 to 120 characters, unique among the organization's teams (409 `team_name_taken`)."""


class NewOwnerTeamParam(t.TypedDict):
    """The JSON of :class:`NewOwnerTeam` as a dict, keyed by its JSON names: methods take either."""

    name: str
    """1 to 120 characters, unique among the organization's teams (409 `team_name_taken`)."""

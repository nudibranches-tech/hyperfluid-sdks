# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EditedProposal(BaseModel):
    """The `EditedProposal` object."""

    body: dict[str, t.Any]

    id: str


class EditedProposalParam(t.TypedDict):
    """The JSON of :class:`EditedProposal` as a dict, keyed by its JSON names: methods take either."""

    body: dict[str, t.Any]

    id: str

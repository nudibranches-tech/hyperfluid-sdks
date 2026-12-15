# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DropProposalRequest(BaseModel):
    """ "Drop": some proposed edits, or the whole proposal with its instruction."""

    ids: list[str] | None | Unset = UNSET
    """The edits to drop; the whole proposal when absent."""

    keys: list[str] | None | Unset = UNSET
    """The items to drop, by the key their delta names; added to `ids`."""


class DropProposalRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`DropProposalRequest` as a dict, keyed by its JSON names: methods take either."""

    ids: list[str] | None
    """The edits to drop; the whole proposal when absent."""

    keys: list[str] | None
    """The items to drop, by the key their delta names; added to `ids`."""

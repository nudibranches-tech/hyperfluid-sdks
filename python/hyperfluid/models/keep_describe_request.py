# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edited_proposal import EditedProposal, EditedProposalParam


@dataclasses.dataclass(kw_only=True)
class KeepDescribeRequest(BaseModel):
    """ "Keep" proposals (as proposed, or with the person's words), or "Keep all from files"."""

    edits: t.Sequence[EditedProposal | EditedProposalParam] | None = None
    """Proposals kept with the person's words: the item's body, the Part, or `{content}` of an
    Interface file."""

    from_files: bool | None = None
    """Every proposal read from files and still proposed."""

    ids: list[str] | None = None


class KeepDescribeRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`KeepDescribeRequest` as a dict, keyed by its JSON names: methods take either."""

    edits: t.Sequence[EditedProposal | EditedProposalParam]
    """Proposals kept with the person's words: the item's body, the Part, or `{content}` of an
    Interface file."""

    from_files: bool
    """Every proposal read from files and still proposed."""

    ids: list[str]

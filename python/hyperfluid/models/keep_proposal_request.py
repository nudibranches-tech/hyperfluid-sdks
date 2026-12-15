# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .kept_edit import KeptEdit, KeptEditParam


@dataclasses.dataclass(kw_only=True)
class KeepProposalRequest(BaseModel):
    """ "Keep" one or more proposed edits (each as the Builder wrote it, or with the person's own
    words), or "Keep and build"."""

    build: bool | None = None
    """Keep and build: once the edits are written, the edits not kept are dropped and the
    instruction becomes a Plan revision with a Task for it, then a run."""

    edits: t.Sequence[KeptEdit | KeptEditParam] | None | Unset = UNSET
    """The edits to keep; every edit still proposed when absent."""

    keys: list[str] | None | Unset = UNSET
    """The items to keep as the Builder wrote them, by the key their delta names
    (`<node>/<kind>/<id>`): what a row of the Change's Spec tab sends. Added to `edits`."""

    version: str | None | Unset = UNSET
    """The proposal's `version` as the person read it. Required to keep every edit (neither
    `edits` nor `keys`); when given, a proposal whose edits changed since (a run added some, a
    person dropped some) is refused, 409 `proposal_moved`, so nothing the person never saw is
    kept, nor dropped by "Keep and build"."""


class KeepProposalRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`KeepProposalRequest` as a dict, keyed by its JSON names: methods take either."""

    build: bool
    """Keep and build: once the edits are written, the edits not kept are dropped and the
    instruction becomes a Plan revision with a Task for it, then a run."""

    edits: t.Sequence[KeptEdit | KeptEditParam] | None
    """The edits to keep; every edit still proposed when absent."""

    keys: list[str] | None
    """The items to keep as the Builder wrote them, by the key their delta names
    (`<node>/<kind>/<id>`): what a row of the Change's Spec tab sends. Added to `edits`."""

    version: str | None
    """The proposal's `version` as the person read it. Required to keep every edit (neither
    `edits` nor `keys`); when given, a proposal whose edits changed since (a run added some, a
    person dropped some) is refused, 409 `proposal_moved`, so nothing the person never saw is
    kept, nor dropped by "Keep and build"."""

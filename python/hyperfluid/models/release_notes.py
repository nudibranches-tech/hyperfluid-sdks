# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .line import Line
    from .requirements_tally import RequirementsTally


@dataclasses.dataclass(kw_only=True)
class ReleaseNotes(BaseModel):
    """The notes of a release (ADR-0060 D13.5), drafted from the Spec deltas of the Changes it
    carries, never from commit messages; editable, outside `content_hash`."""

    changed: list[Line]
    """Items modified."""

    database: str
    """What the release does to the data, from the migration ledger, in words (editable)."""

    fixed: list[Line]
    """The Examples `fix` Changes made pass."""

    for_users: list[Line]
    """What each Change's author wants users to know."""

    new: list[Line]
    """Needs and Screens added by `feature` Changes."""

    requirements: RequirementsTally

    withdrawn: list[Line]
    """`revert` Changes."""

    described: list[Line] | None = None
    """What `describe` Changes wrote into the Spec of what was already built: never New, since
    users already had it (UX revision 9.8). Absent in notes kept before it existed."""

    migrations: list[str] | None = None
    """The migrations the release runs, by file name: empty for none. Absent in notes recorded
    before it was kept, which read "not recorded", never "no migration"."""

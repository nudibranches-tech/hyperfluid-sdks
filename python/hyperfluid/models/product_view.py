# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change import Change
    from .change_summary import ChangeSummary
    from .coverage import Coverage
    from .node import Node
    from .release_summary import ReleaseSummary
    from .team import Team


@dataclasses.dataclass(kw_only=True)
class ProductView(BaseModel):
    """The `ProductView` object."""

    changes: list[Change]
    """The live Changes (drafts and in review), then the last 20 merged."""

    coverage: Coverage

    needs_owner: bool
    """The owner group is gone: approve, merge, release and pin refuse."""

    needs_steward: bool
    """A steward was required and its group is gone."""

    parts: list[Node]

    path: list[Node]
    """The ancestors, the root first."""

    product: Node

    releases: list[ReleaseSummary]
    """The last 20 releases."""

    my_draft: ChangeSummary | None = None

    owner: Team | None = None

    release_in_progress: ReleaseSummary | None = None

    steward: Team | None = None

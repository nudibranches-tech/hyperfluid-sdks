# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .node import Node
    from .team import Team


@dataclasses.dataclass(kw_only=True)
class YggNodeView(BaseModel):
    """A node with who owns it and where it sits."""

    children: list[Node]

    needs_owner: bool
    """The owner group is gone: approve, merge, release and pin refuse."""

    needs_steward: bool
    """A steward was required and its group is gone."""

    node: Node

    path: list[Node]
    """The ancestors, the root first."""

    owner: Team | None = None

    steward: Team | None = None

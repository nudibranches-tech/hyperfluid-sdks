# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .link_port import LinkPort


@dataclasses.dataclass(kw_only=True)
class EdgeLink(BaseModel):
    """The service link behind an edge."""

    created_at: datetime
    """When the console first registered the link. A dropped edge last seen
    before it predates the link."""

    ports: list[LinkPort]
    """The `(port, protocol)` pairs the link opens; empty until the operator
    resolved them."""

    ready: bool
    """The operator reports the link ready."""

    name: str | None = None
    """`None` when an end of the link is hidden from the caller: the name would
    spell it."""

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .fact_origin import FactOrigin
    from .link_kind import LinkKind


@dataclasses.dataclass(kw_only=True)
class ArchLink(BaseModel):
    """An arrow of the diagram."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    declared_in: FactOrigin

    from_: str
    """A part's slug, or `users`."""

    kind: LinkKind

    to: str
    """A part's slug, a database's or resource's id, or an Interface's key."""

    label: str | None = None
    """`:8000`, a version range."""

    product: str | None = None
    """`uses` another product's Interface: that product."""

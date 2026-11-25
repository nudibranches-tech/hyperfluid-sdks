# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .declared_kind import DeclaredKind


@dataclasses.dataclass(kw_only=True)
class DeclaredBy(BaseModel):
    """The declared object that allows an edge: what removing makes it stop."""

    kind: DeclaredKind

    name: str
    """The service link's name, or the exposed resource's name."""

    resource_kind: str | None = None
    """For a public endpoint, the resource that exposes it."""

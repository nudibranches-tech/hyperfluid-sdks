# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_source_kind import ArgocdSourceKind


@dataclasses.dataclass(kw_only=True)
class ArgocdRevisionOptionsResponse(BaseModel):
    """The names the revision of an application may be changed to."""

    branches: list[str]

    current: str
    """What the application tracks now."""

    kind: ArgocdSourceKind

    listable: bool
    """`false` when Argo CD refused to list: the client offers free text."""

    tags: list[str]

    versions: list[str]
    """Chart versions or OCI tags."""

    original: str | None = None
    """What it tracked before Hyperfluid changed it, while a change is open."""

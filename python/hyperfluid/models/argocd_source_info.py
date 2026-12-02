# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_source_kind import ArgocdSourceKind


@dataclasses.dataclass(kw_only=True)
class ArgocdSourceInfo(BaseModel):
    """The `ArgocdSourceInfo` object."""

    kind: ArgocdSourceKind

    multi_source: bool

    repo_url: str
    """Without userinfo, query or fragment."""

    target_revision: str

    chart: str | None = None

    original_revision: str | None = None

    path: str | None = None

    synced_revision: str | None = None

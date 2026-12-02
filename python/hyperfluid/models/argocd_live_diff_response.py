# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_resource_diff import ArgocdResourceDiff


@dataclasses.dataclass(kw_only=True)
class ArgocdLiveDiffResponse(BaseModel):
    """The `ArgocdLiveDiffResponse` object."""

    items: list[ArgocdResourceDiff]

    truncated: bool
    """Some resources or changes were left out to stay within the budget."""

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_project_warning import ArgocdProjectWarning


@dataclasses.dataclass(kw_only=True)
class ArgocdConnectionSummary(BaseModel):
    """The `ArgocdConnectionSummary` object."""

    host: str

    project: str

    project_warnings: list[ArgocdProjectWarning]

    ui_base_url: str

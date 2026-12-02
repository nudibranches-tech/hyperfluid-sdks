# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_error_code import ArgocdErrorCode
    from .argocd_project_warning import ArgocdProjectWarning
    from .argocd_version_warning import ArgocdVersionWarning


@dataclasses.dataclass(kw_only=True)
class ArgocdConnectionTestResponse(BaseModel):
    """The `ArgocdConnectionTestResponse` object."""

    ok: bool

    project_warnings: list[ArgocdProjectWarning]

    visible_applications: int

    argo_version: str | None = None

    error: ArgocdErrorCode | None = None

    tracking_method: str | None = None

    version_warning: ArgocdVersionWarning | None = None

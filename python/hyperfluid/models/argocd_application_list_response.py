# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_application_summary import ArgocdApplicationSummary
    from .argocd_connection_summary import ArgocdConnectionSummary
    from .argocd_counters import ArgocdCounters


@dataclasses.dataclass(kw_only=True)
class ArgocdApplicationListResponse(BaseModel):
    """The `ArgocdApplicationListResponse` object."""

    connection: ArgocdConnectionSummary

    counters: ArgocdCounters

    items: list[ArgocdApplicationSummary]

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_connection_changed_log import ArgocdConnectionChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventArgocdConnectionChangedVariant(BaseModel):
    """The organization's Argo CD connection was created, changed or removed (ADR-0081)."""

    data: ArgocdConnectionChangedLog

    type: t.Literal["argocd_connection_changed"] = "argocd_connection_changed"

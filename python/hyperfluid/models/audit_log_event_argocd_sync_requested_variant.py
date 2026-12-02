# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_sync_requested_log import ArgocdSyncRequestedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventArgocdSyncRequestedVariant(BaseModel):
    """A member asked Argo CD to sync an application."""

    data: ArgocdSyncRequestedLog

    type: t.Literal["argocd_sync_requested"] = "argocd_sync_requested"

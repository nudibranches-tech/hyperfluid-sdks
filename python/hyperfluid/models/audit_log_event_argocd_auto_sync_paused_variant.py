# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_auto_sync_paused_log import ArgocdAutoSyncPausedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventArgocdAutoSyncPausedVariant(BaseModel):
    """A member paused an Argo CD application's auto-sync."""

    data: ArgocdAutoSyncPausedLog

    type: t.Literal["argocd_auto_sync_paused"] = "argocd_auto_sync_paused"

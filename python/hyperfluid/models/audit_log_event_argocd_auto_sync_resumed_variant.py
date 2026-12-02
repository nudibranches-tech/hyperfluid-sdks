# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_auto_sync_resumed_log import ArgocdAutoSyncResumedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventArgocdAutoSyncResumedVariant(BaseModel):
    """A member resumed an Argo CD application's auto-sync."""

    data: ArgocdAutoSyncResumedLog

    type: t.Literal["argocd_auto_sync_resumed"] = "argocd_auto_sync_resumed"

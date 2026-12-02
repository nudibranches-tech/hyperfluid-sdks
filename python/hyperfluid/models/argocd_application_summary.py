# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_auto_sync import ArgocdAutoSync
    from .argocd_deployed_container_app import ArgocdDeployedContainerApp
    from .argocd_health_status import ArgocdHealthStatus
    from .argocd_operation_info import ArgocdOperationInfo
    from .argocd_origin import ArgocdOrigin
    from .argocd_read_only_reason import ArgocdReadOnlyReason
    from .argocd_revision_locked_reason import ArgocdRevisionLockedReason
    from .argocd_source_info import ArgocdSourceInfo
    from .argocd_sync_status import ArgocdSyncStatus


@dataclasses.dataclass(kw_only=True)
class ArgocdApplicationSummary(BaseModel):
    """The `ArgocdApplicationSummary` object."""

    auto_sync: ArgocdAutoSync

    container_apps: list[ArgocdDeployedContainerApp]

    health: ArgocdHealthStatus

    instance: str
    """Argo CD's instance name: `name`, or `<namespace>_<name>`."""

    name: str

    origin: ArgocdOrigin

    source: ArgocdSourceInfo

    sync: ArgocdSyncStatus

    ui_url: str
    """Link to the application in the Argo CD UI."""

    app_namespace: str | None = None

    operation: ArgocdOperationInfo | None = None

    read_only_reason: ArgocdReadOnlyReason | None = None

    revision_locked_reason: ArgocdRevisionLockedReason | None = None

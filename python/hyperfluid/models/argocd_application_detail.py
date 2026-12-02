# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_auto_sync import ArgocdAutoSync
    from .argocd_deployed_container_app import ArgocdDeployedContainerApp
    from .argocd_health_status import ArgocdHealthStatus
    from .argocd_last_sync import ArgocdLastSync
    from .argocd_notice import ArgocdNotice
    from .argocd_operation_info import ArgocdOperationInfo
    from .argocd_origin import ArgocdOrigin
    from .argocd_read_only_reason import ArgocdReadOnlyReason
    from .argocd_revision_locked_reason import ArgocdRevisionLockedReason
    from .argocd_revision_override import ArgocdRevisionOverride
    from .argocd_source_info import ArgocdSourceInfo
    from .argocd_sync_status import ArgocdSyncStatus


@dataclasses.dataclass(kw_only=True)
class ArgocdApplicationDetail(BaseModel):
    """The `ArgocdApplicationDetail` object."""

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

    can_delete: bool
    """Only a standalone application that is not read-only can be deleted."""

    app_namespace: str | None = None

    operation: ArgocdOperationInfo | None = None

    read_only_reason: ArgocdReadOnlyReason | None = None

    revision_locked_reason: ArgocdRevisionLockedReason | None = None

    last_sync: ArgocdLastSync | None = None

    notice: ArgocdNotice | None = None

    revision_override: ArgocdRevisionOverride | None = None

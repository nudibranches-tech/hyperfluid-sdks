# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ContainerAppVolumeUsageDto(BaseModel):
    """One persistent volume of a container app with its current fill."""

    claim_name: str
    """The `PersistentVolumeClaim` backing it (`<app>-<name>`)."""

    mount_path: str
    """Absolute mount path inside the container."""

    name: str
    """`spec.persistence[*].name` — the volume's logical name within the app."""

    size: str
    """Requested size, the K8s quantity the app was created with (e.g. `10Gi`)."""

    capacity_bytes: int | None = None
    """The filesystem's capacity in bytes — a little under `size`, the
    filesystem keeps its own overhead. `null` without a recent sample."""

    storage_class: str | None = None
    """StorageClass the claim was provisioned from; `null` when the cluster
    default applies."""

    usage_percent: float | None = None
    """`used / capacity` in percent; `null` when either side is unknown."""

    used_bytes: int | None = None
    """Bytes in use on the volume's filesystem. `null` without a recent
    sample — the kubelet only reports a volume while a pod has it mounted."""

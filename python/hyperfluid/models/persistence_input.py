# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PersistenceInput(BaseModel):
    """One persistent volume attached to the container.

    Lifecycle is coupled to the `ContainerApp` — deleting the app deletes the
    PVC, which in turn releases the PV per its StorageClass `reclaimPolicy`.
    PVCs are always `ReadWriteOnce`; `size` and `storageClass` are immutable
    after creation (volume expansion is out of scope for v1)."""

    mount_path: str
    """Absolute filesystem path inside the container, e.g. `/data`."""

    name: str
    """Logical name within the `ContainerApp`. Must be a DNS-1123 label
    fragment (lowercase letters, digits, hyphens; 1-50 chars; cannot start
    or end with a hyphen)."""

    size: str
    """K8s storage quantity, e.g. `"10Gi"`, `"500Mi"`."""

    storage_class: str | None | Unset = UNSET
    """StorageClass name. When omitted, the cluster default is used."""

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .persistence_access import PersistenceAccess, PersistenceAccessLiteral


@dataclasses.dataclass(kw_only=True)
class PersistenceInput(BaseModel):
    """One persistent volume attached to the container.

    Lifecycle is coupled to the `ContainerApp` — deleting the app deletes the
    PVC, which in turn releases the PV per its StorageClass `reclaimPolicy`.
    `size`, `storageClass` and `access` are immutable after creation (volume
    expansion is out of scope for v1)."""

    mount_path: str
    """Absolute filesystem path inside the container, e.g. `/data`."""

    name: str
    """Logical name within the `ContainerApp`. Must be a DNS-1123 label
    fragment (lowercase letters, digits, hyphens; 1-50 chars; cannot start
    or end with a hyphen)."""

    size: str
    """K8s storage quantity, e.g. `"10Gi"`, `"500Mi"`."""

    access: PersistenceAccess | PersistenceAccessLiteral | None | Unset = UNSET

    storage_class: str | None | Unset = UNSET
    """StorageClass name. When omitted, the cluster default is used."""


class _PersistenceInputParamRequired(t.TypedDict):
    mount_path: str
    """Absolute filesystem path inside the container, e.g. `/data`."""

    name: str
    """Logical name within the `ContainerApp`. Must be a DNS-1123 label
    fragment (lowercase letters, digits, hyphens; 1-50 chars; cannot start
    or end with a hyphen)."""

    size: str
    """K8s storage quantity, e.g. `"10Gi"`, `"500Mi"`."""


class PersistenceInputParam(_PersistenceInputParamRequired, total=False):
    """The JSON of :class:`PersistenceInput` as a dict, keyed by its JSON names: methods take either."""

    access: PersistenceAccess | PersistenceAccessLiteral | None

    storage_class: str | None
    """StorageClass name. When omitted, the cluster default is used."""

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

    restore_from: str | None | Unset = UNSET
    """A restore point (`GET /volume-backups`) of an app's volume to create this volume from.
    The restore is started before the app and holds the volume until it is done, so the app
    starts on the restored data. Needs `volume_backup:restore`; `400` when the volume is
    smaller than the point (`restore_size_bytes`) or `perReplica`, `409` when the point is
    not complete. Not stored in the app."""

    storage_class: str | None | Unset = UNSET
    """StorageClass name. When omitted, the cluster default is used. Under
    the `Enforced` volume catalogue the class must belong to a backend
    granted to the environment (else 422); prefer `volume_backend`.
    Mutually exclusive with `volume_backend`."""

    volume_backend: str | None | Unset = UNSET
    """Volume backend (a `VolumeBackend` id, from
    `GET /organizations/{id}/volume-backends`) to place the volume on.
    Omitted, the platform resolves the default at reconcile time and
    nothing is stored. Mutually exclusive with `storage_class`; `403` when
    the backend is not granted to the environment, `422` when it is not
    ready or does not serve this volume's access mode."""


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

    restore_from: str | None
    """A restore point (`GET /volume-backups`) of an app's volume to create this volume from.
    The restore is started before the app and holds the volume until it is done, so the app
    starts on the restored data. Needs `volume_backup:restore`; `400` when the volume is
    smaller than the point (`restore_size_bytes`) or `perReplica`, `409` when the point is
    not complete. Not stored in the app."""

    storage_class: str | None
    """StorageClass name. When omitted, the cluster default is used. Under
    the `Enforced` volume catalogue the class must belong to a backend
    granted to the environment (else 422); prefer `volume_backend`.
    Mutually exclusive with `volume_backend`."""

    volume_backend: str | None
    """Volume backend (a `VolumeBackend` id, from
    `GET /organizations/{id}/volume-backends`) to place the volume on.
    Omitted, the platform resolves the default at reconcile time and
    nothing is stored. Mutually exclusive with `storage_class`; `403` when
    the backend is not granted to the environment, `422` when it is not
    ready or does not serve this volume's access mode."""

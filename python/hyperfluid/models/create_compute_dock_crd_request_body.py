# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .auto_suspend_input import AutoSuspendInput, AutoSuspendInputParam
    from .compute_engine_input import ComputeEngineInput, ComputeEngineInputLiteral
    from .partition_input import PartitionInput, PartitionInputParam
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam


@dataclasses.dataclass(kw_only=True)
class CreateComputeDockCrdRequestBody(BaseModel):
    """The `CreateComputeDockCrdRequestBody` object."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot
    start or end with a hyphen."""

    partitions: t.Sequence[PartitionInput | PartitionInputParam]
    """Compute partitions. At least one is required."""

    accounting_enabled: bool | None = None
    """Whether to run `slurmdbd` accounting (`sacct` history). Off by default,
    and only honoured on a cluster whose operator is configured with an
    accounting database (ADR-0040)."""

    auto_suspend: AutoSuspendInput | AutoSuspendInputParam | None | Unset = UNSET

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in the CRD)."""

    enabled: bool | None = None
    """When false, the operator suspends the cluster. Defaults to true."""

    engine: ComputeEngineInput | ComputeEngineInputLiteral | None = None

    home_size: str | None = None
    """Shared `/home` volume size (K8s `Quantity`, e.g. `"20Gi"`)."""

    home_storage_class: str | None | Unset = UNSET
    """RWX StorageClass for `/home`. Falls back to the operator default.
    Under the `Enforced` volume catalogue the class must belong to a
    backend granted to the environment (else 422); prefer `volume_backend`.
    Mutually exclusive with `volume_backend`."""

    login_enabled: bool | None = None
    """Whether to run an SSH login node. Defaults to true."""

    login_replicas: int | None = None
    """Number of load-balanced login replicas."""

    oci_jobs: bool | None = None
    """Let jobs run inside their own OCI image via Pyxis/enroot
    (`srun --container-image=...`). Off by default (ADR-0041)."""

    rest_api_enabled: bool | None = None
    """Whether to run `slurmrestd` (REST submission). Defaults to true."""

    rest_api_replicas: int | None = None
    """Number of `slurmrestd` replicas."""

    tags: list[str] | None = None
    """User-defined tags (DB-only, not stored in the CRD)."""

    version: str | None | Unset = UNSET
    """Slinky image tag shared by all Slurm components. When omitted the
    operator uses its configured default."""

    volume_backend: str | None | Unset = UNSET
    """Volume backend (a `VolumeBackend` id, from
    `GET /organizations/{id}/volume-backends?product=ComputeDockHome`) for
    `/home`, which needs `ReadWriteMany`. Absent, the platform resolves
    the default when the dock is reconciled and nothing is stored. Mutually
    exclusive with `home_storage_class`; `403` when the backend is not
    granted to the environment, `422` when it is not ready or is not
    `ReadWriteMany`."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class _CreateComputeDockCrdRequestBodyParamRequired(t.TypedDict):
    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot
    start or end with a hyphen."""

    partitions: t.Sequence[PartitionInput | PartitionInputParam]
    """Compute partitions. At least one is required."""


class CreateComputeDockCrdRequestBodyParam(
    _CreateComputeDockCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateComputeDockCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    accounting_enabled: bool
    """Whether to run `slurmdbd` accounting (`sacct` history). Off by default,
    and only honoured on a cluster whose operator is configured with an
    accounting database (ADR-0040)."""

    auto_suspend: AutoSuspendInput | AutoSuspendInputParam | None

    description: str | None
    """Optional description (DB-only, not stored in the CRD)."""

    enabled: bool
    """When false, the operator suspends the cluster. Defaults to true."""

    engine: ComputeEngineInput | ComputeEngineInputLiteral

    home_size: str
    """Shared `/home` volume size (K8s `Quantity`, e.g. `"20Gi"`)."""

    home_storage_class: str | None
    """RWX StorageClass for `/home`. Falls back to the operator default.
    Under the `Enforced` volume catalogue the class must belong to a
    backend granted to the environment (else 422); prefer `volume_backend`.
    Mutually exclusive with `volume_backend`."""

    login_enabled: bool
    """Whether to run an SSH login node. Defaults to true."""

    login_replicas: int
    """Number of load-balanced login replicas."""

    oci_jobs: bool
    """Let jobs run inside their own OCI image via Pyxis/enroot
    (`srun --container-image=...`). Off by default (ADR-0041)."""

    rest_api_enabled: bool
    """Whether to run `slurmrestd` (REST submission). Defaults to true."""

    rest_api_replicas: int
    """Number of `slurmrestd` replicas."""

    tags: list[str]
    """User-defined tags (DB-only, not stored in the CRD)."""

    version: str | None
    """Slinky image tag shared by all Slurm components. When omitted the
    operator uses its configured default."""

    volume_backend: str | None
    """Volume backend (a `VolumeBackend` id, from
    `GET /organizations/{id}/volume-backends?product=ComputeDockHome`) for
    `/home`, which needs `ReadWriteMany`. Absent, the platform resolves
    the default when the dock is reconciled and nothing is stored. Mutually
    exclusive with `home_storage_class`; `403` when the backend is not
    granted to the environment, `422` when it is not ready or is not
    `ReadWriteMany`."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None

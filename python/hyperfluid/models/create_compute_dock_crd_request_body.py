# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .auto_suspend_input import AutoSuspendInput
    from .compute_engine_input import ComputeEngineInput
    from .partition_input import PartitionInput


@dataclasses.dataclass(kw_only=True)
class CreateComputeDockCrdRequestBody(BaseModel):
    """The `CreateComputeDockCrdRequestBody` object."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot
    start or end with a hyphen."""

    partitions: list[PartitionInput]
    """Compute partitions. At least one is required."""

    accounting_enabled: bool | None = None
    """Whether to run `slurmdbd` accounting (`sacct` history). Off by default,
    and only honoured on a cluster whose operator is configured with an
    accounting database (ADR-0040)."""

    auto_suspend: AutoSuspendInput | None | Unset = UNSET

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in the CRD)."""

    enabled: bool | None = None
    """When false, the operator suspends the cluster. Defaults to true."""

    engine: ComputeEngineInput | None = None

    home_size: str | None = None
    """Shared `/home` volume size (K8s `Quantity`, e.g. `"20Gi"`)."""

    home_storage_class: str | None | Unset = UNSET
    """RWX StorageClass for `/home`. Falls back to the operator default."""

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

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .container_app_metrics import ContainerAppMetrics
    from .container_app_port_input import ContainerAppPortInput
    from .custom_domain_input import CustomDomainInput
    from .custom_resource_input import CustomResourceInput
    from .env_var_input import EnvVarInput
    from .file_mount_input import FileMountInput
    from .persistence_input import PersistenceInput
    from .resource_mode import ResourceMode
    from .resource_tier import ResourceTier
    from .secret_ref_input import SecretRefInput


@dataclasses.dataclass(kw_only=True)
class PatchContainerAppCrdRequestBody(BaseModel):
    """The `PatchContainerAppCrdRequestBody` object."""

    clear_health_check: bool | None | Unset = UNSET
    """When `true`, removes any existing health check from the spec. Mutually
    exclusive with `health_check_path` / `health_check_port`: sending both
    returns a 400 Bad Request."""

    clear_metrics: bool | None | Unset = UNSET
    """When `true`, removes the metrics declaration. Mutually exclusive with
    `metrics`."""

    custom_domains: list[CustomDomainInput] | None | Unset = UNSET
    """Custom domains to expose the app on. PATCH semantics: `null` (omit)
    leaves existing entries alone; an empty array clears them; a non-empty
    array replaces the full list."""

    custom_resources: CustomResourceInput | None | Unset = UNSET

    enabled: bool | None | Unset = UNSET
    """Stop (`false`) or start (`true`) the application. `false` scales the
    workload to zero while keeping `replicas` in the spec; `true` runs that
    count again. Starting an app whose `replicas` is 0 (scaled down by hand)
    restores one replica unless `replicas` is set in the same call. Omit to
    leave the current value unchanged."""

    env: list[EnvVarInput] | None | Unset = UNSET

    expose_to_internet: bool | None | Unset = UNSET
    """When set, flips internet exposure on or off. `false` removes the platform
    host route and all custom-domain routes while keeping the ClusterIP Service.
    `true` restores them. Omit to leave the current value unchanged."""

    file_mounts: list[FileMountInput] | None | Unset = UNSET
    """Files to mount into the container. PATCH semantics: `null` (omit) leaves
    existing entries alone; an empty array clears them; a non-empty array
    replaces the full list. Subject to the same per-file and total inline
    size caps as `POST`."""

    health_check_path: str | None | Unset = UNSET

    health_check_port: int | None | Unset = UNSET

    image_pull_secrets: list[str] | None | Unset = UNSET
    """Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set."""

    image_repository: str | None | Unset = UNSET

    image_tag: str | None | Unset = UNSET

    metrics: ContainerAppMetrics | None | Unset = UNSET

    persistence: list[PersistenceInput] | None | Unset = UNSET
    """Persistent volumes attached to the container. PATCH semantics: `null`
    (omit) leaves existing entries alone; an empty array removes every
    entry from the spec; a non-empty array replaces the full list.

    Note: removing an entry does NOT delete the underlying PVC. The
    operator surfaces `PersistenceReady=False` (`OrphanPersistenceVolumes`)
    listing the now-unreferenced PVCs and leaves them intact so data is
    never lost by accident. The only way to release the volumes is to
    delete the `ContainerApp` itself, at which point owner-reference GC
    releases the underlying PVs per the StorageClass `reclaimPolicy`.

    `size` and `storageClass` are immutable per entry —
    the operator surfaces `PersistenceReady=False` (`ImmutablePersistenceChanged`)
    and refuses to apply the workload until the change is reverted. Adding
    or removing entries is allowed (subject to the orphan behavior above)."""

    port: int | None | Unset = UNSET
    """**Deprecated — use `ports`.** Ignored by the operator once the spec
    carries a non-empty `ports`."""

    ports: list[ContainerAppPortInput] | None | Unset = UNSET
    """Ports the container listens on. PATCH semantics: `null` (omit) leaves
    existing entries alone; an empty array clears them, falling back to the
    deprecated single `port`; a non-empty array replaces the full list."""

    replicas: int | None | Unset = UNSET

    resource_mode: ResourceMode | None | Unset = UNSET

    resource_tier: ResourceTier | None | Unset = UNSET

    resource_version: str | None | Unset = UNSET
    """If set, the patch will be rejected with 409 Conflict when the live object's
    resourceVersion differs. Recommended for any UI-driven edit to prevent
    silent last-write-wins on concurrent modifications."""

    secret_refs: list[SecretRefInput] | None | Unset = UNSET

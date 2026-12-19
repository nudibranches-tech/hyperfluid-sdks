# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .auth_spec import AuthSpec, AuthSpecParam
    from .autoscaling_spec import AutoscalingSpec, AutoscalingSpecParam
    from .bucket_ref_input import BucketRefInput, BucketRefInputParam
    from .container_app_metrics import ContainerAppMetrics, ContainerAppMetricsParam
    from .container_app_network_input import (
        ContainerAppNetworkInput,
        ContainerAppNetworkInputParam,
    )
    from .container_app_port_input import (
        ContainerAppPortInput,
        ContainerAppPortInputParam,
    )
    from .cron_job_input import CronJobInput, CronJobInputParam
    from .custom_domain_input import CustomDomainInput, CustomDomainInputParam
    from .custom_resource_input import CustomResourceInput, CustomResourceInputParam
    from .env_var_input import EnvVarInput, EnvVarInputParam
    from .file_mount_input import FileMountInput, FileMountInputParam
    from .image_source import ImageSource, ImageSourceParam
    from .init_container_input import InitContainerInput, InitContainerInputParam
    from .persistence_input import PersistenceInput, PersistenceInputParam
    from .placement_edit_dto import PlacementEditDto, PlacementEditDtoParam
    from .resource_mode import ResourceMode, ResourceModeLiteral
    from .resource_tier import ResourceTier, ResourceTierLiteral
    from .secret_ref_input import SecretRefInput, SecretRefInputParam
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam


@dataclasses.dataclass(kw_only=True)
class PatchContainerAppCrdRequestBody(BaseModel):
    """The `PatchContainerAppCrdRequestBody` object."""

    alert_on_sync_failure: bool | None | Unset = UNSET
    """Enable or disable the default "Git sync failed" alert rule of an app
    with a Git source. Omit to leave it unchanged."""

    args: list[str] | None | Unset = UNSET
    """Main container arguments. PATCH semantics: `null` (omit) leaves the
    current value alone; an empty array clears it back to the image's CMD;
    a non-empty array replaces it."""

    auth: AuthSpec | AuthSpecParam | None | Unset = UNSET

    autoscaling: AutoscalingSpec | AutoscalingSpecParam | None | Unset = UNSET

    bucket_refs: t.Sequence[BucketRefInput | BucketRefInputParam] | None | Unset = UNSET
    """Env vars resolved from a bucket of the organization. PATCH semantics:
    `null` (omit) leaves the bucket-sourced entries alone; an array (empty
    included) replaces them all. Admitted like the create's `bucket_refs`."""

    clear_auth: bool | None | Unset = UNSET
    """When `true`, turns sign-in off. Mutually exclusive with `auth`."""

    clear_autoscaling: bool | None | Unset = UNSET
    """When `true`, removes the autoscaling: the app runs `replicas` again.
    Mutually exclusive with `autoscaling`."""

    clear_cron_job: bool | None | Unset = UNSET
    """When `true`, turns a CronJob app back into a Deployment of one replica
    (the same body may set `replicas` and `autoscaling`), on the resources
    it had. Mutually exclusive with `cron_job`; 400 for an app that is not a
    CronJob."""

    clear_health_check: bool | None | Unset = UNSET
    """When `true`, removes any existing health check from the spec. Mutually
    exclusive with `health_check_path` / `health_check_port`: sending both
    returns a 400 Bad Request."""

    clear_metrics: bool | None | Unset = UNSET
    """When `true`, removes the metrics declaration. Mutually exclusive with
    `metrics`."""

    command: list[str] | None | Unset = UNSET
    """Main container entrypoint. PATCH semantics: `null` (omit) leaves the
    current value alone; an empty array clears it back to the image's
    ENTRYPOINT; a non-empty array replaces it."""

    confirm_volume_deletion: bool | None | Unset = UNSET
    """Must be `true` to lower the replica reservation (`replicas`, or
    `autoscaling.maxReplicas` for an autoscaled app) of an app with a
    `perReplica` volume: the volumes of the replicas above the new
    reservation are deleted once those replicas are gone, with their data.
    Without it such a patch is refused with 400. Stopping the app
    (`enabled: false`) keeps every volume and needs no confirmation."""

    cron_job: CronJobInput | CronJobInputParam | None | Unset = UNSET

    custom_domains: (
        t.Sequence[CustomDomainInput | CustomDomainInputParam] | None | Unset
    ) = UNSET
    """Custom domains to expose the app on. PATCH semantics: `null` (omit)
    leaves existing entries alone; an empty array clears them; a non-empty
    array replaces the full list."""

    custom_resources: CustomResourceInput | CustomResourceInputParam | None | Unset = (
        UNSET
    )

    enabled: bool | None | Unset = UNSET
    """Stop (`false`) or start (`true`) the application. `false` scales the
    workload to zero while keeping `replicas` in the spec; `true` runs that
    count again. Starting an app whose `replicas` is 0 (scaled down by hand)
    restores one replica unless `replicas` is set in the same call. Omit to
    leave the current value unchanged."""

    env: t.Sequence[EnvVarInput | EnvVarInputParam] | None | Unset = UNSET

    expose_to_internet: bool | None | Unset = UNSET
    """When set, flips internet exposure on or off. `false` removes the platform
    host route and all custom-domain routes while keeping the ClusterIP Service.
    `true` restores them. Omit to leave the current value unchanged."""

    file_mounts: t.Sequence[FileMountInput | FileMountInputParam] | None | Unset = UNSET
    """Files to mount into the container. PATCH semantics: `null` (omit) leaves
    existing entries alone; an empty array clears them; a non-empty array
    replaces the full list. Subject to the same per-file and total inline
    size caps as `POST`."""

    health_check_path: str | None | Unset = UNSET

    health_check_port: int | None | Unset = UNSET

    image_digest: str | None | Unset = UNSET
    """Pins the literal image to this content digest (`sha256:<64 lowercase
    hex>`): the pod runs `repository:tag@digest`. Sent with a new
    `image_repository` or `image_tag`, it pins the new image; a new image
    sent without it drops the old pin. Omit to leave the digest as the rest
    of the patch leaves it. Refused with 409 while a Git source is attached."""

    image_pull_secrets: list[str] | None | Unset = UNSET
    """Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set."""

    image_repository: str | None | Unset = UNSET
    """Refused with 409 while a Git source is attached: Git owns the image."""

    image_source: ImageSource | ImageSourceParam | None | Unset = UNSET

    image_tag: str | None | Unset = UNSET
    """Refused with 409 while a Git source is attached: Git owns the image."""

    init_containers: (
        t.Sequence[InitContainerInput | InitContainerInputParam] | None | Unset
    ) = UNSET
    """Init containers. PATCH semantics: `null` (omit) leaves existing entries
    alone, which is what protects a template-provisioned init container
    (e.g. Forgejo's `bootstrap-oidc`) from an unrelated edit; an empty
    array clears every entry; a non-empty array replaces the full list."""

    metrics: ContainerAppMetrics | ContainerAppMetricsParam | None | Unset = UNSET

    network: ContainerAppNetworkInput | ContainerAppNetworkInputParam | None | Unset = (
        UNSET
    )

    persistence: t.Sequence[PersistenceInput | PersistenceInputParam] | None | Unset = (
        UNSET
    )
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

    placement: PlacementEditDto | PlacementEditDtoParam | None | Unset = UNSET

    port: int | None | Unset = UNSET
    """**Deprecated — use `ports`.** On an app without `ports` it becomes the
    app's single `http` port; once the app has `ports` it is ignored. It is
    never written to the CR itself."""

    port_forward: bool | None | Unset = UNSET
    """Turn port forwarding (ADR-0062) on (`true`) or off (`false`) for this
    app: while on, principals holding `container_app:port_forward` on it can
    open tunnels to its TCP ports with `hfctl port-forward app/<slug> <port>`.
    Omit to leave it unchanged. `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform keeps the
    `container_apps_port_forward` rule off, and with 400 for an app that
    backs a dev workstation; `false` is always accepted."""

    ports: (
        t.Sequence[ContainerAppPortInput | ContainerAppPortInputParam] | None | Unset
    ) = UNSET
    """Ports the container listens on. PATCH semantics: `null` (omit) leaves
    existing entries alone; an array replaces the full list and drops the
    deprecated `port`, an empty one leaving the app listening on no port,
    which no other application or internet visitor can reach."""

    replicas: int | None | Unset = UNSET

    resource_mode: ResourceMode | ResourceModeLiteral | None | Unset = UNSET

    resource_tier: ResourceTier | ResourceTierLiteral | None | Unset = UNSET

    resource_version: str | None | Unset = UNSET
    """If set, the patch will be rejected with 409 Conflict when the live object's
    resourceVersion differs. Recommended for any UI-driven edit to prevent
    silent last-write-wins on concurrent modifications."""

    secret_refs: t.Sequence[SecretRefInput | SecretRefInputParam] | None | Unset = UNSET

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class PatchContainerAppCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchContainerAppCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    alert_on_sync_failure: bool | None
    """Enable or disable the default "Git sync failed" alert rule of an app
    with a Git source. Omit to leave it unchanged."""

    args: list[str] | None
    """Main container arguments. PATCH semantics: `null` (omit) leaves the
    current value alone; an empty array clears it back to the image's CMD;
    a non-empty array replaces it."""

    auth: AuthSpec | AuthSpecParam | None

    autoscaling: AutoscalingSpec | AutoscalingSpecParam | None

    bucket_refs: t.Sequence[BucketRefInput | BucketRefInputParam] | None
    """Env vars resolved from a bucket of the organization. PATCH semantics:
    `null` (omit) leaves the bucket-sourced entries alone; an array (empty
    included) replaces them all. Admitted like the create's `bucket_refs`."""

    clear_auth: bool | None
    """When `true`, turns sign-in off. Mutually exclusive with `auth`."""

    clear_autoscaling: bool | None
    """When `true`, removes the autoscaling: the app runs `replicas` again.
    Mutually exclusive with `autoscaling`."""

    clear_cron_job: bool | None
    """When `true`, turns a CronJob app back into a Deployment of one replica
    (the same body may set `replicas` and `autoscaling`), on the resources
    it had. Mutually exclusive with `cron_job`; 400 for an app that is not a
    CronJob."""

    clear_health_check: bool | None
    """When `true`, removes any existing health check from the spec. Mutually
    exclusive with `health_check_path` / `health_check_port`: sending both
    returns a 400 Bad Request."""

    clear_metrics: bool | None
    """When `true`, removes the metrics declaration. Mutually exclusive with
    `metrics`."""

    command: list[str] | None
    """Main container entrypoint. PATCH semantics: `null` (omit) leaves the
    current value alone; an empty array clears it back to the image's
    ENTRYPOINT; a non-empty array replaces it."""

    confirm_volume_deletion: bool | None
    """Must be `true` to lower the replica reservation (`replicas`, or
    `autoscaling.maxReplicas` for an autoscaled app) of an app with a
    `perReplica` volume: the volumes of the replicas above the new
    reservation are deleted once those replicas are gone, with their data.
    Without it such a patch is refused with 400. Stopping the app
    (`enabled: false`) keeps every volume and needs no confirmation."""

    cron_job: CronJobInput | CronJobInputParam | None

    custom_domains: t.Sequence[CustomDomainInput | CustomDomainInputParam] | None
    """Custom domains to expose the app on. PATCH semantics: `null` (omit)
    leaves existing entries alone; an empty array clears them; a non-empty
    array replaces the full list."""

    custom_resources: CustomResourceInput | CustomResourceInputParam | None

    enabled: bool | None
    """Stop (`false`) or start (`true`) the application. `false` scales the
    workload to zero while keeping `replicas` in the spec; `true` runs that
    count again. Starting an app whose `replicas` is 0 (scaled down by hand)
    restores one replica unless `replicas` is set in the same call. Omit to
    leave the current value unchanged."""

    env: t.Sequence[EnvVarInput | EnvVarInputParam] | None

    expose_to_internet: bool | None
    """When set, flips internet exposure on or off. `false` removes the platform
    host route and all custom-domain routes while keeping the ClusterIP Service.
    `true` restores them. Omit to leave the current value unchanged."""

    file_mounts: t.Sequence[FileMountInput | FileMountInputParam] | None
    """Files to mount into the container. PATCH semantics: `null` (omit) leaves
    existing entries alone; an empty array clears them; a non-empty array
    replaces the full list. Subject to the same per-file and total inline
    size caps as `POST`."""

    health_check_path: str | None

    health_check_port: int | None

    image_digest: str | None
    """Pins the literal image to this content digest (`sha256:<64 lowercase
    hex>`): the pod runs `repository:tag@digest`. Sent with a new
    `image_repository` or `image_tag`, it pins the new image; a new image
    sent without it drops the old pin. Omit to leave the digest as the rest
    of the patch leaves it. Refused with 409 while a Git source is attached."""

    image_pull_secrets: list[str] | None
    """Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set."""

    image_repository: str | None
    """Refused with 409 while a Git source is attached: Git owns the image."""

    image_source: ImageSource | ImageSourceParam | None

    image_tag: str | None
    """Refused with 409 while a Git source is attached: Git owns the image."""

    init_containers: t.Sequence[InitContainerInput | InitContainerInputParam] | None
    """Init containers. PATCH semantics: `null` (omit) leaves existing entries
    alone, which is what protects a template-provisioned init container
    (e.g. Forgejo's `bootstrap-oidc`) from an unrelated edit; an empty
    array clears every entry; a non-empty array replaces the full list."""

    metrics: ContainerAppMetrics | ContainerAppMetricsParam | None

    network: ContainerAppNetworkInput | ContainerAppNetworkInputParam | None

    persistence: t.Sequence[PersistenceInput | PersistenceInputParam] | None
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

    placement: PlacementEditDto | PlacementEditDtoParam | None

    port: int | None
    """**Deprecated — use `ports`.** On an app without `ports` it becomes the
    app's single `http` port; once the app has `ports` it is ignored. It is
    never written to the CR itself."""

    port_forward: bool | None
    """Turn port forwarding (ADR-0062) on (`true`) or off (`false`) for this
    app: while on, principals holding `container_app:port_forward` on it can
    open tunnels to its TCP ports with `hfctl port-forward app/<slug> <port>`.
    Omit to leave it unchanged. `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform keeps the
    `container_apps_port_forward` rule off, and with 400 for an app that
    backs a dev workstation; `false` is always accepted."""

    ports: t.Sequence[ContainerAppPortInput | ContainerAppPortInputParam] | None
    """Ports the container listens on. PATCH semantics: `null` (omit) leaves
    existing entries alone; an array replaces the full list and drops the
    deprecated `port`, an empty one leaving the app listening on no port,
    which no other application or internet visitor can reach."""

    replicas: int | None

    resource_mode: ResourceMode | ResourceModeLiteral | None

    resource_tier: ResourceTier | ResourceTierLiteral | None

    resource_version: str | None
    """If set, the patch will be rejected with 409 Conflict when the live object's
    resourceVersion differs. Recommended for any UI-driven edit to prevent
    silent last-write-wins on concurrent modifications."""

    secret_refs: t.Sequence[SecretRefInput | SecretRefInputParam] | None

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None

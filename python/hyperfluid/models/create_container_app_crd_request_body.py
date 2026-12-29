# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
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
    from .resource_mode import ResourceMode, ResourceModeLiteral
    from .resource_tier import ResourceTier, ResourceTierLiteral
    from .secret_ref_input import SecretRefInput, SecretRefInputParam
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class CreateContainerAppCrdRequestBody(BaseModel):
    """The `CreateContainerAppCrdRequestBody` object."""

    enabled: bool

    name: str
    """Display name shown in the console, at most 255 characters. Several apps
    may share one; only `slug` is unique."""

    alert_on_sync_failure: bool | None | Unset = UNSET
    """With `image_source`: whether to create the default "Git sync failed"
    alert rule. Absent means yes."""

    args: list[str] | None = None
    """Arguments passed to the main container's entrypoint. Empty (or omitted)
    keeps the image's CMD."""

    autoscaling: AutoscalingSpec | AutoscalingSpecParam | None | Unset = UNSET

    bucket_refs: t.Sequence[BucketRefInput | BucketRefInputParam] | None = None
    """Env vars resolved from a bucket of the organization (endpoint, name,
    credentials…). See `BucketRefInput`."""

    command: list[str] | None = None
    """Entrypoint of the main container. Empty (or omitted) keeps the image's
    ENTRYPOINT."""

    cron_job: CronJobInput | CronJobInputParam | None | Unset = UNSET

    custom_domains: t.Sequence[CustomDomainInput | CustomDomainInputParam] | None = None
    """Bring-your-own custom domains. Each FQDN's apex must have a `Verified`
    `DomainVerification` for the platform to provision a route + cert; otherwise
    the per-domain status sits in `PendingVerification` until the user completes
    ownership verification."""

    custom_resources: CustomResourceInput | CustomResourceInputParam | None | Unset = (
        UNSET
    )

    description: str | None | Unset = UNSET
    """Free-text description, at most 1000 characters. A blank value is the
    same as leaving it out."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    env: t.Sequence[EnvVarInput | EnvVarInputParam] | None = None

    expose_to_internet: bool | None = None
    """Whether to create internet-facing routes (platform host route and custom-domain
    routes) for this app. Defaults to `false` — new apps are private by default.
    When `false`, the platform keeps the ClusterIP Service so the app is still
    reachable in-cluster. Set to `true` to opt into a public endpoint explicitly."""

    file_mounts: t.Sequence[FileMountInput | FileMountInputParam] | None = None
    """Files to mount into the container at startup. Each entry is either an
    inline literal or a reference to a platform secret. Inline content is
    hard-capped at 8 KiB per file and 32 KiB total across all entries —
    file mounts are for small configs, not data."""

    health_check_path: str | None | Unset = UNSET

    health_check_port: int | None | Unset = UNSET

    image_digest: str | None | Unset = UNSET
    """Content digest (`sha256:<64 lowercase hex>`) that pins the literal
    image: the pod runs `image_repository:image_tag@image_digest`, so what
    runs is exactly what was built even if the tag moves. Refused with
    `image_source`, whose digest comes from `hyperfluid.toml`. Absent leaves
    the spec without a digest."""

    image_pull_secrets: list[str] | None = None
    """Names of secrets from the secret store to use as image pull secrets."""

    image_repository: str | None = None
    """Required unless `image_source` is set, and refused with it."""

    image_source: ImageSource | ImageSourceParam | None | Unset = UNSET

    image_tag: str | None = None
    """Required unless `image_source` is set, and refused with it."""

    init_containers: t.Sequence[InitContainerInput | InitContainerInputParam] | None = (
        None
    )
    """Init containers, run to completion (in order) before the main
    container starts. Each inherits the app's resolved env and persistent
    volumes by default. Capped at 4 entries."""

    metrics: ContainerAppMetrics | ContainerAppMetricsParam | None | Unset = UNSET

    network: ContainerAppNetworkInput | ContainerAppNetworkInputParam | None | Unset = (
        UNSET
    )

    persistence: t.Sequence[PersistenceInput | PersistenceInputParam] | None = None
    """Persistent volumes attached to the container. Capped at 8
    entries. PVCs are always `ReadWriteOnce`; `size` and `storageClass` are
    immutable after creation in v1 — volume expansion is not yet supported."""

    placement_group: str | None | Unset = UNSET
    """The placement group to run in, `shared-pool` included: id
    from `GET .../placement-groups?product=ContainerApp`. Absent takes the
    defaults, resolved by the platform when the app is created and never
    written into the app. A group that does not exist or that the
    organization may not use is refused with 422
    `PLACEMENT_GROUP_NOT_USABLE`; a volume that would land on storage not
    serving the group with 422 `STORAGE_NOT_SERVING`."""

    port: int | None | Unset = UNSET
    """**Deprecated — use `ports`.** With `ports` omitted, it becomes the
    app's single `http` port; it is never stored on the app itself."""

    port_forward: bool | None | Unset = UNSET
    """Port forwarding: `true` lets principals holding
    `container_app:port_forward` on this app open tunnels to its TCP ports
    with `hfctl port-forward app/<slug> <port>`. Omit, or `false`, to keep
    it off. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the
    platform administrator keeps the `container_apps_port_forward` rule off."""

    ports: (
        t.Sequence[ContainerAppPortInput | ContainerAppPortInputParam] | None | Unset
    ) = UNSET
    """Ports the container listens on. When present this replaces `port`.
    Omitted along with `port`, or empty, the app listens on no port, which
    no other application or internet visitor can reach; an empty array is
    refused beside `port`, and either is refused with a health check that
    has no port to probe.
    Only the primary port gets a public route; the others are reachable
    in-cluster through the app's Service."""

    replicas: int | None = None

    resource_mode: ResourceMode | ResourceModeLiteral | None | Unset = UNSET

    resource_tier: ResourceTier | ResourceTierLiteral | None | Unset = UNSET

    secret_refs: t.Sequence[SecretRefInput | SecretRefInputParam] | None = None

    slug: str | None | Unset = UNSET
    """The app's identifier, unique in its environment, used in its URL and
    Kubernetes resource names; it cannot change later. Lowercase letters,
    digits and single hyphens, not starting or ending with a hyphen, at most
    49 characters. Derived from `name` when omitted, so a `name` that is
    already a valid slug is used as is."""

    tags: list[str] | None = None
    """Tags shown on the app, under the platform tag rule: at most 20, none
    blank, each at most 64 bytes, none reserved for the platform."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class _CreateContainerAppCrdRequestBodyParamRequired(t.TypedDict):
    enabled: bool

    name: str
    """Display name shown in the console, at most 255 characters. Several apps
    may share one; only `slug` is unique."""


class CreateContainerAppCrdRequestBodyParam(
    _CreateContainerAppCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateContainerAppCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    alert_on_sync_failure: bool | None
    """With `image_source`: whether to create the default "Git sync failed"
    alert rule. Absent means yes."""

    args: list[str]
    """Arguments passed to the main container's entrypoint. Empty (or omitted)
    keeps the image's CMD."""

    autoscaling: AutoscalingSpec | AutoscalingSpecParam | None

    bucket_refs: t.Sequence[BucketRefInput | BucketRefInputParam]
    """Env vars resolved from a bucket of the organization (endpoint, name,
    credentials…). See `BucketRefInput`."""

    command: list[str]
    """Entrypoint of the main container. Empty (or omitted) keeps the image's
    ENTRYPOINT."""

    cron_job: CronJobInput | CronJobInputParam | None

    custom_domains: t.Sequence[CustomDomainInput | CustomDomainInputParam]
    """Bring-your-own custom domains. Each FQDN's apex must have a `Verified`
    `DomainVerification` for the platform to provision a route + cert; otherwise
    the per-domain status sits in `PendingVerification` until the user completes
    ownership verification."""

    custom_resources: CustomResourceInput | CustomResourceInputParam | None

    description: str | None
    """Free-text description, at most 1000 characters. A blank value is the
    same as leaving it out."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    env: t.Sequence[EnvVarInput | EnvVarInputParam]

    expose_to_internet: bool
    """Whether to create internet-facing routes (platform host route and custom-domain
    routes) for this app. Defaults to `false` — new apps are private by default.
    When `false`, the platform keeps the ClusterIP Service so the app is still
    reachable in-cluster. Set to `true` to opt into a public endpoint explicitly."""

    file_mounts: t.Sequence[FileMountInput | FileMountInputParam]
    """Files to mount into the container at startup. Each entry is either an
    inline literal or a reference to a platform secret. Inline content is
    hard-capped at 8 KiB per file and 32 KiB total across all entries —
    file mounts are for small configs, not data."""

    health_check_path: str | None

    health_check_port: int | None

    image_digest: str | None
    """Content digest (`sha256:<64 lowercase hex>`) that pins the literal
    image: the pod runs `image_repository:image_tag@image_digest`, so what
    runs is exactly what was built even if the tag moves. Refused with
    `image_source`, whose digest comes from `hyperfluid.toml`. Absent leaves
    the spec without a digest."""

    image_pull_secrets: list[str]
    """Names of secrets from the secret store to use as image pull secrets."""

    image_repository: str
    """Required unless `image_source` is set, and refused with it."""

    image_source: ImageSource | ImageSourceParam | None

    image_tag: str
    """Required unless `image_source` is set, and refused with it."""

    init_containers: t.Sequence[InitContainerInput | InitContainerInputParam]
    """Init containers, run to completion (in order) before the main
    container starts. Each inherits the app's resolved env and persistent
    volumes by default. Capped at 4 entries."""

    metrics: ContainerAppMetrics | ContainerAppMetricsParam | None

    network: ContainerAppNetworkInput | ContainerAppNetworkInputParam | None

    persistence: t.Sequence[PersistenceInput | PersistenceInputParam]
    """Persistent volumes attached to the container. Capped at 8
    entries. PVCs are always `ReadWriteOnce`; `size` and `storageClass` are
    immutable after creation in v1 — volume expansion is not yet supported."""

    placement_group: str | None
    """The placement group to run in, `shared-pool` included: id
    from `GET .../placement-groups?product=ContainerApp`. Absent takes the
    defaults, resolved by the platform when the app is created and never
    written into the app. A group that does not exist or that the
    organization may not use is refused with 422
    `PLACEMENT_GROUP_NOT_USABLE`; a volume that would land on storage not
    serving the group with 422 `STORAGE_NOT_SERVING`."""

    port: int | None
    """**Deprecated — use `ports`.** With `ports` omitted, it becomes the
    app's single `http` port; it is never stored on the app itself."""

    port_forward: bool | None
    """Port forwarding: `true` lets principals holding
    `container_app:port_forward` on this app open tunnels to its TCP ports
    with `hfctl port-forward app/<slug> <port>`. Omit, or `false`, to keep
    it off. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the
    platform administrator keeps the `container_apps_port_forward` rule off."""

    ports: t.Sequence[ContainerAppPortInput | ContainerAppPortInputParam] | None
    """Ports the container listens on. When present this replaces `port`.
    Omitted along with `port`, or empty, the app listens on no port, which
    no other application or internet visitor can reach; an empty array is
    refused beside `port`, and either is refused with a health check that
    has no port to probe.
    Only the primary port gets a public route; the others are reachable
    in-cluster through the app's Service."""

    replicas: int

    resource_mode: ResourceMode | ResourceModeLiteral | None

    resource_tier: ResourceTier | ResourceTierLiteral | None

    secret_refs: t.Sequence[SecretRefInput | SecretRefInputParam]

    slug: str | None
    """The app's identifier, unique in its environment, used in its URL and
    Kubernetes resource names; it cannot change later. Lowercase letters,
    digits and single hyphens, not starting or ending with a hyphen, at most
    49 characters. Derived from `name` when omitted, so a `name` that is
    already a valid slug is used as is."""

    tags: list[str]
    """Tags shown on the app, under the platform tag rule: at most 20, none
    blank, each at most 64 bytes, none reserved for the platform."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None

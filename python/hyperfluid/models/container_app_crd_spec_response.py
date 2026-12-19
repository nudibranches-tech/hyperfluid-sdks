# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .auth_spec import AuthSpec
    from .autoscaling_spec import AutoscalingSpec
    from .bucket_ref_spec_response import BucketRefSpecResponse
    from .container_app_auth_status import ContainerAppAuthStatus
    from .container_app_metrics import ContainerAppMetrics
    from .container_app_port_response import ContainerAppPortResponse
    from .cron_job_response import CronJobResponse
    from .custom_domain_response import CustomDomainResponse
    from .env_var_spec_response import EnvVarSpecResponse
    from .external_network_attachment import ExternalNetworkAttachment
    from .external_network_attachment_status import ExternalNetworkAttachmentStatus
    from .file_mount_response import FileMountResponse
    from .image_source import ImageSource
    from .image_source_status import ImageSourceStatus
    from .init_container_response import InitContainerResponse
    from .persistence_response import PersistenceResponse
    from .resource_mode import ResourceMode
    from .resource_tier import ResourceTier
    from .rightsizing_suggestion_response import RightsizingSuggestionResponse
    from .secret_ref_spec_response import SecretRefSpecResponse


@dataclasses.dataclass(kw_only=True)
class ContainerAppCrdSpecResponse(BaseModel):
    """The `ContainerAppCrdSpecResponse` object."""

    bucket_refs: list[BucketRefSpecResponse]

    custom_domains: list[CustomDomainResponse]

    enabled: bool

    env: list[EnvVarSpecResponse]

    expose_to_internet: bool
    """Whether internet-facing routes are enabled for this app. Reflects the live CRD
    value so the edit dialog can prefill the current state."""

    file_mounts: list[FileMountResponse]

    image_pull_secrets: list[str]

    image_repository: str

    image_tag: str

    persistence: list[PersistenceResponse]

    ports: list[ContainerAppPortResponse]
    """Every port the app publishes, with the deprecated single-`port` form
    already folded in — an app that has never been edited since `ports`
    landed still reports one entry here."""

    replicas: int
    """Replicas of a Deployment app; 0 for a CronJob app, which keeps none
    running between its runs."""

    resource_mode: ResourceMode

    resource_version: str
    """Opaque concurrency token for this object's **spec**, to be round-tripped
    verbatim as `resource_version` in PATCH requests; the server returns 409
    Conflict when someone else has edited the spec in the meantime.

    It carries `metadata.generation`, not `metadata.resourceVersion`, and
    the difference is the whole point: the operator writes `.status` on
    every reconcile, which bumps `resourceVersion` without touching the
    spec. Keying the check on `resourceVersion` meant a busy app — a
    crashlooping one reconciles every few seconds — invalidated the token
    between the read and the user pressing Save, so the edit was rejected
    as a conflict with a change that had never happened. `generation`
    advances only when `.spec` does, which is exactly the thing two editors
    can race on. The field name is kept for wire compatibility; treat the
    value as opaque."""

    secret_refs: list[SecretRefSpecResponse]

    tag_is_floating: bool
    """Whether `image_tag` is a floating tag (`latest`, or a bare major or
    major.minor tag like `15`/`15.0`) that the upstream image can re-push
    under the same name. A tag like that never really pins a build: later
    patches, security fixes included, can land under it silently.
    Computed on the server, so clients never need their own copy of this
    check."""

    alert_on_sync_failure: bool | None = None
    """With `image_source`: whether the default "Git sync failed" alert rule
    is wanted."""

    args: list[str] | None = None
    """Main container arguments override. Empty = the image's CMD."""

    auth: AuthSpec | None = None

    auth_status: ContainerAppAuthStatus | None = None

    autoscaling: AutoscalingSpec | None = None

    bonus_cpu_millis: int | None = None
    """The free burst above the sold envelope, in millicores
    (`cpu_limit millis - entitlement_cpu_millis`), read directly off the live
    `cpu_limit`/entitlement — not re-derived from `CaasTierConfig` ratios, which
    would be undefined for a `resource_tier: null` app. `None` when the spec
    renders no explicit CPU limit (nothing to compute a ceiling from) or failed
    to parse."""

    command: list[str] | None = None
    """Main container entrypoint override. Empty = the image's ENTRYPOINT."""

    cpu_limit: str | None = None

    cpu_request: str | None = None

    cron_job: CronJobResponse | None = None

    entitlement_cpu_millis: int | None = None
    """What this app's live CRD spec sells, in millicores — `resources.entitlement.cpu`
    via `footprint_from_spec` (ADR-0012 `× replicas`), with the same pre-#3628
    fallback to `resources.requests.cpu` `footprint_from_spec` applies. Populated
    even when `resource_tier` is `None` (a legacy CRD or a custom entitlement that
    doesn't match any tier on the table exactly) — self-sufficient for the detail
    screen so it never has to invent a sold number from the catalog (#3631).
    `None` only when the live spec itself failed to parse."""

    external_networks: list[ExternalNetworkAttachment] | None = None
    """The external networks (ADR-0093) the app is attached to, as written in
    `spec.network.externalNetworks`. Absent when none."""

    external_networks_status: list[ExternalNetworkAttachmentStatus] | None = None
    """What the operator observes of each attachment
    (`status.externalNetworks`): the range carved, the pods' addresses, the
    rules digest and the `Attached` condition. Absent until it reports."""

    health_check_path: str | None = None

    health_check_port: int | None = None

    image_digest: str | None = None
    """Digest the main image is pinned to, when there is one."""

    image_source: ImageSource | None = None

    image_source_status: ImageSourceStatus | None = None

    init_containers: list[InitContainerResponse] | None = None
    """Init containers, run to completion (in order) before the main
    container starts. Defaults to empty so a newer hfctl (or any other
    generated client) talking to a server that predates this field does
    not fail to deserialize the response."""

    memory_limit: str | None = None

    memory_limit_bytes: int | None = None
    """`memory_limit` as exact bytes — the ceiling a replica is killed at.
    Equal to `memory_request_bytes` for every tier (RAM gets no burst
    headroom: it is incompressible, so headroom above the reservation
    would only make the pod evictable under pressure); reported separately
    so a spec where the two do differ is shown as it is. `None` when the
    spec declares no memory limit or the quantity failed to parse."""

    memory_request: str | None = None

    memory_request_bytes: int | None = None
    """`memory_request` as exact bytes — what this replica is guaranteed, and
    (under the tier model, where memory `limit == request`) what was sold.
    Same rationale as `entitlement_cpu_millis`: the detail screen draws
    live working-set bytes against this figure, so it is handed over in
    the metric's own unit instead of as a `"256Mi"` string the frontend
    would have to parse. `None` when the spec declares no memory request
    or the quantity failed to parse."""

    metrics: ContainerAppMetrics | None = None

    placement_group: str | None = None
    """The placement group the owner chose (ADR-0070 D5), `spec.placementGroup`.
    `None`: the app takes the defaults (where it runs is in the app's
    `placement`)."""

    port: int | None = None
    """**Deprecated — read `ports`.** The primary port, or the raw
    `network.port` for an app that predates `ports`. `null` once neither
    exists — a raw TCP/UDP app has no port to single out."""

    port_forward: bool | None = None
    """Whether port forwarding (`spec.portForward`, ADR-0062) is on for this
    app: principals holding `container_app:port_forward` on it can open
    tunnels to its TCP ports. Tunnels open only while the platform's rules
    allow them too (`port_forward_allowed`). Absent (an older console)
    reads as off."""

    port_forward_allowed: bool | None = None
    """Whether the platform allows port forwarding for this app's
    organization: the effective `container_apps_port_forward` security
    rule, which folds in the platform-wide `port_forward` rule and the
    availability. Off means a platform administrator must allow it before
    the owner's flag (`port_forward`) can take effect. Read-only, never
    accepted as input. An older console does not send it."""

    resource_tier: ResourceTier | None = None

    rightsizing: RightsizingSuggestionResponse | None = None

    volume_backup_enabled: bool | None = None
    """Whether the app's volumes are backed up (ADR-0063 D2): its `volumeBackup` choice, or
    always for the source-control forge."""

    volume_backup_target: str | None = None
    """The backup target (its name) the app's volume points go to, `null` for the platform's
    placement. Never set for the source-control forge."""

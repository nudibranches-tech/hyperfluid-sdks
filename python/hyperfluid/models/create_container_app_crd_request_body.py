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
class CreateContainerAppCrdRequestBody(BaseModel):
    """The `CreateContainerAppCrdRequestBody` object."""

    enabled: bool

    image_repository: str

    image_tag: str

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""

    custom_domains: list[CustomDomainInput] | None = None
    """Bring-your-own custom domains. Each FQDN's apex must have a `Verified`
    `DomainVerification` for the operator to provision a route + cert; otherwise
    the per-domain status sits in `PendingVerification` until the user completes
    ownership verification."""

    custom_resources: CustomResourceInput | None | Unset = UNSET

    env: list[EnvVarInput] | None = None

    expose_to_internet: bool | None = None
    """Whether to create internet-facing routes (platform host route and custom-domain
    routes) for this app. Defaults to `false` — new apps are private by default.
    When `false`, the operator keeps the ClusterIP Service so the app is still
    reachable in-cluster. Set to `true` to opt into a public endpoint explicitly."""

    file_mounts: list[FileMountInput] | None = None
    """Files to mount into the container at startup. Each entry is either an
    inline literal or a reference to a platform secret. Inline content is
    hard-capped at 8 KiB per file and 32 KiB total across all entries —
    file mounts are for small configs, not data."""

    health_check_path: str | None | Unset = UNSET

    health_check_port: int | None | Unset = UNSET

    image_pull_secrets: list[str] | None = None
    """Names of secrets from the secret store to use as image pull secrets."""

    metrics: ContainerAppMetrics | None | Unset = UNSET

    persistence: list[PersistenceInput] | None = None
    """Persistent volumes attached to the container. Each entry is reconciled
    into a `PersistentVolumeClaim` owned by the `ContainerApp`. Capped at 8
    entries. PVCs are always `ReadWriteOnce`; `size` and `storageClass` are
    immutable after creation in v1 — volume expansion is not yet supported."""

    port: int | None | Unset = UNSET
    """**Deprecated — use `ports`.** Written to the CR only when supplied, so
    a request that omits it leaves the field off the spec entirely."""

    ports: list[ContainerAppPortInput] | None = None
    """Ports the container listens on. When non-empty this replaces `port`.
    Only the primary port gets a public route; the others are reachable
    in-cluster through the app's Service."""

    replicas: int | None = None

    resource_mode: ResourceMode | None | Unset = UNSET

    resource_tier: ResourceTier | None | Unset = UNSET

    secret_refs: list[SecretRefInput] | None = None

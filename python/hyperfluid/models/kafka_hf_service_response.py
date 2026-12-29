# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .effective_volume_backend import EffectiveVolumeBackend
    from .kafka_authorization_mode_dto import KafkaAuthorizationModeDto
    from .kafka_external_access_mode_dto import KafkaExternalAccessModeDto
    from .kafka_external_listener_dto import KafkaExternalListenerDto
    from .kafka_node_pool_migration_response import KafkaNodePoolMigrationResponse
    from .kafka_size_preset_dto import KafkaSizePresetDto
    from .workload_egress import WorkloadEgress
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class KafkaHfServiceResponse(BaseModel):
    """The `KafkaHFServiceResponse` object."""

    authorization: KafkaAuthorizationModeDto

    broker_replicas: int
    """The broker count the platform resolves for the cluster (the request's value, else the
    `size` preset's, else the legacy one)."""

    created_at: datetime

    description: str

    harbor_id: UUID

    id: UUID

    min_insync_replicas: int
    """Resolved like `broker_replicas`."""

    name: str

    replication_factor: int
    """Resolved like `broker_replicas`."""

    schema_registry_enabled: bool
    """Resolved like `broker_replicas` (absent: on)."""

    slug: str

    status: str

    storage_size_gb: int
    """Resolved like `broker_replicas`."""

    updated_at: datetime

    bootstrap_servers: str | None = None

    bundle_stale: bool | None = None
    """The cluster has not refreshed its access rules for over 2 minutes; past 15 minutes it denies
    everything. Filled on the detail `GET` only; `false` on lists."""

    cluster_ca_available: bool | None = None
    """Whether the cluster CA certificate is published (`GET .../cluster-ca` answers 200).
    Filled on the detail `GET` only; `false` on lists."""

    consumer_lag_metrics: bool | None = None

    cpu_limit: str | None = None

    cpu_request: str | None = None

    cruise_control: bool | None = None

    effective_volume_backend: EffectiveVolumeBackend | None = None

    egress: WorkloadEgress | None = None

    egress_status: WorkloadEgressStatus | None = None

    explicit_sizing: list[str] | None = None
    """The sizing fields the cluster sets explicitly, on top of `size` (or without one): any of
    `broker_replicas`, `storage_size_gb`, `replication_factor`, `min_insync_replicas`,
    `cpu_request`, `cpu_limit`, `memory_request`, `memory_limit`. An override wins over the
    preset, so a cluster with `size` and a non-empty list is not the preset's size: the
    console shows it as custom. Choosing a preset clears them."""

    external_access_mode: KafkaExternalAccessModeDto | None = None

    external_bootstrap_servers: str | None = None

    external_listener: KafkaExternalListenerDto | None = None

    internal_bootstrap_servers: str | None = None

    keycloak_client_id: str | None = None

    memory_limit: str | None = None

    memory_request: str | None = None

    node_pool_legacy: bool | None = None
    """Whether the brokers still run on the legacy `brokers` node pool. Filled on the detail
    `GET` only; `false` on lists."""

    node_pool_migration: KafkaNodePoolMigrationResponse | None = None

    opa_uri: str | None = None

    refreshed_at: datetime | None = None

    schema_registry_url: str | None = None

    size: KafkaSizePresetDto | None = None

    tiered_storage: bool | None = None

    token_issuer_endpoint: str | None = None

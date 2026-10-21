# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .condition_view import ConditionView


@dataclasses.dataclass(kw_only=True)
class OrgStorageView(BaseModel):
    """The `OrgStorageView` object."""

    bucket_index_max_shards: int

    default_per_bucket_quota_gb: int

    freeze_writes: bool

    name: str

    namespace: str

    ready: bool

    replication_size: int

    rgw_instances: int

    storage_quota_gb: int

    conditions: list[ConditionView] | None = None
    """Full set of `.status.conditions` from the OrgStorage CRD, surfaced
    to the UI so operators can see per-subsystem state
    (CephObjectStore, OPA, organization, STS role)."""

    opa_endpoint: str | None = None

    organization_id: UUID | None = None

    s3_gateway_endpoint: str | None = None
    """External HTTPS endpoint of the per-org s0 gateway — the org's only
    path to object storage (ADR-0048 Amendment 1: s0 is mandatory). `None`
    until the operator's first reconcile publishes it. Replaces the RGW
    endpoint this field used to carry (`hfctl storage get`'s data source;
    decommission PR 5e)."""

    storage_namespace: str | None = None

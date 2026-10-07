# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RegistryResponse(BaseModel):
    """The `registries` row returned by both the internal (operator) and external
    (UI) registry routes. Defined once here to avoid the `RegistryResponse` /
    `RegistryCrdResponse` split that previously existed across the bridge and
    external create handlers — both structs had identical fields and identical
    `From<domain::Registry>` impls.

    `is_ready` and `external_endpoint` are operator-synced status fields
    (persisted via the internal `update_registry_status` endpoint). External
    read handlers (list, get) serve these from the DB — never from the K8s API
    server (CLAUDE.md operator architecture rule).

    Referenced in both `InternalRegistriesApi` and `ExternalRegistriesApi`
    OpenAPI component schemas; utoipa deduplicates by schema name so the single
    `RegistryResponse` definition is emitted once in each generated spec."""

    created_at: datetime

    harbor_id: UUID
    """Harbor that owns this registry (one-per-harbor, ADR-0014 §Scoping)."""

    id: UUID

    is_ready: bool
    """`true` once the Registry reconciler stamps `Ready=True`."""

    name: str

    organization_id: UUID

    registry_base_domain: str

    slug: str

    updated_at: datetime

    external_endpoint: str | None = None
    """The external registry host once the reconciler reconciles the
    Gateway/HTTPRoute — the per-org subdomain `<org>.rg.<base-domain>`
    (ADR-0014 §Scoping amendment). `None` until ready."""

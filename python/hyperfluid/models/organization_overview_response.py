# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_overview_response import ResourceOverviewResponse


@dataclasses.dataclass(kw_only=True)
class OrganizationOverviewResponse(BaseModel):
    """Per-service resource overview for an organization's home page.

    One indexed `COUNT(*)` (plus the distinct harbor slugs) per service in a
    single query, plus a K8s list for model servings (no DB table), so the home
    page loads its deployed-services grid in one request. Each card links into a
    harbor that actually holds the resource (see [`ResourceOverviewResponse`])."""

    ai_agents: ResourceOverviewResponse

    app_instances: ResourceOverviewResponse

    catalogs: ResourceOverviewResponse

    container_apps: ResourceOverviewResponse

    dashboards: ResourceOverviewResponse

    databases: ResourceOverviewResponse

    dev_workstations: ResourceOverviewResponse

    key_value_caches: ResourceOverviewResponse

    message_queues: ResourceOverviewResponse

    model_servings: ResourceOverviewResponse

    nextflow: ResourceOverviewResponse

    pipelines: ResourceOverviewResponse

    rabbitmqs: ResourceOverviewResponse

    registry_projects: ResourceOverviewResponse

    sql_clusters: ResourceOverviewResponse

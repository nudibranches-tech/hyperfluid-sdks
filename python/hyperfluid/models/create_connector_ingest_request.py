# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreateConnectorIngestRequest(BaseModel):
    """Connector-based ingest pipeline request: run an opendata connector and load
    the result into an Iceberg table in the Trino catalog of the destination
    data container (`data_container_id`)."""

    connector_slug: str
    """Connector slug, e.g. `"world_bank"` or `"overture_places"`."""

    data_container_id: UUID
    """Destination Iceberg data container UUID; its Trino catalog receives the
    table the connector data is loaded into."""

    params: dict[str, t.Any]
    """Connector-specific parameters as a JSON object.
    The shape is described by the connector's `params_schema` field from the
    `/api/v1/opendata/connectors` endpoint."""

    pipeline: PipelineMetadata | PipelineMetadataParam

    schema_name: str
    """Trino schema name for the destination table."""

    table_name: str
    """Trino table name to create (full-refresh each run)."""


class CreateConnectorIngestRequestParam(t.TypedDict):
    """The JSON of :class:`CreateConnectorIngestRequest` as a dict, keyed by its JSON names: methods take either."""

    connector_slug: str
    """Connector slug, e.g. `"world_bank"` or `"overture_places"`."""

    data_container_id: UUID
    """Destination Iceberg data container UUID; its Trino catalog receives the
    table the connector data is loaded into."""

    params: dict[str, t.Any]
    """Connector-specific parameters as a JSON object.
    The shape is described by the connector's `params_schema` field from the
    `/api/v1/opendata/connectors` endpoint."""

    pipeline: PipelineMetadata | PipelineMetadataParam

    schema_name: str
    """Trino schema name for the destination table."""

    table_name: str
    """Trino table name to create (full-refresh each run)."""

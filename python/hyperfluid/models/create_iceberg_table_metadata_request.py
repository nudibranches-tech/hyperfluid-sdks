# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .iceberg_column_definition import IcebergColumnDefinition
    from .medallion_tier import MedallionTier


@dataclasses.dataclass(kw_only=True)
class CreateIcebergTableMetadataRequest(BaseModel):
    """Request to create Iceberg table metadata.

    The modern flow is structured: the client sends `columns`,
    `medallion_tier`, and optional partitioning/sort/properties; the backend
    generates the DDL, executes it, saves metadata, and materializes the
    TrinoTable CRD from the same structured input.

    `ddl_statement` is kept as an optional backward-compatibility field for
    callers that still generate DDL client-side. When both are present,
    structured fields win and `ddl_statement` is ignored."""

    description: str

    schema_id: UUID

    table_name: str

    columns: list[IcebergColumnDefinition] | None | Unset = UNSET

    ddl_statement: str | None | Unset = UNSET

    medallion_tier: MedallionTier | None | Unset = UNSET

    partition_by: list[str] | None | Unset = UNSET

    primary_key: list[str] | None | Unset = UNSET

    sort_order: list[str] | None | Unset = UNSET

    table_properties: t.Any = UNSET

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
    """Request to create an Iceberg table. The backend renders the DDL from
    `columns`, saves the metadata and materializes the TrinoTable CRD from the
    same input. `columns` is required: a request without it gets a 400."""

    description: str

    schema_id: UUID

    table_name: str

    columns: list[IcebergColumnDefinition] | None | Unset = UNSET

    ddl_statement: str | None | Unset = UNSET
    """Ignored: the DDL is rendered from `columns`.

    .. deprecated:: This field is deprecated."""

    medallion_tier: MedallionTier | None | Unset = UNSET

    partition_by: list[str] | None | Unset = UNSET

    primary_key: list[str] | None | Unset = UNSET

    sort_order: list[str] | None | Unset = UNSET

    table_properties: t.Any = UNSET

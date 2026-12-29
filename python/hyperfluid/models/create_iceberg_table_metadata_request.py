# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .iceberg_column_definition import (
        IcebergColumnDefinition,
        IcebergColumnDefinitionParam,
    )
    from .medallion_tier import MedallionTier, MedallionTierLiteral


@dataclasses.dataclass(kw_only=True)
class CreateIcebergTableMetadataRequest(BaseModel):
    """Request to create an Iceberg table. `columns` is required: a request without it gets a 400."""

    description: str

    schema_id: UUID
    """The schema's `id` as listed. The nil id listed for a schema the console
    never registered is accepted along with `schema_name`."""

    table_name: str

    columns: (
        t.Sequence[IcebergColumnDefinition | IcebergColumnDefinitionParam]
        | None
        | Unset
    ) = UNSET

    ddl_statement: str | None | Unset = UNSET
    """Ignored: the DDL is rendered from `columns`.

    .. deprecated:: This field is deprecated."""

    medallion_tier: MedallionTier | MedallionTierLiteral | None | Unset = UNSET

    partition_by: list[str] | None | Unset = UNSET

    primary_key: list[str] | None | Unset = UNSET

    schema_name: str | None | Unset = UNSET
    """Required when `schema_id` is nil, ignored otherwise."""

    sort_order: list[str] | None | Unset = UNSET

    table_properties: t.Any = UNSET


class _CreateIcebergTableMetadataRequestParamRequired(t.TypedDict):
    description: str

    schema_id: UUID
    """The schema's `id` as listed. The nil id listed for a schema the console
    never registered is accepted along with `schema_name`."""

    table_name: str


class CreateIcebergTableMetadataRequestParam(
    _CreateIcebergTableMetadataRequestParamRequired, total=False
):
    """The JSON of :class:`CreateIcebergTableMetadataRequest` as a dict, keyed by its JSON names: methods take either."""

    columns: t.Sequence[IcebergColumnDefinition | IcebergColumnDefinitionParam] | None

    ddl_statement: str | None
    """Ignored: the DDL is rendered from `columns`."""

    medallion_tier: MedallionTier | MedallionTierLiteral | None

    partition_by: list[str] | None

    primary_key: list[str] | None

    schema_name: str | None
    """Required when `schema_id` is nil, ignored otherwise."""

    sort_order: list[str] | None

    table_properties: t.Any

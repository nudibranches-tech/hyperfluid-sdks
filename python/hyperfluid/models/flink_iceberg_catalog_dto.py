# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkIcebergCatalogDto(BaseModel):
    """An Iceberg catalog of a data dock of the same harbor."""

    catalog_name: str

    data_dock_id: UUID


class FlinkIcebergCatalogDtoParam(t.TypedDict):
    """The JSON of :class:`FlinkIcebergCatalogDto` as a dict, keyed by its JSON names: methods take either."""

    catalog_name: str

    data_dock_id: UUID

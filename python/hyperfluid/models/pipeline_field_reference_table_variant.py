# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PipelineFieldReferenceTableVariant(BaseModel):
    """One Iceberg table, in the data container its catalog belongs to."""

    data_container_id: UUID

    kind: t.Literal["table"] = "table"

    schema: str

    table: str

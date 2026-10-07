# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sensitivity_level import SensitivityLevel


@dataclasses.dataclass(kw_only=True)
class CreateTableClassificationBody(BaseModel):
    """Request to create a table classification."""

    data_dock_id: UUID

    sensitivity: SensitivityLevel

    table_fqdn: str
    """Fully qualified table name: "catalog.schema.table" """

    compliance_tags: list[str] | None = None

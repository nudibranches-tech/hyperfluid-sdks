# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sensitivity_level import SensitivityLevel, SensitivityLevelLiteral


@dataclasses.dataclass(kw_only=True)
class CreateTableClassificationBody(BaseModel):
    """Request to create a table classification."""

    data_dock_id: UUID

    sensitivity: SensitivityLevel | SensitivityLevelLiteral

    table_fqdn: str
    """Fully qualified table name: "catalog.schema.table" """

    compliance_tags: list[str] | None = None


class _CreateTableClassificationBodyParamRequired(t.TypedDict):
    data_dock_id: UUID

    sensitivity: SensitivityLevel | SensitivityLevelLiteral

    table_fqdn: str
    """Fully qualified table name: "catalog.schema.table" """


class CreateTableClassificationBodyParam(
    _CreateTableClassificationBodyParamRequired, total=False
):
    """The JSON of :class:`CreateTableClassificationBody` as a dict, keyed by its JSON names: methods take either."""

    compliance_tags: list[str]

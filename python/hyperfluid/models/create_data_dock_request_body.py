# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_dock_kind_request import DataDockKindRequest


@dataclasses.dataclass(kw_only=True)
class CreateDataDockRequestBody(BaseModel):
    """The `CreateDataDockRequestBody` object."""

    connection_kind: DataDockKindRequest

    harbor_id: UUID

    name: str

    slug: str

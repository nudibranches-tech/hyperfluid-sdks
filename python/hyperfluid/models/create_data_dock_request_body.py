# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_dock_kind_request import DataDockKindRequest, DataDockKindRequestParam


@dataclasses.dataclass(kw_only=True)
class CreateDataDockRequestBody(BaseModel):
    """The `CreateDataDockRequestBody` object."""

    connection_kind: DataDockKindRequest | DataDockKindRequestParam

    harbor_id: UUID

    name: str

    slug: str


class CreateDataDockRequestBodyParam(t.TypedDict):
    """The JSON of :class:`CreateDataDockRequestBody` as a dict, keyed by its JSON names: methods take either."""

    connection_kind: DataDockKindRequest | DataDockKindRequestParam

    harbor_id: UUID

    name: str

    slug: str

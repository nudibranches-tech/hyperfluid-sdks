# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_op import DataOp, DataOpLiteral


@dataclasses.dataclass(kw_only=True)
class DataChange(BaseModel):
    """A change to the data a node stores."""

    entity: str

    node: str

    op: DataOp

    field: str | None = None


class _DataChangeParamRequired(t.TypedDict):
    entity: str

    node: str

    op: DataOp | DataOpLiteral


class DataChangeParam(_DataChangeParamRequired, total=False):
    """The JSON of :class:`DataChange` as a dict, keyed by its JSON names: methods take either."""

    field: str | None

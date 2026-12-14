# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .delta_op import DeltaOp, DeltaOpLiteral
    from .edge_type import EdgeType, EdgeTypeLiteral


@dataclasses.dataclass(kw_only=True)
class PlanEdge(BaseModel):
    """An edge the Change adds, removes or modifies."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    from_: str

    op: DeltaOp

    to: str

    type: EdgeType

    product: str | None = None

    range: str | None = None


_PlanEdgeParamRequired = t.TypedDict(
    "_PlanEdgeParamRequired",
    {
        "from": "str",
        "op": "DeltaOp | DeltaOpLiteral",
        "to": "str",
        "type": "EdgeType | EdgeTypeLiteral",
    },
)


class _PlanEdgeParamOptional(t.TypedDict, total=False):
    product: str | None
    range: str | None


class PlanEdgeParam(_PlanEdgeParamRequired, _PlanEdgeParamOptional):
    """The JSON of :class:`PlanEdge` as a dict, keyed by its JSON names: methods take either."""

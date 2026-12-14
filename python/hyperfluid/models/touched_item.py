# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .delta_op import DeltaOp, DeltaOpLiteral


@dataclasses.dataclass(kw_only=True)
class TouchedItem(BaseModel):
    """The `TouchedItem` object."""

    key: str

    op: DeltaOp

    hash_after: str | None = None

    hash_before: str | None = None


class _TouchedItemParamRequired(t.TypedDict):
    key: str

    op: DeltaOp | DeltaOpLiteral


class TouchedItemParam(_TouchedItemParamRequired, total=False):
    """The JSON of :class:`TouchedItem` as a dict, keyed by its JSON names: methods take either."""

    hash_after: str | None

    hash_before: str | None

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_op import EditOp


@dataclasses.dataclass(kw_only=True)
class DraftEventEntityVariant(BaseModel):
    """An entity of a capability: a kind of record the product keeps."""

    capability: str

    id: str

    label: str

    op: EditOp

    type: t.Literal["entity"] = "entity"

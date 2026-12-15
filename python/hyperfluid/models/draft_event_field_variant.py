# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_op import EditOp
    from .field_kind import FieldKind


@dataclasses.dataclass(kw_only=True)
class DraftEventFieldVariant(BaseModel):
    """A field of an entity."""

    capability: str

    entity: str

    id: str

    kind: FieldKind

    label: str

    op: EditOp

    required: bool

    type: t.Literal["field"] = "field"

    values: list[str]

    refers_to: str | None = None

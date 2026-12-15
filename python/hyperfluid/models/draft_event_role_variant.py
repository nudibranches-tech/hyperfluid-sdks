# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_op import EditOp
    from .spec_role import SpecRole


@dataclasses.dataclass(kw_only=True)
class DraftEventRoleVariant(BaseModel):
    """A Role of the product: who uses it and what they come to do. `role` is absent for a remove."""

    id: str

    op: EditOp

    type: t.Literal["role"] = "role"

    role: SpecRole | None = None

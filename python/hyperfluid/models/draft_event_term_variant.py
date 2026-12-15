# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_op import EditOp
    from .term import Term


@dataclasses.dataclass(kw_only=True)
class DraftEventTermVariant(BaseModel):
    """A word of the product. `term` is absent for a remove."""

    id: str

    op: EditOp

    type: t.Literal["term"] = "term"

    term: Term | None = None

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_op import EditOp


@dataclasses.dataclass(kw_only=True)
class DraftEventItemVariant(BaseModel):
    """An item of a capability, checked."""

    body: dict[str, t.Any]
    """The item: Need `{text, shall}`, Rule `{text}`, Access `{role, entity, actions}`, Example
    `{need, rules, title, given, when, then}`."""

    capability: str

    id: str

    kind: str
    """`need`, `rule`, `access` or `example`."""

    op: EditOp

    type: t.Literal["item"] = "item"

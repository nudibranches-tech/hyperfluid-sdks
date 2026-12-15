# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .item_edit import ItemEdit


@dataclasses.dataclass(kw_only=True)
class DescribeProposalItemVariant(BaseModel):
    """A Spec item, written like a person's edit."""

    edit: ItemEdit

    type: t.Literal["item"] = "item"

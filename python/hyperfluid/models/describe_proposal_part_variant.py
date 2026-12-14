# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .part_decl import PartDecl


@dataclasses.dataclass(kw_only=True)
class DescribeProposalPartVariant(BaseModel):
    """A Part, added to `nodes.yaml`."""

    part: PartDecl

    type: t.Literal["part"] = "part"

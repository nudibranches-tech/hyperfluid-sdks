# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .part_decl import PartDecl
    from .spec import Spec


@dataclasses.dataclass(kw_only=True)
class PartView(BaseModel):
    """A part with the Spec it holds."""

    part: PartDecl

    spec: Spec

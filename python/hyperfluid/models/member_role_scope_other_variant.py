# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MemberRoleScopeOtherVariant(BaseModel):
    """A scope path that names no environment of the organization."""

    scope_path: str

    type: t.Literal["other"] = "other"

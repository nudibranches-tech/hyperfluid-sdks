# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule import ApprovalRule


@dataclasses.dataclass(kw_only=True)
class ApprovalRulesResponse(BaseModel):
    """The `ApprovalRulesResponse` object."""

    rules: list[ApprovalRule]

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_rule_dto import EgressRuleDto


@dataclasses.dataclass(kw_only=True)
class EgressRequiredRuleDto(BaseModel):
    """Destinations the platform requires on every workload of the organization."""

    platform_rule: str

    rules: list[EgressRuleDto]

    description: str | None = None

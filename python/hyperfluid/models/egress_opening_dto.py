# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_opening_source_dto import EgressOpeningSourceDto
    from .egress_rule_dto import EgressRuleDto


@dataclasses.dataclass(kw_only=True)
class EgressOpeningDto(BaseModel):
    """Destinations the platform opened for this organization."""

    platform_rule: str

    required: bool

    rules: list[EgressRuleDto]

    source: EgressOpeningSourceDto

    description: str | None = None

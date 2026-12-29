# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_level_source_dto import EgressLevelSourceDto
    from .egress_rule_dto import EgressRuleDto


@dataclasses.dataclass(kw_only=True)
class LevelItemDto(BaseModel):
    """The `LevelItemDto` object."""

    applied: bool

    destination: str

    rule: EgressRuleDto

    source: EgressLevelSourceDto

    accepted_at: str | None = None

    accepted_by: str | None = None
    """Who wrote the organization's entry (an acceptance), when recorded."""

    expires_at: str | None = None

    reference: str | None = None
    """The platform rule the item comes from (`platform`,
    `platform_rule_reference`)."""

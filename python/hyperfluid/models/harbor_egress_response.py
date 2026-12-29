# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_level_report_dto import EgressLevelReportDto
    from .egress_list_dto import EgressListDto
    from .harbor_egress_entry_dto import HarborEgressEntryDto
    from .level_item_dto import LevelItemDto


@dataclasses.dataclass(kw_only=True)
class HarborEgressResponse(BaseModel):
    """The `HarborEgressResponse` object."""

    follows_organization: bool

    items: list[LevelItemDto]

    list_missing: bool
    """The list it names does not exist: the environment holds nothing."""

    lists: list[EgressListDto]
    """The attachable lists (never the environment's own list)."""

    not_covered: list[HarborEgressEntryDto]
    """Entries of the environment's own list the organization does not hold."""

    report: EgressLevelReportDto

    list_name: str | None = None
    """The environment's own list, when it keeps one."""

    resource_version: str | None = None
    """The version of the environment's own list as read, when it keeps
    one. Give it back as `resource_version` on the level write (409
    `concurrent_write` when the list changed since)."""

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_level_report_dto import EgressLevelReportDto
    from .egress_offer_dto import EgressOfferDto
    from .egress_opening_dto import EgressOpeningDto
    from .egress_required_rule_dto import EgressRequiredRuleDto
    from .level_item_dto import LevelItemDto


@dataclasses.dataclass(kw_only=True)
class OrganizationEgressResponse(BaseModel):
    """The `OrganizationEgressResponse` object."""

    dropped_applied: list[str]
    """Applied rules an environment with its own list dropped: `"<environment slug>: <destination>"`."""

    follows_platform: bool

    items: list[LevelItemDto]

    list_missing: bool
    """The list it names does not exist: the organization holds nothing."""

    offers: list[EgressOfferDto]
    """Empty when following the platform."""

    openings: list[EgressOpeningDto]
    """What the platform opened for this organization alone."""

    report: EgressLevelReportDto

    required: list[EgressRequiredRuleDto]
    """What every workload of the organization reaches, whatever the lists."""

    list_name: str | None = None
    """The organization's own list, when it keeps one."""

    resource_version: str | None = None
    """The version of the organization's own list as read, when it keeps
    one. Give it back as `resource_version` on the level write: a list
    that changed since (an entry a reviewer accepted) is not overwritten
    (409 `concurrent_write`)."""

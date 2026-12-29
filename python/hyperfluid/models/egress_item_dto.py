# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_item_status_dto import EgressItemStatusDto
    from .egress_rule_dto import EgressRuleDto
    from .egress_waiting_for_dto import EgressWaitingForDto


@dataclasses.dataclass(kw_only=True)
class EgressItemDto(BaseModel):
    """The `EgressItemDto` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "list_": "list",
    }

    destination: str
    """`example.com:443/TCP`."""

    held_by_environment: bool

    held_by_organization: bool
    """The organization's list holds it (the environment's list must too)."""

    key: str
    """Stable identity of the item inside its list (destination and port entry)."""

    list_: str

    offered_by_platform: bool
    """The platform offers it: a reviewer of the organization may accept it alone."""

    rule: EgressRuleDto

    status: EgressItemStatusDto

    comment: str | None = None

    expires_at: str | None = None

    reviewed_at: str | None = None

    reviewed_by: str | None = None

    waiting_for: EgressWaitingForDto | None = None

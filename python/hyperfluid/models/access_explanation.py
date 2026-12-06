# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .explain_reason import ExplainReason
    from .open_request_ref_view import OpenRequestRefView
    from .system_role import SystemRole


@dataclasses.dataclass(kw_only=True)
class AccessExplanation(BaseModel):
    """Whether you may do something, and if not, why and what asking involves.
    About your own access only; a resource you cannot read and one that does
    not exist get the same answer."""

    action: str

    allowed: bool

    min_role: SystemRole

    my_roles_here: list[str]
    """The roles you hold that reach the resource, by name."""

    reason: ExplainReason

    requestable: bool
    """Asking would open a request."""

    resource_id: str

    approver_count: int | None = None
    """Members other than you who could approve: 0, 1, 2, or 3 for "3 or
    more". Absent on an environment you cannot read."""

    open_request: OpenRequestRefView | None = None

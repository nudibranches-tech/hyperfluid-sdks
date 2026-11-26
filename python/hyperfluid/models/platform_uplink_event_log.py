# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import date

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .platform_uplink_action import PlatformUplinkAction
    from .platform_uplink_actor_kind import PlatformUplinkActorKind


@dataclasses.dataclass(kw_only=True)
class PlatformUplinkEventLog(BaseModel):
    """Audit payload of the platform uplink (ADR-0071). Rows carry no
    organization and the nil `oauth_id`: the actor is here."""

    action: PlatformUplinkAction

    actor: str
    """The platform admin's validated token subject (`sub`), or the uplink's
    ServiceAccount username as the token review reported it."""

    actor_kind: PlatformUplinkActorKind

    uplink: str

    actor_email: str | None = None
    """The platform admin's email when the token carries one: informational,
    the IdP lets the user change it. Never set for an uplink or the console."""

    close_code: int | None = None

    data_class: str | None = None
    """The class of an `uplink_read` or `day_sent` record."""

    data_classes: list[str] | None = None

    day: date | None = None

    endpoint_host: str | None = None

    generation: int | None = None

    key_id: str | None = None

    line_count: int | None = None

    organization_count: int | None = None

    organization_scope: str | None = None

    part_count: int | None = None

    reason: str | None = None
    """`UplinkFailure::as_str()`."""

    revision: int | None = None

    uplink_uid: str | None = None

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_account_sponsor_lost_log import ServiceAccountSponsorLostLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventServiceAccountSponsorLostVariant(BaseModel):
    """The sponsor of a service account is gone or no longer entitled to sponsor it."""

    data: ServiceAccountSponsorLostLog

    type: t.Literal["service_account_sponsor_lost"] = "service_account_sponsor_lost"

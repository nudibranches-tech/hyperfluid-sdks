# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_account_sponsor_changed_log import ServiceAccountSponsorChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventServiceAccountSponsorChangedVariant(BaseModel):
    """The sponsor of a service account changed."""

    data: ServiceAccountSponsorChangedLog

    type: t.Literal["service_account_sponsor_changed"] = (
        "service_account_sponsor_changed"
    )

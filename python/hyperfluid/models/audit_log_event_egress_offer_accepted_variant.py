# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_offer_accepted_log import EgressOfferAcceptedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventEgressOfferAcceptedVariant(BaseModel):
    """A reviewer accepted an offer of the platform."""

    data: EgressOfferAcceptedLog

    type: t.Literal["egress_offer_accepted"] = "egress_offer_accepted"

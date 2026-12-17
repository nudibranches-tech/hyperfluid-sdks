# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decide_step_config import DecideStepConfig
    from .inbound_email_destination_config import InboundEmailDestinationConfig
    from .inbound_email_extraction_config import InboundEmailExtractionConfig
    from .inbound_email_security_config import InboundEmailSecurityConfig
    from .sender_pattern import SenderPattern
    from .update_inbound_email_source_config import UpdateInboundEmailSourceConfig


@dataclasses.dataclass(kw_only=True)
class UpdateInboundEmailPipelineRequest(BaseModel):
    """Edit an inbound email connector."""

    destination: InboundEmailDestinationConfig

    source: UpdateInboundEmailSourceConfig

    allowed_senders: list[SenderPattern] | None = None

    decision: DecideStepConfig | None = None

    extraction: InboundEmailExtractionConfig | None = None

    schedule: str | None = None

    security: InboundEmailSecurityConfig | None = None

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
    from .inbound_email_source_config import InboundEmailSourceConfig
    from .pipeline_metadata import PipelineMetadata
    from .sender_pattern import SenderPattern


@dataclasses.dataclass(kw_only=True)
class CreateInboundEmailPipelineRequest(BaseModel):
    """Inbound email pipeline request: extract attachments from incoming emails and land to S3.
    Transport-agnostic — the `source` config determines how emails are received (IMAP, SMTP, etc.)"""

    destination: InboundEmailDestinationConfig

    pipeline: PipelineMetadata

    source: InboundEmailSourceConfig

    allowed_senders: list[SenderPattern] | None = None
    """Optional allowlist of sender patterns. When non-empty, only emails whose
    `From` address matches at least one pattern are processed; all others are
    skipped and marked as seen without uploading attachments."""

    decision: DecideStepConfig | None = None

    extraction: InboundEmailExtractionConfig | None = None

    security: InboundEmailSecurityConfig | None = None

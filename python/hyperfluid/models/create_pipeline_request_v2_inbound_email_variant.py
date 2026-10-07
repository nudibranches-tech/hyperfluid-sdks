# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_inbound_email_pipeline_request import CreateInboundEmailPipelineRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2InboundEmailVariant(BaseModel):
    """InboundEmail: extract attachments from incoming emails (IMAP, SMTP, etc.) and load into S3"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_inbound_email_pipeline_request",)

    create_inbound_email_pipeline_request: CreateInboundEmailPipelineRequest

    type: t.Literal["inbound_email"] = "inbound_email"

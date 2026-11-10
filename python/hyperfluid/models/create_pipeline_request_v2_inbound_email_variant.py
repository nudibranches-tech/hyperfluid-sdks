# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .decide_step_config import DecideStepConfig, DecideStepConfigParam
    from .inbound_email_destination_config import (
        InboundEmailDestinationConfig,
        InboundEmailDestinationConfigParam,
    )
    from .inbound_email_extraction_config import (
        InboundEmailExtractionConfig,
        InboundEmailExtractionConfigParam,
    )
    from .inbound_email_security_config import (
        InboundEmailSecurityConfig,
        InboundEmailSecurityConfigParam,
    )
    from .inbound_email_source_config import (
        InboundEmailSourceConfig,
        InboundEmailSourceConfigParam,
    )
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam
    from .sender_pattern import SenderPattern, SenderPatternParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2InboundEmailVariant(BaseModel):
    """InboundEmail: extract attachments from incoming emails (IMAP, SMTP, etc.) and load into S3"""

    destination: InboundEmailDestinationConfig | InboundEmailDestinationConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: InboundEmailSourceConfig | InboundEmailSourceConfigParam

    type: t.Literal["inbound_email"] = "inbound_email"

    allowed_senders: t.Sequence[SenderPattern | SenderPatternParam] | None = None
    """Optional allowlist of sender patterns. When non-empty, only emails whose
    `From` address matches at least one pattern are processed; all others are
    skipped and marked as seen without uploading attachments."""

    decision: DecideStepConfig | DecideStepConfigParam | None | Unset = UNSET

    extraction: (
        InboundEmailExtractionConfig | InboundEmailExtractionConfigParam | None | Unset
    ) = UNSET

    security: InboundEmailSecurityConfig | InboundEmailSecurityConfigParam | None = None


class _CreatePipelineRequestV2InboundEmailVariantParamRequired(t.TypedDict):
    destination: InboundEmailDestinationConfig | InboundEmailDestinationConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: InboundEmailSourceConfig | InboundEmailSourceConfigParam

    type: t.Literal["inbound_email"]


class CreatePipelineRequestV2InboundEmailVariantParam(
    _CreatePipelineRequestV2InboundEmailVariantParamRequired, total=False
):
    """The JSON of :class:`CreatePipelineRequestV2InboundEmailVariant` as a dict, keyed by its JSON names: methods take either."""

    allowed_senders: t.Sequence[SenderPattern | SenderPatternParam]
    """Optional allowlist of sender patterns. When non-empty, only emails whose
    `From` address matches at least one pattern are processed; all others are
    skipped and marked as seen without uploading attachments."""

    decision: DecideStepConfig | DecideStepConfigParam | None

    extraction: InboundEmailExtractionConfig | InboundEmailExtractionConfigParam | None

    security: InboundEmailSecurityConfig | InboundEmailSecurityConfigParam

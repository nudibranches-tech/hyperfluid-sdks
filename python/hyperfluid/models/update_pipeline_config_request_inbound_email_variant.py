# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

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
    from .sender_pattern import SenderPattern, SenderPatternParam
    from .update_inbound_email_source_config import (
        UpdateInboundEmailSourceConfig,
        UpdateInboundEmailSourceConfigParam,
    )


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestInboundEmailVariant(BaseModel):
    """The `UpdatePipelineConfigRequestInboundEmailVariant` object."""

    destination: InboundEmailDestinationConfig

    source: UpdateInboundEmailSourceConfig

    type: t.Literal["inbound_email"] = "inbound_email"

    allowed_senders: list[SenderPattern] | None = None

    decision: DecideStepConfig | None = None

    extraction: InboundEmailExtractionConfig | None = None

    schedule: str | None = None

    security: InboundEmailSecurityConfig | None = None


class _UpdatePipelineConfigRequestInboundEmailVariantParamRequired(t.TypedDict):
    destination: InboundEmailDestinationConfig | InboundEmailDestinationConfigParam

    source: UpdateInboundEmailSourceConfig | UpdateInboundEmailSourceConfigParam

    type: t.Literal["inbound_email"]


class UpdatePipelineConfigRequestInboundEmailVariantParam(
    _UpdatePipelineConfigRequestInboundEmailVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestInboundEmailVariant` as a dict, keyed by its JSON names: methods take either."""

    allowed_senders: t.Sequence[SenderPattern | SenderPatternParam]

    decision: DecideStepConfig | DecideStepConfigParam | None

    extraction: InboundEmailExtractionConfig | InboundEmailExtractionConfigParam | None

    schedule: str | None

    security: InboundEmailSecurityConfig | InboundEmailSecurityConfigParam

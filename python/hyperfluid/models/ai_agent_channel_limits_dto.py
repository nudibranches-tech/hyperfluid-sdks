# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentChannelLimitsDto(BaseModel):
    """Limits the agent enforces on its channels (`widget`, `matrix`, `slack`,
    `discord`). Each unset field is the runtime's default and is never stored."""

    max_concurrent: int | None = None
    """Channel questions answered at once. Default 4."""

    max_question_length: int | None = None
    """Longest channel question, in characters, at most 4000. Default 2000."""

    per_sender_burst: int | None = None
    """Questions one sender may ask back to back. Default 6."""

    per_sender_refill_seconds: int | None = None
    """Seconds for one sender to earn one more question. Default 20."""

    questions_per_day: int | None = None
    """Questions answered per sliding 24 hours, per pool. Default 1000."""

    questions_per_hour: int | None = None
    """Questions answered per sliding hour, per pool (the widget's, and the chat
    channels' together). Default 200."""


class AiAgentChannelLimitsDtoParam(t.TypedDict, total=False):
    """The JSON of :class:`AiAgentChannelLimitsDto` as a dict, keyed by its JSON names: methods take either."""

    max_concurrent: int | None
    """Channel questions answered at once. Default 4."""

    max_question_length: int | None
    """Longest channel question, in characters, at most 4000. Default 2000."""

    per_sender_burst: int | None
    """Questions one sender may ask back to back. Default 6."""

    per_sender_refill_seconds: int | None
    """Seconds for one sender to earn one more question. Default 20."""

    questions_per_day: int | None
    """Questions answered per sliding 24 hours, per pool. Default 1000."""

    questions_per_hour: int | None
    """Questions answered per sliding hour, per pool (the widget's, and the chat
    channels' together). Default 200."""

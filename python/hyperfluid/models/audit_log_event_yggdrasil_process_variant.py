# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .yggdrasil_process_log import YggdrasilProcessLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventYggdrasilProcessVariant(BaseModel):
    """A step of Yggdrasil's engineering process (ADR-0060 D13.6): an approval or its dismissal,
    an apply queued, done or sent back, a release cut, a sign-off, a pin, a Return, a run of
    the Builder started. The record of truth, which outlives the Change and the product; the
    Change's activity is a display copy."""

    data: YggdrasilProcessLog

    type: t.Literal["yggdrasil_process"] = "yggdrasil_process"

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_queued_message import CodeQueuedMessage


@dataclasses.dataclass(kw_only=True)
class CodeAbortResponse(BaseModel):
    """What a Stop answers."""

    returned_message: CodeQueuedMessage | None = None

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .model_check_status import ModelCheckStatus


@dataclasses.dataclass(kw_only=True)
class ModelCheck(BaseModel):
    """A check of a model and when it was made."""

    checked_at: datetime

    status: ModelCheckStatus

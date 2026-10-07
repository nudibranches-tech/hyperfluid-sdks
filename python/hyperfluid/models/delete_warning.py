# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .warning_severity import WarningSeverity


@dataclasses.dataclass(kw_only=True)
class DeleteWarning(BaseModel):
    """The `DeleteWarning` object."""

    message: str

    severity: WarningSeverity

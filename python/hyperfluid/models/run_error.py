# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .run_error_code import RunErrorCode


@dataclasses.dataclass(kw_only=True)
class RunError(BaseModel):
    """The `RunError` object."""

    code: RunErrorCode

    message: str

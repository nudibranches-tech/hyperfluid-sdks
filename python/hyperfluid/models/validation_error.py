# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ValidationError(BaseModel):
    """One line-level error of a rejected batch (at most `VALIDATION_ERRORS_MAX`). `line` is 0-based;
    `None` for a file-level error."""

    code: str

    message: str

    line: int | None = None

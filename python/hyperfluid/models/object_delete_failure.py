# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ObjectDeleteFailure(BaseModel):
    """The `ObjectDeleteFailure` object."""

    key: str

    code: str | None = None
    """The S3 error code, e.g. `AccessDenied`."""

    message: str | None = None

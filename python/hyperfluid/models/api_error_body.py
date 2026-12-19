# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApiErrorBody(BaseModel):
    """The `ApiErrorBody` object."""

    code: t.Any = None
    """The refusal's stable code, usually a SCREAMING_SNAKE_CASE string"""

    error: t.Any = None
    """The reason, on a surface that answers `{"error":{"type","message"}}` or `{"error":".."}`"""

    errors: t.Any = None
    """Validation detail of a 422: a string or a map of field errors"""

    message: str | None = None

    organization_id: str | None = None

    organization_wide: bool | None = None

    required_permission: str | None = None

    resource: str | None = None

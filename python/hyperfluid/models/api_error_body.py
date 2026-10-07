# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApiErrorBody(BaseModel):
    """The `ApiErrorBody` object."""

    message: str | None = None

    organization_id: str | None = None

    required_permission: str | None = None

    resource: str | None = None

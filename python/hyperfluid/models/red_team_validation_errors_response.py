# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .stored_validation_error import StoredValidationError


@dataclasses.dataclass(kw_only=True)
class RedTeamValidationErrorsResponse(BaseModel):
    """The `RedTeamValidationErrorsResponse` object."""

    errors: list[StoredValidationError]

    run_id: UUID

    total: int
    """Every violation the bundle had; `errors` keeps the first twenty."""

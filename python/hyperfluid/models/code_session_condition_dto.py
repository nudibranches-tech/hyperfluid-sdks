# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeSessionConditionDto(BaseModel):
    """A condition the operator reports on a session."""

    reason: str

    status: str
    """`True`, `False` or `Unknown`."""

    type: str
    """`Registered`, `ProfileResolved`, `RepositoriesCloned`,
    `SetupSucceeded`, `Suspended` or `Ready`."""

    message: str | None = None

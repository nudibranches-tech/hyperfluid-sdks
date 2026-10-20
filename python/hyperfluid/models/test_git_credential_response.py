# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .image_source_error import ImageSourceError


@dataclasses.dataclass(kw_only=True)
class TestGitCredentialResponse(BaseModel):
    """The `TestGitCredentialResponse` object."""

    ok: bool

    truncated: bool
    """More repositories exist than were counted."""

    error: ImageSourceError | None = None

    repository_count: int | None = None
    """Repositories the token can read."""

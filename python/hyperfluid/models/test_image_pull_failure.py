# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .test_image_pull_failure_reason import TestImagePullFailureReason


@dataclasses.dataclass(kw_only=True)
class TestImagePullFailure(BaseModel):
    """The `TestImagePullFailure` object."""

    code: str
    """Stable identifier the frontend can branch on."""

    message: str
    """Human-readable detail, mostly for surfacing in the UI."""

    reason: TestImagePullFailureReason

    registry: str
    """Registry host the request was made against."""

    repository: str
    """Repository portion of the reference."""

    tag: str
    """Tag (or digest) portion of the reference."""

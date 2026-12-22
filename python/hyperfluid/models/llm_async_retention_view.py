# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .llm_async_retention_source import LlmAsyncRetentionSource


@dataclasses.dataclass(kw_only=True)
class LlmAsyncRetentionView(BaseModel):
    """The retention of deferred content for one organization: what applies, where it comes from,
    and the bounds a new value must stay within."""

    available: bool
    """Whether the plane runs on this platform: off, the rule cannot be set."""

    default_hours: int
    """What applies without the organization's value: the platform default, else the built-in
    value."""

    hours: int
    """Hours the content of a batch or an async request is kept after it ends, for jobs that end
    from now on."""

    max_hours: int

    min_hours: int

    source: LlmAsyncRetentionSource

    organization_hours: int | None = None
    """The organization's own value, when it set one."""

    updated_at: datetime | None = None
    """When the organization's value was last set."""

    updated_by: str | None = None
    """Who set the organization's value (an email, or a service account's client id)."""

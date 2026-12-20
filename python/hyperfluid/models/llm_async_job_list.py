# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .llm_async_job_view import LlmAsyncJobView


@dataclasses.dataclass(kw_only=True)
class LlmAsyncJobList(BaseModel):
    """One page of jobs, newest first. The next page passes the last `id` as `after`."""

    data: list[LlmAsyncJobView]

    has_more: bool

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .llm_async_file_view import LlmAsyncFileView


@dataclasses.dataclass(kw_only=True)
class LlmAsyncFileList(BaseModel):
    """One page of files, newest first."""

    data: list[LlmAsyncFileView]

    has_more: bool

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_file_status import CodeFileStatus


@dataclasses.dataclass(kw_only=True)
class CodeFileChange(BaseModel):
    """A file a comparison changed."""

    path: str
    """From the repository root."""

    status: CodeFileStatus

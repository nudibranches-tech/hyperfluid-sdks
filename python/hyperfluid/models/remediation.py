# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_change import CodeChange


@dataclasses.dataclass(kw_only=True)
class Remediation(BaseModel):
    """The `Remediation` object."""

    strategy: str

    code_changes: list[CodeChange] | None = None

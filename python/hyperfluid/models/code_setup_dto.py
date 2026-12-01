# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_setup_state_dto import CodeSetupStateDto


@dataclasses.dataclass(kw_only=True)
class CodeSetupDto(BaseModel):
    """The profile's setup script, run once per sandbox before the first prompt."""

    state: CodeSetupStateDto

    message: str | None = None

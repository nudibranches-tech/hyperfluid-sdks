# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .matrix_bot_relogin_requested_log import MatrixBotReloginRequestedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventMatrixBotReloginRequestedVariant(BaseModel):
    """A user asked for an alert Matrix bot to log in again. Names the bot and the
    secrets, never a value."""

    data: MatrixBotReloginRequestedLog

    type: t.Literal["matrix_bot_relogin_requested"] = "matrix_bot_relogin_requested"

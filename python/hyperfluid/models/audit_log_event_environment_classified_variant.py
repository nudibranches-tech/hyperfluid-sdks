# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .environment_classified_log import EnvironmentClassifiedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventEnvironmentClassifiedVariant(BaseModel):
    """An administrator labelled an environment or changed whether it is discoverable."""

    data: EnvironmentClassifiedLog

    type: t.Literal["environment_classified"] = "environment_classified"

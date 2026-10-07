# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AirflowConnectionConditionResponse(BaseModel):
    """The `AirflowConnectionConditionResponse` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "type": "type_",
    }

    status: str

    type: str

    message: str | None = None

    reason: str | None = None

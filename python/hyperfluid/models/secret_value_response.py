# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_value import SecretValue


@dataclasses.dataclass(kw_only=True)
class SecretValueResponse(BaseModel):
    """The `SecretValueResponse` object."""

    name: str

    value: SecretValue

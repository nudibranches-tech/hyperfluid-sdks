# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SecretValueJsonVariant(BaseModel):
    """The `SecretValueJsonVariant` object."""

    type: t.Literal["json"] = "json"

    value: t.Any

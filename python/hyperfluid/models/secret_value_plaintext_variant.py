# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SecretValuePlaintextVariant(BaseModel):
    """The `SecretValuePlaintextVariant` object."""

    type: t.Literal["plaintext"] = "plaintext"

    value: str

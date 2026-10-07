# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FileMountSourceResponseSecretManagerVariant(BaseModel):
    """Content comes from a platform secret manager entry."""

    secret_name: str
    """Name of the secret in the control-plane secret store."""

    type: t.Literal["SecretManager"] = "SecretManager"

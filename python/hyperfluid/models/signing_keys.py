# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .gpg_public_key import GpgPublicKey


@dataclasses.dataclass(kw_only=True)
class SigningKeys(BaseModel):
    """The `SigningKeys` object."""

    gpg_public_keys: list[GpgPublicKey]

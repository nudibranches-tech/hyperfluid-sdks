# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .digest_signature import DigestSignature


@dataclasses.dataclass(kw_only=True)
class DigestSignaturesResponse(BaseModel):
    """The `DigestSignaturesResponse` object."""

    signatures: list[DigestSignature]

# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DigestSignature(BaseModel):
    """The status of one digest, for the registry and workload views."""

    digest: str

    signed: bool

    signers: list[str]

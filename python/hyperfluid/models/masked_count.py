# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MaskedCount(BaseModel):
    """What was masked before the text left the platform, per secret kind
    (`SecretKind::as_str`)."""

    by_kind: dict[str, int]

    total: int

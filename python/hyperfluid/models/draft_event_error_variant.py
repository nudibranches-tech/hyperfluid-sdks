# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DraftEventErrorVariant(BaseModel):
    """The stream stopped; what arrived stays. `code` says why in a word the console translates
    (`model_auth_failed`, `model_secret_missing`, `model_timeout`, `model_unavailable`…), and
    `reason` what the provider answered when it was the provider (never a key, never ours)."""

    code: str

    type: t.Literal["error"] = "error"

    reason: str | None = None

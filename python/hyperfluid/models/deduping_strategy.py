# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sha256_hash_deduping_strategy import Sha256HashDedupingStrategy


@dataclasses.dataclass(kw_only=True)
class DedupingStrategy(BaseModel):
    """The `DedupingStrategy` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "suffix": "Suffix",
    }

    suffix: Sha256HashDedupingStrategy

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sha256_hash_deduping_strategy import (
        Sha256HashDedupingStrategy,
        Sha256HashDedupingStrategyParam,
    )


@dataclasses.dataclass(kw_only=True)
class DedupingStrategy(BaseModel):
    """The `DedupingStrategy` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "suffix": "Suffix",
    }

    suffix: Sha256HashDedupingStrategy


class DedupingStrategyParam(t.TypedDict):
    """The JSON of :class:`DedupingStrategy` as a dict, keyed by its JSON names: methods take either."""

    Suffix: Sha256HashDedupingStrategy | Sha256HashDedupingStrategyParam

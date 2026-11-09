# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SetApiKeyRateLimitsRequest(BaseModel):
    """Replace this key's tenant-set rate ceilings. Sent whole, never merged: an
    absent (or null) axis CLEARS that ceiling, because clearing one is exactly
    the operation an admin performs to loosen a limit and a merge patch would
    read it as "leave it alone" (the same rule ADR-0039 applies to policies)."""

    max_llm_rpm: int | None | Unset = UNSET

    max_llm_tpm: int | None | Unset = UNSET


class SetApiKeyRateLimitsRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`SetApiKeyRateLimitsRequest` as a dict, keyed by its JSON names: methods take either."""

    max_llm_rpm: int | None

    max_llm_tpm: int | None

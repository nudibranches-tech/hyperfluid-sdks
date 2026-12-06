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
    read it as "leave it alone" (the same rule ADR-0039 applies to policies).

    The LLM token budget fields (ADR-0084) behave the other way round: omitted
    is KEPT, so a client that predates them cannot wipe a budget by saving a
    rate limit, and an explicit `null` clears a budget or the lane."""

    default_lane: str | None | Unset = UNSET
    """The lane (`interactive` or `batch`) the key's calls take when the call
    names none. Omitted: kept; `null`: cleared."""

    max_llm_rpm: int | None | Unset = UNSET

    max_llm_tpm: int | None | Unset = UNSET

    month_tokens: int | None | Unset = UNSET
    """Tokens this key may count per calendar month. Same rules as
    `slot_tokens`."""

    off_peak_only: bool | None | Unset = UNSET
    """Refuse the key outside the off-peak windows. Omitted: kept."""

    slot_tokens: int | None | Unset = UNSET
    """Tokens this key may count per 2h slot, stored as the organization's own
    `api_key` budget. Positive and not above the contract. Omitted: kept;
    `null`: removed."""


class SetApiKeyRateLimitsRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`SetApiKeyRateLimitsRequest` as a dict, keyed by its JSON names: methods take either."""

    default_lane: str | None
    """The lane (`interactive` or `batch`) the key's calls take when the call
    names none. Omitted: kept; `null`: cleared."""

    max_llm_rpm: int | None

    max_llm_tpm: int | None

    month_tokens: int | None
    """Tokens this key may count per calendar month. Same rules as
    `slot_tokens`."""

    off_peak_only: bool | None
    """Refuse the key outside the off-peak windows. Omitted: kept."""

    slot_tokens: int | None
    """Tokens this key may count per 2h slot, stored as the organization's own
    `api_key` budget. Positive and not above the contract. Omitted: kept;
    `null`: removed."""

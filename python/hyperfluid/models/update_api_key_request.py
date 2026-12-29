# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateApiKeyRequest(BaseModel):
    """Change a key. Every field follows one rule: omitted = unchanged, `null` =
    removed, a value = set. The two rate ceilings move independently: sending
    one leaves the other as it is."""

    default_lane: str | None | Unset = UNSET
    """The lane (`interactive` or `batch`) the key's calls take when the call
    names none."""

    max_llm_rpm: int | None | Unset = UNSET
    """This organization's own requests-per-minute ceiling for the key."""

    max_llm_tpm: int | None | Unset = UNSET
    """This organization's own tokens-per-minute ceiling for the key."""

    month_tokens: int | None | Unset = UNSET
    """Tokens this key may count per calendar month. Same rules as
    `slot_tokens`."""

    name: str | None | Unset = UNSET
    """The new name. A key cannot lose its name: `null` is refused (400), and
    so is a name reserved for keys the platform manages. A key the platform
    manages (`managed` on the key) cannot be renamed (409)."""

    off_peak_only: bool | None | Unset = UNSET
    """Refuse the key outside the off-peak windows. A flag has no "removed"
    state: `null` reads as omitted."""

    scopes: list[str] | None | Unset = UNSET
    """What the key may call, replacing the whole list: `model:*` or
    `model:<name>` for models, `mcp:<server>` or `mcp:<server>/<tool>` for
    tool servers. A key cannot have none: `null` and an empty list are
    refused (400). Every tool server named needs `mcp_server:invoke` on it
    (403 without it). Refused for a managed key (409), like `name`."""

    slot_tokens: int | None | Unset = UNSET
    """Tokens this organization key may count per 2h slot, stored as the
    organization's own `api_key` budget. Same rules as on creation; `null`
    removes it, on a personal key too."""


class UpdateApiKeyRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateApiKeyRequest` as a dict, keyed by its JSON names: methods take either."""

    default_lane: str | None
    """The lane (`interactive` or `batch`) the key's calls take when the call
    names none."""

    max_llm_rpm: int | None
    """This organization's own requests-per-minute ceiling for the key."""

    max_llm_tpm: int | None
    """This organization's own tokens-per-minute ceiling for the key."""

    month_tokens: int | None
    """Tokens this key may count per calendar month. Same rules as
    `slot_tokens`."""

    name: str | None
    """The new name. A key cannot lose its name: `null` is refused (400), and
    so is a name reserved for keys the platform manages. A key the platform
    manages (`managed` on the key) cannot be renamed (409)."""

    off_peak_only: bool | None
    """Refuse the key outside the off-peak windows. A flag has no "removed"
    state: `null` reads as omitted."""

    scopes: list[str] | None
    """What the key may call, replacing the whole list: `model:*` or
    `model:<name>` for models, `mcp:<server>` or `mcp:<server>/<tool>` for
    tool servers. A key cannot have none: `null` and an empty list are
    refused (400). Every tool server named needs `mcp_server:invoke` on it
    (403 without it). Refused for a managed key (409), like `name`."""

    slot_tokens: int | None
    """Tokens this organization key may count per 2h slot, stored as the
    organization's own `api_key` budget. Same rules as on creation; `null`
    removes it, on a personal key too."""

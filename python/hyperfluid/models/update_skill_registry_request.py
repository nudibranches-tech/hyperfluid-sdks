# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateSkillRegistryRequest(BaseModel):
    """Patch a harbor registry. Absent fields are untouched; an empty string clears
    a nullable one. `name` is absent by design — it is immutable."""

    auto_attach: bool | None | Unset = UNSET

    description: str | None | Unset = UNSET
    """Empty string clears it."""

    display_name: str | None | Unset = UNSET
    """Empty string clears it."""

    root_doc: str | None | Unset = UNSET
    """Empty string clears it."""


class UpdateSkillRegistryRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateSkillRegistryRequest` as a dict, keyed by its JSON names: methods take either."""

    auto_attach: bool | None

    description: str | None
    """Empty string clears it."""

    display_name: str | None
    """Empty string clears it."""

    root_doc: str | None
    """Empty string clears it."""

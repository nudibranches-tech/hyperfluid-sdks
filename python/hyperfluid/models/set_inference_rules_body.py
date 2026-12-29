# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SetInferenceRulesBody(BaseModel):
    """The rules to change; an absent field is left as it is. Written in dependency order, each
    change recorded in the organization's audit log."""

    client_tags: bool | None | Unset = UNSET

    overflow_external: bool | None | Unset = UNSET
    """Can be turned on only while overflow to the federation is on after the save."""

    overflow_federation: bool | None | Unset = UNSET

    required_certifications: list[str] | None | Unset = UNSET
    """The whole list. New names come from the platform vocabulary; the platform's own
    certifications stay."""


class SetInferenceRulesBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`SetInferenceRulesBody` as a dict, keyed by its JSON names: methods take either."""

    client_tags: bool | None

    overflow_external: bool | None
    """Can be turned on only while overflow to the federation is on after the save."""

    overflow_federation: bool | None

    required_certifications: list[str] | None
    """The whole list. New names come from the platform vocabulary; the platform's own
    certifications stay."""

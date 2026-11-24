# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateRedTeamSettingsRequest(BaseModel):
    """The `UpdateRedTeamSettingsRequest` object."""

    default_model: str | None | Unset = UNSET
    """The model this environment's audits use when a run names none. Absent
    or empty: back to the platform default."""


class UpdateRedTeamSettingsRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateRedTeamSettingsRequest` as a dict, keyed by its JSON names: methods take either."""

    default_model: str | None
    """The model this environment's audits use when a run names none. Absent
    or empty: back to the platform default."""

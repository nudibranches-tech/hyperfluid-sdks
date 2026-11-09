# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateOrgSecuritySettingsBody(BaseModel):
    """Request to update organization security settings."""

    office_hours_enabled: bool | None | Unset = UNSET

    office_hours_end_utc: str | None | Unset = UNSET

    office_hours_start_utc: str | None | Unset = UNSET

    zero_trust_mode: bool | None | Unset = UNSET


class UpdateOrgSecuritySettingsBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateOrgSecuritySettingsBody` as a dict, keyed by its JSON names: methods take either."""

    office_hours_enabled: bool | None

    office_hours_end_utc: str | None

    office_hours_start_utc: str | None

    zero_trust_mode: bool | None

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SetOrgSettingsBody(BaseModel):
    """The `SetOrgSettingsBody` object."""

    scan_interval_hours: int | None | Unset = UNSET


class SetOrgSettingsBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`SetOrgSettingsBody` as a dict, keyed by its JSON names: methods take either."""

    scan_interval_hours: int | None

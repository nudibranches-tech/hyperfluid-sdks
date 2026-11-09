# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SetOrganizationLogsRetentionRequestBody(BaseModel):
    """Body to set an org's per-org logs retention (ADR-0020 query-time visibility
    clamp). `null` clears the clamp (the org sees the full global window); a
    value must be within `1..=30` days."""

    logs_retention_days: int | None | Unset = UNSET


class SetOrganizationLogsRetentionRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`SetOrganizationLogsRetentionRequestBody` as a dict, keyed by its JSON names: methods take either."""

    logs_retention_days: int | None

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class RedTeamOwnerValidationRequest(BaseModel):
    """`PUT /findings/{identity_id}/owner-validation`: a member followed a
    `needs_validation` lead's validation plan (`true`), or withdraws that
    (`false`). The verdict and the triage state do not move."""

    validated: bool

    reason: str | None | Unset = UNSET


class _RedTeamOwnerValidationRequestParamRequired(t.TypedDict):
    validated: bool


class RedTeamOwnerValidationRequestParam(
    _RedTeamOwnerValidationRequestParamRequired, total=False
):
    """The JSON of :class:`RedTeamOwnerValidationRequest` as a dict, keyed by its JSON names: methods take either."""

    reason: str | None

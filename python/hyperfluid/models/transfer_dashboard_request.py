# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TransferDashboardRequest(BaseModel):
    """The `TransferDashboardRequest` object."""

    new_owner_id: UUID
    """OIDC user id of the new owner."""


class TransferDashboardRequestParam(t.TypedDict):
    """The JSON of :class:`TransferDashboardRequest` as a dict, keyed by its JSON names: methods take either."""

    new_owner_id: UUID
    """OIDC user id of the new owner."""

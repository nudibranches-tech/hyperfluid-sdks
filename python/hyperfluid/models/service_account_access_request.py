# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .permission_request import PermissionRequest, PermissionRequestParam


@dataclasses.dataclass(kw_only=True)
class ServiceAccountAccessRequest(BaseModel):
    """Temporary access for a service account (ADR-0077 cycle 2, B19), asked by
    its sponsor. The access is the one a member would ask for, with a required
    end; the grant lands on the account, never on the sponsor."""

    access: PermissionRequest

    service_account_id: UUID


class ServiceAccountAccessRequestParam(t.TypedDict):
    """The JSON of :class:`ServiceAccountAccessRequest` as a dict, keyed by its JSON names: methods take either."""

    access: PermissionRequest | PermissionRequestParam

    service_account_id: UUID

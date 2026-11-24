# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_account_credentials_action import ServiceAccountCredentialsAction


@dataclasses.dataclass(kw_only=True)
class ServiceAccountCredentialsIssuedLog(BaseModel):
    """Audit payload for a service account's credentials taken or renewed. The
    enclosing request's `oauth_id` is the caller's Keycloak subject.

    Never carries the secret: only who took which account's."""

    action: ServiceAccountCredentialsAction

    actor: str
    """The caller as `<kind>:<console id>` (`user:<uuid>`,
    `service_account:<uuid>`), the way a service link names its creator."""

    organization_id: UUID

    service_account_id: UUID
    """The service account whose credentials were taken or renewed."""

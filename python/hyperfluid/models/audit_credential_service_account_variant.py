# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AuditCredentialServiceAccountVariant(BaseModel):
    """The identity subject of the service account's token."""

    subject: UUID

    type: t.Literal["service_account"] = "service_account"

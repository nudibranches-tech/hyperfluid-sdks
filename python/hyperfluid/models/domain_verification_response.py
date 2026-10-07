# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .app_usage_ref import AppUsageRef
    from .domain_verification_state_dto import DomainVerificationStateDto


@dataclasses.dataclass(kw_only=True)
class DomainVerificationResponse(BaseModel):
    """The `DomainVerificationResponse` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "apps_using": "appsUsing",
        "created_at": "createdAt",
        "expected_txt_record": "expectedTxtRecord",
        "expected_txt_value": "expectedTxtValue",
        "last_check_error": "lastCheckError",
        "last_checked_at": "lastCheckedAt",
        "organization_id": "organizationId",
        "verified_at": "verifiedAt",
    }

    apex: str
    """Apex domain being verified, e.g. `acme.com`."""

    created_at: datetime

    expected_txt_record: str
    """Pre-computed DNS record name where the user must place the TXT challenge,
    e.g. `_hyperfluid-challenge.acme.com`."""

    expected_txt_value: str
    """Pre-computed TXT value the user must publish, e.g.
    `hyperfluid-domain-verification=ABCD1234...`."""

    id: UUID

    organization_id: UUID

    state: DomainVerificationStateDto

    apps_using: list[AppUsageRef] | None = None
    """ContainerApps in the same org that have a `customDomain` falling under this apex.
    Always empty in list responses to avoid N+1 K8s calls — populated on detail only."""

    last_check_error: str | None = None
    """Error from the most recent failed poll. Cleared on success."""

    last_checked_at: datetime | None = None
    """Timestamp of the most recent poll attempt (regardless of outcome)."""

    verified_at: datetime | None = None
    """Timestamp at which ownership was successfully verified."""

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_delivery_outcome import HelmConversionDeliveryOutcome


@dataclasses.dataclass(kw_only=True)
class HelmConversionDeliveryResponse(BaseModel):
    """The `HelmConversionDeliveryResponse` object."""

    outcome: HelmConversionDeliveryOutcome

    base_sha: str | None = None

    branch: str | None = None

    commit_sha: str | None = None

    pull_request_url: str | None = None

    reason: str | None = None
    """The closed delivery error code, or the gate's reason for a skip."""

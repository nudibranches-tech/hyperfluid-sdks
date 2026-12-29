# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_delivery_response import HelmConversionDeliveryResponse
    from .helm_conversion_engine import HelmConversionEngine
    from .helm_conversion_ledger_response import HelmConversionLedgerResponse
    from .helm_conversion_render_response import HelmConversionRenderResponse
    from .helm_conversion_run_failure_reason import HelmConversionRunFailureReason
    from .helm_conversion_run_state import HelmConversionRunState
    from .helm_conversion_usage_response import HelmConversionUsageResponse
    from .helm_conversion_validation_errors import HelmConversionValidationErrors


@dataclasses.dataclass(kw_only=True)
class HelmConversionRunResponse(BaseModel):
    """A run, as the console reports it. Ids, enums, timestamps, counts and what
    the platform reported; the ledger and the validation errors are the two
    pieces of text that came from the pod."""

    branch: str

    bundle_accepted: bool

    chart_path: str

    created_at: datetime

    deadline_at: datetime

    deliver: bool

    harbor_id: UUID

    id: UUID

    organization_id: UUID

    output_dir: str

    ref: str

    requested_by: UUID

    status: HelmConversionRunState

    crd_skew: bool | None = None
    """The bundle was converted against another version of the platform's resource definitions than
    this console's."""

    delivery: HelmConversionDeliveryResponse | None = None

    engine: HelmConversionEngine | None = None

    failure_reason: HelmConversionRunFailureReason | None = None

    finished_at: datetime | None = None

    ledger: HelmConversionLedgerResponse | None = None

    model: str | None = None
    """The model the environment chose, if it did."""

    model_resolved: str | None = None
    """The concrete model the platform resolved."""

    phase: str | None = None
    """The platform's last reported phase."""

    render: HelmConversionRenderResponse | None = None

    repository_id: UUID | None = None
    """Absent once the registration was deleted."""

    source_commit: str | None = None

    started_at: datetime | None = None

    usage: HelmConversionUsageResponse | None = None

    validation_errors: HelmConversionValidationErrors | None = None

    values_file: str | None = None

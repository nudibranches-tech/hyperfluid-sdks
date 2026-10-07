# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class RegisterOptimizeRunRequest(BaseModel):
    """The runner claiming a run before it starts working.

    `run_id` is present for a manual trigger (the console created the row so the
    UI could show it immediately) and absent for a scheduled one, where the row
    is created here — which is why a cron run appears in the history at all."""

    job_name: str | None | Unset = UNSET

    namespace: str | None | Unset = UNSET

    pod_name: str | None | Unset = UNSET

    run_id: UUID | None | Unset = UNSET

    trigger_source: str | None | Unset = UNSET

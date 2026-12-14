# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class YggdrasilProcessLog(BaseModel):
    """Audit payload for one step of Yggdrasil's process. `action` is a stable machine key
    (`approved`, `approval_dismissed`, `apply_queued`, `applied`, `apply_bounced`, `release_cut`,
    `signed_off`, `pinned`, `returned`, `run_started`, `shipped`); `actor_kind` is `human`, `ai` or
    `system`; `on_behalf_of` names the person a job or the AI acted for. `details` carries the
    step's own facts as strings (a layer, a hash, a release number, an environment, "no second
    person" under Solo), never a credential or file content."""

    action: str

    actor_kind: str

    details: dict[str, t.Any]

    harbor_id: UUID

    product_id: UUID

    actor_id: UUID | None = None

    change_id: UUID | None = None

    on_behalf_of: UUID | None = None

    release_id: UUID | None = None

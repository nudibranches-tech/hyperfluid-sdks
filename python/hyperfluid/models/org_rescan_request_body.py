# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .rescan_scope import RescanScope
    from .workload_kind import WorkloadKind


@dataclasses.dataclass(kw_only=True)
class OrgRescanRequestBody(BaseModel):
    """The `OrgRescanRequestBody` object."""

    scope: RescanScope

    digest: str | None | Unset = UNSET

    kind: WorkloadKind | None | Unset = UNSET

    name: str | None | Unset = UNSET

    namespace: str | None | Unset = UNSET

    organization_id: UUID | None | Unset = UNSET

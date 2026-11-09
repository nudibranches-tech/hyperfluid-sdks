# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .rescan_scope import RescanScope, RescanScopeLiteral
    from .workload_kind import WorkloadKind, WorkloadKindLiteral


@dataclasses.dataclass(kw_only=True)
class OrgRescanRequestBody(BaseModel):
    """The `OrgRescanRequestBody` object."""

    scope: RescanScope | RescanScopeLiteral

    digest: str | None | Unset = UNSET

    kind: WorkloadKind | WorkloadKindLiteral | None | Unset = UNSET

    name: str | None | Unset = UNSET

    namespace: str | None | Unset = UNSET

    organization_id: UUID | None | Unset = UNSET


class _OrgRescanRequestBodyParamRequired(t.TypedDict):
    scope: RescanScope | RescanScopeLiteral


class OrgRescanRequestBodyParam(_OrgRescanRequestBodyParamRequired, total=False):
    """The JSON of :class:`OrgRescanRequestBody` as a dict, keyed by its JSON names: methods take either."""

    digest: str | None

    kind: WorkloadKind | WorkloadKindLiteral | None

    name: str | None

    namespace: str | None

    organization_id: UUID | None

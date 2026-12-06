# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvestigationSubjectManagedPostgresqlVariant(BaseModel):
    """The `InvestigationSubjectManagedPostgresqlVariant` object."""

    id: UUID

    kind: t.Literal["managed_postgresql"] = "managed_postgresql"


class InvestigationSubjectManagedPostgresqlVariantParam(t.TypedDict):
    """The JSON of :class:`InvestigationSubjectManagedPostgresqlVariant` as a dict, keyed by its JSON names: methods take either."""

    id: UUID

    kind: t.Literal["managed_postgresql"]

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvestigationSubjectContainerAppVariant(BaseModel):
    """The `InvestigationSubjectContainerAppVariant` object."""

    id: UUID

    kind: t.Literal["container_app"] = "container_app"


class InvestigationSubjectContainerAppVariantParam(t.TypedDict):
    """The JSON of :class:`InvestigationSubjectContainerAppVariant` as a dict, keyed by its JSON names: methods take either."""

    id: UUID

    kind: t.Literal["container_app"]

# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvestigationSubjectOrganizationVariant(BaseModel):
    """The organization-wide logs view (editors only, like the route)."""

    kind: t.Literal["organization"] = "organization"


class InvestigationSubjectOrganizationVariantParam(t.TypedDict):
    """The JSON of :class:`InvestigationSubjectOrganizationVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["organization"]

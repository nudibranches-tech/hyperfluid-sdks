# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApproverCatalogAdminsVariant(BaseModel):
    """Whoever may change the catalog's settings (`GroupUpdate`), the version's writers excluded."""

    type: t.Literal["catalog_admins"] = "catalog_admins"


class ApproverCatalogAdminsVariantParam(t.TypedDict):
    """The JSON of :class:`ApproverCatalogAdminsVariant` as a dict, keyed by its JSON names: methods take either."""

    type: t.Literal["catalog_admins"]

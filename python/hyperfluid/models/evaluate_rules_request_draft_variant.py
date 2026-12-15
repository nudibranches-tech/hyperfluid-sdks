# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .draft_spec import DraftSpec, DraftSpecParam
    from .resource import Resource, ResourceParam


@dataclasses.dataclass(kw_only=True)
class EvaluateRulesRequestDraftVariant(BaseModel):
    """A drafted Spec, before anything is written. With `product_id`, it is compared with what that
    product's Production runs and exposes the parts that product's `main` exposes; without, it
    is a first version on the default template, exposing that template's `web` parts."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    from_: t.Literal["draft"] = "draft"

    spec: DraftSpec | DraftSpecParam

    product_id: UUID | None | Unset = UNSET

    resources: t.Sequence[Resource | ResourceParam] | None = None
    """The resources the version needs beside those its `spec.versions` say they need."""


_EvaluateRulesRequestDraftVariantParamRequired = t.TypedDict(
    "_EvaluateRulesRequestDraftVariantParamRequired",
    {
        "from": 't.Literal["draft"]',
        "spec": "DraftSpec | DraftSpecParam",
    },
)


class _EvaluateRulesRequestDraftVariantParamOptional(t.TypedDict, total=False):
    product_id: UUID | None
    resources: t.Sequence[Resource | ResourceParam]


class EvaluateRulesRequestDraftVariantParam(
    _EvaluateRulesRequestDraftVariantParamRequired,
    _EvaluateRulesRequestDraftVariantParamOptional,
):
    """The JSON of :class:`EvaluateRulesRequestDraftVariant` as a dict, keyed by its JSON names: methods take either."""

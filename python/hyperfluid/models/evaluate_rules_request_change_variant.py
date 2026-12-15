# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EvaluateRulesRequestChangeVariant(BaseModel):
    """A Change: the Spec its branch proposes (or that it merged), against Production's."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    change_id: UUID

    from_: t.Literal["change"] = "change"


_EvaluateRulesRequestChangeVariantParamRequired = t.TypedDict(
    "_EvaluateRulesRequestChangeVariantParamRequired",
    {
        "change_id": "UUID",
        "from": 't.Literal["change"]',
    },
)


class _EvaluateRulesRequestChangeVariantParamOptional(t.TypedDict, total=False):
    pass


class EvaluateRulesRequestChangeVariantParam(
    _EvaluateRulesRequestChangeVariantParamRequired,
    _EvaluateRulesRequestChangeVariantParamOptional,
):
    """The JSON of :class:`EvaluateRulesRequestChangeVariant` as a dict, keyed by its JSON names: methods take either."""
